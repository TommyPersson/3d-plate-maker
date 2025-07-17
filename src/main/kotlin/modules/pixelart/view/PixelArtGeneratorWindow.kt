package modules.pixelart.view

import utils.swing.addVerticalStrut
import kotlinx.coroutines.*
import kotlinx.coroutines.swing.Swing
import modules.pixelart.viewmodel.PixelArtGeneratorViewModel
import java.awt.Component
import javax.swing.BoxLayout
import javax.swing.JFrame
import javax.swing.JPanel
import javax.swing.UIManager
import javax.swing.border.EmptyBorder

const val COMPONENT_PADDING = 10

class PixelArtGeneratorWindow(
    private val viewModel: PixelArtGeneratorViewModel
) {

    init {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName())
    }

    suspend fun show() {
        withContext(Dispatchers.Swing) {
            val frame = JFrame("3D Pixel Art Generator").also {
                it.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
            }

            val rootPanel = JPanel().also {
                it.layout = BoxLayout(it, BoxLayout.Y_AXIS)
                it.border = EmptyBorder(COMPONENT_PADDING, COMPONENT_PADDING, COMPONENT_PADDING, COMPONENT_PADDING)
                it.alignmentX = Component.LEFT_ALIGNMENT
                frame.contentPane.add(it)
            }

            rootPanel.add(FileSelectPanel(viewModel))
            rootPanel.addVerticalStrut(COMPONENT_PADDING)
            rootPanel.add(ImagePreviewPanel(viewModel))
            rootPanel.addVerticalStrut(COMPONENT_PADDING)
            rootPanel.add(ColorHeightMapPanel(viewModel))
            rootPanel.addVerticalStrut(COMPONENT_PADDING)
            rootPanel.add(OutputGenerationPanel(viewModel))


            viewModel.colors.onListChanged += {
                frame.pack()
            }

            viewModel.inputFile.onPropertyChanged += {
                frame.pack()
            }

            viewModel.previewImage.onPropertyChanged += {
                frame.pack()
            }

            frame.pack()
            frame.isVisible = true
        }
    }
}


