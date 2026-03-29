package com.boussalh.todolist.navigation

sealed class Screen(val route : String) {
    data object Splash : Screen("splash")
    data object SignIn : Screen("sign_in")
    data object SignUp : Screen("sign_up")
    data object Home : Screen("home")
    data object AddTask : Screen("add_task")
    data object AllTask : Screen("all_task")
}