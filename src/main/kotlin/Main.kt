import modules.pixelart.services.PixelArtGeneratorService
import modules.pixelart.view.PixelArtGeneratorWindow
import modules.pixelart.viewmodel.PixelArtGeneratorViewModel

suspend fun main(args: Array<String>) {
    PixelArtGeneratorWindow(PixelArtGeneratorViewModel(PixelArtGeneratorService())).show()
}