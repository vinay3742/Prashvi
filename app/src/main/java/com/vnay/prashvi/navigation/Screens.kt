package com.vnay.prashvi.navigation

sealed class Screens(val route:String) {
    object Home: Screens("home")
    object Test: Screens("test")
    object Result: Screens("result")
}