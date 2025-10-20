package com.alixmontesinos.probando.ViewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class Counter : ViewModel(){
    private val _counter = mutableStateOf(0)
    val counter get() = _counter


    fun add(){
        _counter.value++



    }
}