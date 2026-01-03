package com.example.learn_kotlin.ui.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.learn_kotlin.navigation.BottomNavItem


@Composable
fun BottomBar(navController: NavHostController) {
    val items: List<BottomNavItem> = listOf(
        BottomNavItem.Home,
        BottomNavItem.Employees,
        BottomNavItem.Project,
        BottomNavItem.Timesheet,
        BottomNavItem.Report,
    )

    NavigationBar {
        val currentRoute = navController
            .currentBackStackEntryAsState().value?.destination?.route

        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
//                colors = {NavigationBarItemDefaults.colors(
//                    selectedIconColor = Color(0xFF1976D2),
//                    unselectedIconColor = Color.Gray,
//                    selectedTextColor = Color(0xFF1976D2),
//                    unselectedTextColor = Color.Gray,
//                    indicatorColor = Color(0x221976D2) // nền khi selected
//                ),
//                containerColor = {Color.White}
            )
        }
    }
}
