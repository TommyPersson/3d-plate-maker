package utils.mvvm.swing

import utils.mvvm.UICommand
import javax.swing.JButton


fun JButton.bind(command: UICommand) {
    fun refreshIsEnabled(): Boolean = command.canExecute.value && !command.isExecuting.value

    addActionListener {
        if (command.canExecute.value) {
            command.execute()
        }
    }


    isEnabled = refreshIsEnabled()

    command.canExecute.onPropertyChanged += {
        isEnabled = refreshIsEnabled()
    }

    command.isExecuting.onPropertyChanged += {
        isEnabled = refreshIsEnabled()
    }
}
