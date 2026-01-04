package com.example.bk.demo.demo.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val icon: ImageVector,
    val title: String,
)

val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.FirstPlayer to BottomNavItem(
        icon = Icons.Outlined.Person,
        title = "First Player",
    ),
    Route.SecondPlayer to BottomNavItem(
        icon = Icons.Outlined.Person,
        title = "Second Player",
    )
)
