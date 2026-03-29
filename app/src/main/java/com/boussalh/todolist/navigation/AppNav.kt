package com.boussalh.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.boussalh.todolist.Activities.AddTask.AddTaskScreen
import com.boussalh.todolist.Activities.AllTask.AllTaskScreen
import com.boussalh.todolist.Activities.Home.HomeScreen
import com.boussalh.todolist.Activities.SignIn.AuthMode
import com.boussalh.todolist.Activities.SignIn.SignIn
import com.boussalh.todolist.Activities.SplashScreen.SplashScreen
import com.boussalh.todolist.Domain.model.CategoryModel
import com.boussalh.todolist.Domain.model.Reminder
import com.boussalh.todolist.R
import com.boussalh.todolist.auth.AuthViewModel
import com.boussalh.todolist.presentation.MainViewModel

@Composable
fun AppNav(vm: AuthViewModel = viewModel()) {
    val nav = rememberNavController()
    val state by vm.state.collectAsState()
    val mainViewModel: MainViewModel = hiltViewModel()

    NavHost(navController = nav, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onStartClick = { nav.navigate(Screen.SignIn.route) }
            )
        }
        composable(Screen.SignIn.route) {
            SignIn(
                mode = AuthMode.SignIn,
                sign = { email, pass -> vm.signIn(email, pass) },
                onForgotPassword = {},
                onSwitch = { nav.navigate(Screen.SignUp.route) }
            )
            LaunchedEffect(state.user) { if (state.user != null) gotoHome(nav) }
        }
        composable(Screen.SignUp.route) {
            SignIn(
                mode = AuthMode.SignUp,
                sign = { email, pass -> vm.signUp(email, pass) },
                onSwitch = { nav.navigate(Screen.SignIn.route) }
            )
            LaunchedEffect(state.user) { if (state.user != null) gotoHome(nav) }
        }
        composable(Screen.Home.route) {
            val sampleCategories = remember {
                SnapshotStateList<CategoryModel>().apply {
                    add(CategoryModel(1, "Work", Color(0xFF2196F3), R.drawable.ic_work))
                    add(CategoryModel(2, "Personal", Color(0xFFFF5722), R.drawable.ic_personel))
                    add(CategoryModel(3, "Shopping", Color(0xFFFFC107), R.drawable.ic_shopping))
                    add(CategoryModel(4, "Health", Color(0xFFFFA3A3), R.drawable.ic_health))
                }
            }

            HomeScreen(
                categories = sampleCategories,
                onFabClick = { nav.navigate(Screen.AddTask.route) },
                allTaskClick = { nav.navigate(Screen.AllTask.route) },
                viewModel = mainViewModel,
            )
        }
        composable(Screen.AddTask.route) {
            val viewModel: MainViewModel = hiltViewModel() // ✅ Use Hilt
            AddTaskScreen(
                onCancelClick = { nav.navigate(Screen.Home.route) },
                onFabClick = { task, date ->
                    viewModel.insert(
                        Reminder(
                            task = task,
                            category = task, // or from your dropdown
                            selectedDate = date,
                            timeInMillis = System.currentTimeMillis(),
                            note = "",
                            isTaken = false,
                            isRepeat = false
                        )
                    )
                    nav.navigate(Screen.Home.route)
                }
            )
        }
        composable(Screen.AllTask.route) {
            AllTaskScreen(
                onFabClick = { nav.navigate(Screen.AddTask.route) },
            )
        }

    }

}

private fun gotoHome(nav: NavHostController) {
    nav.navigate(Screen.Home.route) {
        popUpTo(Screen.Splash.route) {
            inclusive = true
        }
        launchSingleTop = true
    }
}


