package utils.mvvm

import kotlinx.coroutines.launch
import utils.UIScope

interface UICommand {
    val canExecute: ReadOnlyObservableProperty<Boolean>
    val isExecuting: ReadOnlyObservableProperty<Boolean>
    fun execute()
}

abstract class UICommandBase() : UICommand {
    override val canExecute: ObservableProperty<Boolean> = ObservableProperty(false)
}

class SimpleUICommand(val executeFn: suspend () -> Unit, val canExecuteFn: () -> Boolean) : UICommand {

    override val canExecute: ObservableProperty<Boolean> = ObservableProperty(canExecuteFn())

    override val isExecuting: ObservableProperty<Boolean> = ObservableProperty(false)

    override fun execute() {
        UIScope.launch {
            isExecuting.value = true
            try {
                executeFn()
            } finally {
                isExecuting.value = false
            }
        }
    }

    fun refreshCanExecute() {
        canExecute.value = canExecuteFn()
    }
}
