package com.example.regalo.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GiftViewModel : ViewModel() {

    private val _isWrapped = MutableStateFlow(true)
    val isWrapped = _isWrapped.asStateFlow()

    fun unwrapGift() {
        _isWrapped.value = false
    }

    fun wrapGift() {
        _isWrapped.value = true
    }
}