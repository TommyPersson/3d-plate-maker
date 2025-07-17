package utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.swing.Swing
import kotlinx.coroutines.withContext
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

val UIContext = Dispatchers.Swing

val UIScope = CoroutineScope(UIContext)

val BackgroundContext = Dispatchers.Default

val BackgroundScope = CoroutineScope(BackgroundContext)

suspend fun <T> withUiScope(context: CoroutineContext = EmptyCoroutineContext, block: suspend CoroutineScope.() -> T): T {
    return withContext(UIContext + context, block)
}

fun runUI(block: suspend CoroutineScope.() -> Unit): Unit {
    runBlocking(UIContext, block)
}

fun launchUI(block: suspend CoroutineScope.() -> Unit): Unit {
    UIScope.launch { block() }
}