package modules.pixelart.view

import modules.pixelart.viewmodel.PixelArtGeneratorViewModel
import utils.swing.padded
import java.awt.GridLayout
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.border.TitledBorder

class ImagePreviewPanel(
    private val viewModel: PixelArtGeneratorViewModel
) : JPanel() {
    init {
        layout = GridLayout(0, 1)
        border = TitledBorder("2. Preview Image").padded(COMPONENT_PADDING)
        alignmentX = LEFT_ALIGNMENT

        val imageLabel = JLabel("Preview Not Available")

        add(imageLabel)

        viewModel.previewImage.onPropertyChanged += {
            if (it.new == null) {
                imageLabel.text = "Preview Not Available"
            } else {
                imageLabel.text = null
            }

            imageLabel.icon = it.new

            refreshSize()
        }

        refreshSize()
    }

    private fun refreshSize() {
        minimumSize = preferredSize
        maximumSize = preferredSize.also { it.width = Int.MAX_VALUE }
    }
}