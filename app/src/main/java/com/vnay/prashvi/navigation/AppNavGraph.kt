package com.vnay.prashvi.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vnay.prashvi.screens.classroom.Classroom
import com.vnay.prashvi.screens.classroom.JoinRoomBottomSheet
import com.vnay.prashvi.screens.home.HomeScreen
import com.vnay.prashvi.screens.result.ResultScreen
import com.vnay.prashvi.screens.test.TestScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.Home.route
    ) {
        composable(Screens.Home.route) {
            HomeScreen(navController)
        }
        composable(Screens.Test.route){
            TestScreen()
        }
        composable(Screens.Result.route) {
            ResultScreen()
        }
        composable(Screens.Classroom.route){
            val roomId = it.arguments?.getString("roomId")
            val roomPassword = it.arguments?.getString("roomPassword")
            if(roomId!=null && roomPassword!=null){
                //classroom, fix it and pass parameters
                Classroom(
                    roomId,roomPassword, navController
                )
            }
        }
    }
}