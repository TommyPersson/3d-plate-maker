package modules.pixelart.view

import modules.pixelart.viewmodel.PixelArtGeneratorViewModel
import utils.swing.addVerticalStrut
import utils.swing.fileDropTarget
import utils.swing.padded
import javax.swing.BoxLayout
import javax.swing.JButton
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JTextField
import javax.swing.border.TitledBorder

class FileSelectPanel(
    private val viewModel: PixelArtGeneratorViewModel
) : JPanel() {

    init {
        layout = BoxLayout(this, BoxLayout.Y_AXIS)
        border = TitledBorder("1. Select .PNG file").padded(COMPONENT_PADDING)
        alignmentX = LEFT_ALIGNMENT

        add(JLabel("Drag & drop a file, or use the file picker."))

        addVerticalStrut(COMPONENT_PADDING)

        val textField = JTextField().also {
            it.minimumSize = it.preferredSize
            it.maximumSize = it.preferredSize.also { it.width = Int.MAX_VALUE }
            it.dropTarget = fileDropTarget { file -> viewModel.inputFile.value = file }
            it.isEditable = false
            it.alignmentX = LEFT_ALIGNMENT
            add(it)
        }

        addVerticalStrut(COMPONENT_PADDING)

        val loadButton = JButton("Load").also {
            it.alignmentX = LEFT_ALIGNMENT

            it.addActionListener { e ->
                // show dialog
            }

            it.dropTarget = fileDropTarget { file -> viewModel.inputFile.value = file }

            add(it)
        }

        dropTarget = fileDropTarget { file -> viewModel.inputFile.value = file }

        viewModel.inputFile.onPropertyChanged += {
            textField.text = it.new?.toString() ?: "No file selected"
        }
    }
}