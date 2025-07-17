package utils.swing

import java.awt.Component
import javax.swing.Box
import javax.swing.JPanel

fun JPanel.addVerticalStrut(height: Int): Component {
    return add(Box.createVerticalStrut(height))
}