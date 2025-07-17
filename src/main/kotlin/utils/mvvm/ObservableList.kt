package utils.mvvm

import kotlinx.coroutines.launch
import utils.UIScope
import java.util.function.IntFunction
import java.util.function.UnaryOperator

data class ListChangedEventData<TValue>(
    val new: List<TValue>,
)

class ListChangedEvent<TValue> : UIEvent<ListChangedEventData<TValue>>()

class ObservableList<TValue>(
    private val inner: MutableList<TValue> = mutableListOf(),
) : MutableList<TValue> by inner {

    val onListChanged = ListChangedEvent<TValue>()

    override fun add(element: TValue): Boolean {
        return inner.add(element).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun add(index: Int, element: TValue) {
        return inner.add(index, element).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun addAll(elements: Collection<TValue>): Boolean {
        return inner.addAll(elements).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun addAll(index: Int, elements: Collection<TValue>): Boolean {
        return inner.addAll(index, elements).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun clear() {
        return inner.clear().also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun remove(element: TValue): Boolean {
        return inner.remove(element).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun removeAll(elements: Collection<TValue>): Boolean {
        return inner.removeAll(elements).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun removeAt(index: Int): TValue {
        return inner.removeAt(index).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun retainAll(elements: Collection<TValue>): Boolean {
        return inner.retainAll(elements).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun set(index: Int, element: TValue): TValue {
        return inner.set(index, element).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    override fun replaceAll(operator: UnaryOperator<TValue>) {
        return inner.replaceAll(operator).also {
            onListChanged.trigger(ListChangedEventData(inner))
        }
    }

    @Suppress("OVERRIDE_DEPRECATION")
    override fun <T : Any?> toArray(generator: IntFunction<Array<out T>>): Array<out T> {
        throw NotImplementedError()
    }
}