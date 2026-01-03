package com.example.learn_kotlin.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.learn_kotlin.ui.employees.EmployeesScreen
import com.example.learn_kotlin.ui.home.HomeScreen
import com.example.learn_kotlin.ui.project.ProjectScreen
import com.example.learn_kotlin.ui.reports.ReportsScreen
import com.example.learn_kotlin.ui.timesheet.TimeSheetScreen

@Composable
fun MainNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen()
        }
        composable(BottomNavItem.Project.route) {
            ProjectScreen()
        }
        composable(BottomNavItem.Employees.route) {
            EmployeesScreen()
        }
        composable(BottomNavItem.Timesheet.route) {
            TimeSheetScreen()
        }
        composable(BottomNavItem.Report.route) {
            ReportsScreen()
        }
    }
}
