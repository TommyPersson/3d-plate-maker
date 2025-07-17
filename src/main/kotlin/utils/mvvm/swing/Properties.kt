package utils.mvvm.swing

import utils.mvvm.ObservableProperty
import java.awt.event.FocusEvent
import java.awt.event.FocusListener
import javax.swing.JTextField


fun ObservableProperty<Double>.bind(textField: JTextField, twoWay: Boolean = true) {
    fun tryUpdateValue() {
        val value = textField.text.toDoubleOrNull()
        if (value != null) {
            this.value = value
        }
    }

    this.onPropertyChanged += {
        textField.text = it.new.toString()
    }

    if (twoWay) {
        textField.addFocusListener(object : FocusListener {
            override fun focusGained(e: FocusEvent) {
            }

            override fun focusLost(e: FocusEvent) {
                tryUpdateValue()
            }
        })

        textField.addActionListener {
            tryUpdateValue()
        }
    }

    textField.text = value.toString()
}