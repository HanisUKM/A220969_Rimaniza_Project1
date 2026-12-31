package com.example.a220969_rimaniza_project1

import androidx.compose.runtime.Composable

@Composable
fun EditNoteScreen(viewModel: StudeeViewModel, noteId: Int, onBackClick: () -> Unit) {
    val note = viewModel.notes.firstOrNull { it.id == noteId }
    NoteForm("Edit Note", null, note?.title.orEmpty(), note?.content.orEmpty(), onBackClick, note != null,
        onSave = { title, content -> viewModel.updateNote(noteId, title, content); onBackClick() },
        isEditing = true)
}
