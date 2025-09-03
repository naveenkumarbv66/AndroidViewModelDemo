package com.naveen.viewmodeldemo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TestAndroidViewModel(application: Application) : AndroidViewModel(application) {
    init {
        Log.d(TAG, "init")
    }

    override fun onCleared() {
        Log.d(TAG, "onCleared")
        super.onCleared()
    }

    fun getString(): String {
        return this::class.java.simpleName
    }

    private val _countFlow: MutableStateFlow<Int> = MutableStateFlow(0)
    val countFlow: StateFlow<Int> = _countFlow

    private val _messageFlow: MutableStateFlow<String> = MutableStateFlow("")
    val messageFlow: StateFlow<String> = _messageFlow

    fun incrementCount() {
        _countFlow.value = _countFlow.value + 1
    }

    fun updateMessage(newMessage: String) {
        _messageFlow.value = newMessage
    }

    companion object {
        private const val TAG = "TestAndroidViewModel"
    }
}

