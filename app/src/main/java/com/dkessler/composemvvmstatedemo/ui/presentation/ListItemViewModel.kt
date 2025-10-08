package com.dkessler.composemvvmstatedemo.ui.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ListItemViewModel: BaseViewModel() {
    companion object {
        private val TAG = ListItemViewModel::class.simpleName
    }

    init {
        Log.e(TAG, "init")
    }

    private var demoId: Int ?= 0

    private val _listData = MutableStateFlow(listOf<ListItem>())
    val listData = _listData
        .onStart {
            Log.e(TAG, "onStart")
            fetchData()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), listOf<ListItem>())

    private fun fetchData() {
        when (demoId) {
            0 -> loadNormalNetworkConditions()
            1 -> loadSlowConnection()
            2 -> loadErrorCondition()
        }
    }

    fun setDemoId(demoId: Int) {
        this.demoId = demoId
    }

    private fun loadNormalNetworkConditions() {
        viewModelScope.launch {
            Log.d(TAG, "fetchData: toggle loading normal network conditions")
            toggleLoading(true)
            // simulate a reasonably normal network response time
            delay(40)
            // set the data
            _listData.value = listOf(
                ListItem(1, "Item 1", "Description 1"),
                ListItem(2, "Item 2", "Description 2"),
                ListItem(3, "Item 3", "Description 3"),
                ListItem(4, "Item 4", "Description 4"),
                ListItem(5, "Item 5", "Description 5"),
                ListItem(6, "Item 6", "Description 6"),
                ListItem(7, "Item 7", "Description 7"),
                ListItem(8, "Item 8", "Description 8"),
                ListItem(9, "Item 9", "Description 9"),
                ListItem(10, "Item 10", "Description 10")
            )
            toggleLoading(false)
        }
    }

    private fun loadSlowConnection() {
        viewModelScope.launch {
            Log.d(TAG, "fetchData: toggle loading slow network conditions")
            toggleLoading(true)
            // simulate a long/delayed network response time
            delay(5000)
            // set the data
            _listData.value = listOf(
                ListItem(1, "Item 1", "Description 1"),
                ListItem(2, "Item 2", "Description 2"),
                ListItem(3, "Item 3", "Description 3"),
                ListItem(4, "Item 4", "Description 4"),
                ListItem(5, "Item 5", "Description 5"),
                ListItem(6, "Item 6", "Description 6"),
                ListItem(7, "Item 7", "Description 7"),
                ListItem(8, "Item 8", "Description 8"),
                ListItem(9, "Item 9", "Description 9"),
                ListItem(10, "Item 10", "Description 10")
            )
            toggleLoading(false)
        }
    }

    private fun loadErrorCondition() {
        viewModelScope.launch {
            Log.e(TAG, "fetchData: toggle loading with error condition")
            toggleLoading(true)
            // simulate a network error
            toggleError(Throwable("500: Network Error"))
        }
    }
}

data class ListItem(val id: Int, val title: String, val description: String)