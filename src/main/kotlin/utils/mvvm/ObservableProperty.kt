package utils.mvvm

import kotlin.properties.Delegates.observable

interface ReadOnlyObservableProperty<TValue> {
    val value: TValue
    val onPropertyChanged: PropertyChangedEvent<TValue>
}

class ObservableProperty<TValue>(init: TValue) : ReadOnlyObservableProperty<TValue> {
    override var value by observable(init) { _, oldValue, newValue ->
        if (newValue != oldValue) {
            onPropertyChanged.trigger(OldAndNewValue(oldValue, newValue))
        }
    }

    override val onPropertyChanged = PropertyChangedEvent<TValue>()

    override fun toString(): String {
        return value.toString()
    }
}

data class OldAndNewValue<TValue>(
    val old: TValue,
    val new: TValue
)

class PropertyChangedEvent<TValue> : UIEvent<OldAndNewValue<TValue>>()

fun <TValue> ObservableProperty<TValue>.bind(other: ObservableProperty<TValue>, twoWay: Boolean = true) {
    this.onPropertyChanged += {
        other.value = it.new
    }

    if (twoWay) {
        other.onPropertyChanged += {
            this.value = it.new
        }
    }
}
