package modules.pixelart.view

import modules.pixelart.viewmodel.ColorHeightValue
import utils.mvvm.swing.bind
import java.awt.Color
import java.awt.Dimension
import java.awt.Font
import javax.swing.BorderFactory
import javax.swing.Box
import javax.swing.BoxLayout
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JTextField

class ColorHeightEditor(
    private val viewModel: ColorHeightValue
) : JPanel() {
    init {
        layout = BoxLayout(this, BoxLayout.X_AXIS)

        add(JLabel("#" + viewModel.hexColor).also {
            it.font = Font.decode(Font.MONOSPACED)
        })
        add(Box.createHorizontalStrut(5))
        add(JPanel().also {
            it.minimumSize = Dimension(10, 10)
            it.maximumSize = Dimension(10, 10)
            it.background = Color.decode("#" + viewModel.hexColor)
            it.border = BorderFactory.createLineBorder(Color.BLACK)
        })
        add(Box.createHorizontalStrut(5))
        add(JTextField().also {
            viewModel.height.bind(it)
        })

        minimumSize = preferredSize
        maximumSize = preferredSize.also { it.width = Int.MAX_VALUE }
    }
}