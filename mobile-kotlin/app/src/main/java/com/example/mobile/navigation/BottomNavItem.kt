package com.example.learn_kotlin.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
//import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {

    object Home : BottomNavItem(
        route = "home",
        title = "Home",
        icon = Icons.Filled.Home
    )

    object Employees : BottomNavItem(
        route = "employees",
        title = "Employees",
        icon = Icons.Filled.Person
    )

    object Project : BottomNavItem(
        route = "project",
        title = "Project",
        icon = Icons.Filled.Star
    )

    object Timesheet : BottomNavItem(
        route = "timesheet",
        title = "Timesheet",
        icon = Icons.Filled.DateRange
    )

    object Report : BottomNavItem(
        route = "report",
        title = "Report",
        icon = Icons.Filled.Share
    )
}
