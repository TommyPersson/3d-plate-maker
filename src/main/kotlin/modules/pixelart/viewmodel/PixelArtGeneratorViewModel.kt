package modules.pixelart.viewmodel

import modules.pixelart.services.PixelArtGeneratorService
import utils.mvvm.ObservableList
import utils.mvvm.ObservableProperty
import utils.mvvm.SimpleUICommand
import java.io.File
import javax.swing.ImageIcon

class PixelArtGeneratorViewModel(
    private val service: PixelArtGeneratorService
) {
    val inputFile = ObservableProperty<File?>(null)

    val outputFile = ObservableProperty<File?>(null)

    val colors = ObservableList<ColorHeightValue>()

    val previewImage = ObservableProperty<ImageIcon?>(null)

    val generateOutputCommand = SimpleUICommand(::generateOutputFile, ::canGenerateOutputFile)

    init {
        inputFile.onPropertyChanged += { handleInputFileChanged() }
        inputFile.onPropertyChanged += { refreshCommands() }
        colors.onListChanged += { refreshCommands() }
    }

    private suspend fun handleInputFileChanged() {
        colors.clear()

        if (inputFile.value == null) {
            outputFile.value = null
            refreshCommands()
            return
        }

        outputFile.value = File(inputFile.value!!.parentFile, inputFile.value!!.nameWithoutExtension + ".scad")

        loadImage(inputFile.value!!)
        refreshCommands()
    }

    private suspend fun loadImage(inputFile: File) {
        val loadedImage = service.loadImage(inputFile)

        loadedImage.colors.forEach { color ->
            colors.add(ColorHeightValue(color, ObservableProperty(1.0)))
        }

        previewImage.value = loadedImage.previewImage
    }

    private fun refreshCommands() {
        generateOutputCommand.refreshCanExecute()
    }

    private suspend fun generateOutputFile() {
        service.generateScadFromImageFile(
            inputFile = inputFile.value!!,
            outputFile = outputFile.value!!,
            colorHeightMap = colors.associate { it.hexColor to it.height.value },
        )
    }

    private fun canGenerateOutputFile(): Boolean {
        return outputFile.value != null && colors.size > 0
    }
}

data class ColorHeightValue(
    val hexColor: String,
    val height: ObservableProperty<Double>,
)