package com.example.firebase.note

import android.net.Uri
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.firebase.model.Note
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.firestore.FirebaseFirestore

class NoteViewModel:ViewModel() {
private val firestore = FirebaseFirestore.getInstance()
   //private val storage = FirebaseStorage.getInstance()
    private val firebaseDatabase = FirebaseDatabase.getInstance().reference
     var notes=mutableStateListOf<Note>()
         private set
init{
    listenToFirestoreNotes()

}

    fun addNote(note: Note,onComplete:()->Unit) {
        firestore.collection("notes")//just to define name of the collection
            .add(note)//add the note to the collection
            .addOnSuccessListener { doc ->//real time database mei add kar rahe hai
                val pushNote = note.copy(id = doc.id)
                firebaseDatabase.child("notes").child(doc.id).setValue(pushNote)

                onComplete()


            }
    }

    fun updateNote(note:Note,onComplete: () -> Unit){
        if(note.id.isNullOrEmpty()) return
        firestore.collection("notes").document(note.id)
            .set(note)
            .addOnSuccessListener {
                firebaseDatabase.child("notes").child(note.id).setValue(note)//this and above line for storing in realtime database
                    .addOnSuccessListener {onComplete()}
            }
    }
    fun deleteNote(noteId: String) {
        firestore.collection("notes").document(noteId)
            .delete()
            .addOnSuccessListener {
                firebaseDatabase.child("notes").child(noteId).removeValue()

            }
    }

//In Firestore, data is stored in collections, and each collection has documents.
//
//    A collection is like a folder.
//
//    A document is like a file in that folder, with a unique ID.
//
//Example:
//
//Collection: notes
//    Document ID: abc123
//        title: "First Note"
//        content: "Hello world"
//    Document ID: xyz789
//        title: "Second Note"
//        content: "Offline test"


    private fun listenToFirestoreNotes() {
        firestore.collection("notes")
            .addSnapshotListener { snapshot, error ->
                if (error != null || snapshot == null) return@addSnapshotListener
                notes.clear()
                for (doc in snapshot.documents) {
                    val note = doc.toObject(Note::class.java)?.copy(id = doc.id)
                    note?.let { notes.add(it) }
                }
            }
    }


}









































//fun listenToNotes() {//data fetch                DATA OBSERVE
//        firebaseDatabase.child("notes").addValueEventListener(object: ValueEventListener{
//            override fun onDataChange(snapshot: DataSnapshot) {
//                notes.clear()
//                for(child in snapshot.children){
//                    val note=child.getValue(Note::class.java)
//                    note?.let{
//                        notes.add(it)
//                    }
//                }
//            }
//
//            override fun onCancelled(error: DatabaseError) {
//                Log.d("Firebase",error.message)
//            }
//
//
//        })
//    }  for realtime
