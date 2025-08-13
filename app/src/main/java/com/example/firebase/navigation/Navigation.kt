package com.example.firebase.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firebase.Screens.NoteScreen
import com.example.firebase.Screens.addScreen
import com.example.firebase.Screens.login.EditNoteScreen
import com.example.firebase.Screens.login.Login
import com.example.firebase.Screens.login.singup

import com.example.firebase.auth.authviewmodel.autviewmodel
import com.example.firebase.note.NoteViewModel

@Composable
fun Navigation() {
    val navController=rememberNavController()
    val viewModel: autviewmodel = viewModel()
    val StartDestination=if (viewModel.isUserLoggedIn()){
        Routes.Note.route
    }else{
        Routes.Login.route
    }
    NavHost(navController = navController, startDestination = StartDestination){
        composable(Routes.Login.route){
            val authviewModel:autviewmodel=viewModel()
           Login(navController=navController,viewModel=authviewModel)
        }
        composable(Routes.Note.route){
            val noteViewModel:NoteViewModel=viewModel()
            NoteScreen(navController=navController,viewModel=noteViewModel)

        }
        composable(Routes.Add.route){
            val noteViewModel:NoteViewModel=viewModel()
            addScreen(navController=navController,viewModel=noteViewModel)

        }
        composable(Routes.singup.route){
            val authviewModel:autviewmodel=viewModel()
            singup(navController=navController,viewModel=authviewModel)
        }
        composable(Routes.Edit.route){
            val noteViewModel:NoteViewModel=viewModel()
            val noteId=it.arguments?.getString("noteId")
            EditNoteScreen(
                navController = navController, viewModel = noteViewModel,
                noteId = noteId ?: ""
            )
        }


    }

}