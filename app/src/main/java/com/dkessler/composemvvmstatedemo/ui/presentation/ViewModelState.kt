package com.dkessler.composemvvmstatedemo.ui.presentation

sealed class ViewModelState
object Init: ViewModelState()
object Loading: ViewModelState()
object Error: ViewModelState() {
    var error: Throwable? = null
}
object FinishedOk: ViewModelState()
object Cancelled: ViewModelState()