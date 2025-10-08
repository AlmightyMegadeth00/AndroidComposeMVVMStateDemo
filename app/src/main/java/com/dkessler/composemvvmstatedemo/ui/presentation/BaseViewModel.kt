package com.dkessler.composemvvmstatedemo.ui.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

abstract class BaseViewModel: ViewModel() {
    companion object {
        private val TAG = BaseViewModel::class.simpleName
    }

    var viewModelState = MutableStateFlow<ViewModelState>(Init)
        private set

    fun toggleLoading(isLoading: Boolean) {
        Log.e(TAG, "toggleLoading: $isLoading")
        if (isLoading) {
            viewModelState.value = Loading
        } else {
            viewModelState.value = FinishedOk
        }
    }

    fun toggleError(error: Throwable? = null) {
        error?.let {
            val errorState = Error
            errorState.error = it
            viewModelState.value = Error
        }
    }
}