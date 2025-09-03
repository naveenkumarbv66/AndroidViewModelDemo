package com.naveen.viewmodeldemo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import android.util.Log

class TestViewModel : ViewModel() {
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

    private val _counter: MutableLiveData<Int> = MutableLiveData(0)
    val counter: LiveData<Int> = _counter

    fun increment() {
        val current = _counter.value ?: 0
        _counter.value = current + 1
    }

    fun getCounterValue(): Int {
        return _counter.value ?: 0
    }

    companion object {
        private const val TAG = "TestViewModel"
    }
}

