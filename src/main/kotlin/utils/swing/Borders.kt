package utils.swing

import javax.swing.BorderFactory
import javax.swing.border.Border
import javax.swing.border.EmptyBorder


fun Border.padded(padding: Int): Border {
    return BorderFactory.createCompoundBorder(this, EmptyBorder(padding, padding, padding, padding))
}