package com.samsung.uni4_3.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

fun <T> CoroutineScope.debounce(
    waitMs: Long = 0L, destFun: (T) -> Unit
): (T) -> Unit{
    var job: Job? = null

    return { param: T ->
        job?.cancel()
        job = launch{
            delay(waitMs)
            destFun(param)
        }
    }
}
fun CoroutineScope.debounce(
    waitMs: Long = 0L, destFun: () -> Unit
): () -> Unit{
    var job: Job? = null

    return {
        job?.cancel()
        job = launch{
            delay(waitMs)
            destFun()
        }
    }
}