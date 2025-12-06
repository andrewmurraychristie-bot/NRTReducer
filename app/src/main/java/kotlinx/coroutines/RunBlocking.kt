package kotlinx.coroutines

import kotlin.coroutines.startCoroutine

fun <T> runBlocking(block: suspend () -> T): T {
    // Hack: We can't easily run suspend functions in blocking mode without the runtime.
    // However, if the suspend function doesn't actually suspend (no delay, no context switch), 
    // we might be able to cast it? No, that's not how Continuation works.
    // 
    // Since we are in a standalone environment without coroutines-core, we are stuck.
    // OPTION A: Remove 'suspend' from NightlyAnalyst (modifies source).
    // OPTION B: Use a dummy Continuation.
    
    val resultRef = object { var value: T? = null }
    val continuation = object : kotlin.coroutines.Continuation<T> {
        override val context: kotlin.coroutines.CoroutineContext
            get() = kotlin.coroutines.EmptyCoroutineContext

        override fun resumeWith(result: Result<T>) {
            resultRef.value = result.getOrThrow()
        }
    }
    
    block.startCoroutine(continuation)
    return resultRef.value!!
}

// Extension to start coroutine (part of stdlib, should be available)
// Wait, startCoroutine is in kotlin.coroutines, available in stdlib.

