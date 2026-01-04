package com.example.bk.demo.demo.screen.player

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.bk.demo.demo.viewmodels.PlayerViewModel

@Composable
fun SecondPlayerScreen(
    viewModel: PlayerViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val player = viewModel.player
    Column(modifier = modifier) {
        Text(text = "Second Player Screen", modifier = modifier)
    }
}