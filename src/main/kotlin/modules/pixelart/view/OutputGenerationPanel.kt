package modules.pixelart.view

import modules.pixelart.viewmodel.PixelArtGeneratorViewModel
import utils.mvvm.swing.bind
import utils.swing.addVerticalStrut
import utils.swing.padded
import javax.swing.BoxLayout
import javax.swing.JButton
import javax.swing.JPanel
import javax.swing.JTextField
import javax.swing.border.TitledBorder

class OutputGenerationPanel(
    private val viewModel: PixelArtGeneratorViewModel
) : JPanel() {
    init {
        layout = BoxLayout(this, BoxLayout.Y_AXIS)
        border = TitledBorder("4. Generate .scad-file").padded(10)
        alignmentX = LEFT_ALIGNMENT

        val outputFileTextField = JTextField().also {
            it.minimumSize = it.preferredSize
            it.maximumSize = it.preferredSize.also { it.width = Int.MAX_VALUE }
            it.isEditable = false
            it.alignmentX = LEFT_ALIGNMENT
        }

        val button = JButton("Generate").also {
            it.alignmentX = LEFT_ALIGNMENT
        }

        add(outputFileTextField)
        addVerticalStrut(COMPONENT_PADDING)
        add(button)

        viewModel.outputFile.onPropertyChanged += {
            outputFileTextField.text = it.new?.toString() ?: "No file selected"
            refreshSize()
        }

        button.bind(viewModel.generateOutputCommand)

        refreshSize()
    }

    private fun refreshSize() {
        minimumSize = preferredSize
        maximumSize = preferredSize.also { it.width = Int.MAX_VALUE }
    }
}