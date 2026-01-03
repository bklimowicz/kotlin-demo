package com.example.bk.demo.demo.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlayerViewModel: ViewModel() {
    private val _player = MutableStateFlow("Player 1")
    val player = _player.asStateFlow()
}