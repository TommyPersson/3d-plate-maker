package utils.mvvm

import utils.launchUI

fun interface UIEventHandler<TPayload> {
    suspend fun invoke(event: TPayload)
}

open class UIEvent<TPayload> {

    private val listeners = mutableListOf<UIEventHandler<TPayload>>()

    operator fun plusAssign(handler: UIEventHandler<TPayload>) {
        listeners.add(handler)
    }

    fun trigger(payload: TPayload) {
        launchUI {
            listeners.forEach { it.invoke(payload) }
        }
    }
}

