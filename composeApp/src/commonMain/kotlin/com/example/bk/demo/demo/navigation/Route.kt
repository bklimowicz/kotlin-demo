package com.example.bk.demo.demo.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route: NavKey {
    @Serializable
    data object FirstPlayer: Route, NavKey
    @Serializable
    data object SecondPlayer: Route, NavKey
}