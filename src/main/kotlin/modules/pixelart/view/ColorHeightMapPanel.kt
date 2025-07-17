package modules.pixelart.view

import modules.pixelart.viewmodel.PixelArtGeneratorViewModel
import utils.swing.addVerticalStrut
import utils.swing.padded
import javax.swing.BoxLayout
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.border.TitledBorder

class ColorHeightMapPanel(
    private val viewModel: PixelArtGeneratorViewModel
) : JPanel() {
    init {
        layout = BoxLayout(this, BoxLayout.Y_AXIS)
        border = TitledBorder("3. Specify Height Values (mm)").padded(COMPONENT_PADDING)
        alignmentX = LEFT_ALIGNMENT

        val emptyLabel = JLabel().also {
            it.text = "Please load a file first"
            it.alignmentX = LEFT_ALIGNMENT
            add(it)
        }

        viewModel.colors.onListChanged += {
            removeAll()
            if (viewModel.colors.isEmpty()) {
                add(emptyLabel)
            } else {
                viewModel.colors.forEach { color ->
                    add(ColorHeightEditor(color))
                    addVerticalStrut(2)
                }
            }

            refreshSize()
        }

        refreshSize()
    }


    private fun refreshSize() {
        minimumSize = preferredSize
        maximumSize = preferredSize.also { it.width = Int.MAX_VALUE }
    }
}