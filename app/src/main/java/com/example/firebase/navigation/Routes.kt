package com.example.firebase.navigation

import kotlinx.serialization.Serializable


    sealed class Routes (var route:String){
        @Serializable
        object Add: Routes("add_notes")
        object Note: Routes("Note_screen")
        object Login: Routes("login_screen")
        object singup: Routes("singup_screen")
        object Edit:Routes("edit_screen/{noteId}"){
            fun passId(noteId:String)="edit_screen/$noteId"
        }

    }
