package modules.pixelart.services

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import utils.BackgroundContext
import java.awt.Image
import java.io.File
import javax.imageio.ImageIO
import javax.swing.ImageIcon

// TODO make suspend

class PixelArtGeneratorService {

    suspend fun loadImage(inputFile: File): LoadedImage = withContext(BackgroundContext) {
        val image = ImageIO.read(inputFile)

        val colorSet = mutableSetOf<String>()

        for (x in 0..<image.width) {
            for (y in 0..<image.height) {
                val colorHex = Integer.toHexString(image.getRGB(x, y)).removePrefix("ff")
                colorSet.add(colorHex)
            }
        }

        LoadedImage(
            previewImage = ImageIcon(image.getScaledInstance(128, 128, Image.SCALE_FAST)),
            colors = colorSet
        )
    }

    suspend fun generateScadFromImageFile(
        inputFile: File,
        outputFile: File,
        colorHeightMap: Map<String, Double>,
    ) = withContext(BackgroundContext) {
        val imageData = readImageData(inputFile, colorHeightMap)

        val outputText = formatScadFileContent(imageData)

        outputFile.writeText(outputText)
    }

    private suspend fun formatScadFileContent(imageData: ImageData): String {
        val template = getTemplate()

        val dataSectionString = buildDataSectionString(imageData)

        return template.replace("//%%DATA_SECTION%%", dataSectionString)
    }

    private suspend fun getTemplate(): String {
        return withContext(Dispatchers.IO) {
            Pixel::class.java.getResourceAsStream("/plate_template.scad")
                ?.readAllBytes()
                ?.toString(Charsets.UTF_8)
                ?: error("Failed to read template file")
        }
    }

    private fun buildDataSectionString(imageData: ImageData): String {
        return buildString {
            this.appendLine("// DATA SECTION")
            this.appendLine("image_width = ${imageData.width};")
            this.appendLine("image_height = ${imageData.height};")
            this.appendLine("pixel_data = [")
            for ((index, pixel) in imageData.pixels.withIndex()) {
                this.append("  [${pixel.x}, ${pixel.y}, ${pixel.height}, \"#${pixel.color}\"]")
                if (index != imageData.pixels.size - 1) {
                    this.appendLine(",")
                } else {
                    this.appendLine()
                }
            }
            this.appendLine("];")
        }
    }

    private suspend fun readImageData(
        inputFile: File,
        colorHeightMap: Map<String, Double>
    ): ImageData {
        val image = withContext(Dispatchers.IO) { ImageIO.read(inputFile) }

        val pixels = mutableListOf<Pixel>()

        for (x in 0..<image.width) {
            for (y in 0..<image.height) {
                val colorHex = Integer.toHexString(image.getRGB(x, y)).removePrefix("ff")
                val height = colorHeightMap[colorHex] ?: error("No height map found for '${colorHex}'")
                val pixel = Pixel(
                    x = x,
                    y = image.height - y - 1, // Switch coordinate system to match SCAD template
                    height = height,
                    color = colorHex
                )
                pixels.add(pixel)
            }
        }

        return ImageData(
            width = image.width,
            height = image.height,
            pixels = pixels.filter { it.height > 0 }
        )
    }
}

data class LoadedImage(
    val previewImage: ImageIcon,
    val colors: Set<String>
)

data class ImageData(
    val width: Int,
    val height: Int,
    val pixels: List<Pixel>,
)

data class Pixel(
    val x: Int,
    val y: Int,
    val height: Double,
    val color: String,
)
