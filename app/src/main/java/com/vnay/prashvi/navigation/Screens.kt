package com.vnay.prashvi.navigation

sealed class Screens(val route:String) {
    object Home: Screens("home")
    object Test: Screens("test")
    object Result: Screens("result")
    object Classroom: Screens("classroom/{roomId}/{roomPassword}"){
        fun createRoute(roomId:String, roomPassword:String) = "classroom/$roomId/$roomPassword"
    }
}