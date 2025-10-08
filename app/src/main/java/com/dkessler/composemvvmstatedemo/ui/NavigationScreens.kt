package com.dkessler.composemvvmstatedemo.ui

sealed class NavigationScreens(val route : String) {
    object MainScreen: NavigationScreens("main_screen")
    object ListItemScreen: NavigationScreens("list_item_screen")
}