package com.example.a220969_rimaniza_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun NotesTopBar(title: String, back: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    CenterAlignedTopAppBar(title = { Text(title, color = colors.primary, fontWeight = FontWeight.Bold) },
        navigationIcon = { IconButton(onClick = back) { Text("‹", fontSize = 30.sp) } },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = colors.background))
}

@Composable
fun StudyNotesScreen(viewModel: StudeeViewModel, subjectId: Int, onBackClick: () -> Unit,
                     onAddClick: () -> Unit, onNoteClick: (Int) -> Unit) {
    val colors = MaterialTheme.colorScheme
    val subject = viewModel.subjectForId(subjectId)
    val notes = viewModel.notesForSubject(subjectId)
    Scaffold(containerColor = colors.background, topBar = { NotesTopBar("Study Notes", onBackClick) },
        floatingActionButton = {
            if (subject != null) FloatingActionButton(
                onClick = onAddClick,
                containerColor = colors.primary,
                contentColor = colors.onPrimary,
                shape = CircleShape,
                modifier = Modifier.size(58.dp)
            ) {
                Text(text = "+", fontSize = 32.sp, fontWeight = FontWeight.Light)
            }
        }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 90.dp, top = 14.dp)) {
            if (subject == null) item { Text("Subject not found") }
            else {
                item {
                    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = colors.primary), modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = colors.onPrimary.copy(alpha = 0.20f), shape = RoundedCornerShape(12.dp), modifier = Modifier.size(48.dp)) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(painterResource(R.drawable.book), null, tint = colors.onPrimary, modifier = Modifier.size(24.dp))
                                    }
                                }
                                Spacer(Modifier.width(14.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(subject.code, color = colors.onPrimary.copy(alpha = 0.85f), fontSize = 12.sp)
                                    Text(subject.name, color = colors.onPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Spacer(Modifier.height(14.dp))
                            HorizontalDivider(color = colors.onPrimary.copy(alpha = 0.25f))
                            Spacer(Modifier.height(12.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("${notes.size} notes saved", color = colors.onPrimary, fontSize = 12.sp)
                                Spacer(Modifier.weight(1f))
                                Text("Your study space", color = colors.onPrimary.copy(alpha = 0.85f), fontSize = 11.sp)
                            }
                        }
                    }
                }
                item { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("My Notes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("${notes.size} Notes", color = colors.onSurfaceVariant, fontSize = 12.sp)
                } }
                if (notes.isEmpty()) item {
                    val dark = StudeePreferences.darkMode
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = if (dark) Color(0xFF302838) else Color(0xFFF4EDF9)),
                        border = BorderStroke(1.dp, if (dark) Color(0xFF48375E) else Color(0xFFE6DCEF))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Image(painterResource(R.drawable.notes_illustration), contentDescription = null,
                                modifier = Modifier.size(width = 155.dp, height = 120.dp))
                            Text("Start your first note", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.onSurface)
                            Text("Keep your ideas, lecture notes and important reminders in one place.",
                                modifier = Modifier.widthIn(max = 245.dp), textAlign = TextAlign.Center,
                                fontSize = 14.sp, color = colors.onSurfaceVariant)
                            Text("Tap + to add your first note.", fontSize = 12.sp,
                                fontWeight = FontWeight.Medium, color = colors.primary, textAlign = TextAlign.Center)
                        }
                    }
                }
                items(notes, key = { it.id }) { note ->
                    Card(onClick = { onNoteClick(note.id) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = colors.surface), elevation = CardDefaults.cardElevation(2.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = colors.primaryFixed, shape = RoundedCornerShape(12.dp)) {
                                    Icon(painterResource(R.drawable.notes), null, tint = colors.primary, modifier = Modifier.padding(10.dp).size(22.dp))
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(note.title, Modifier.weight(1f), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = colors.onSurface)
                                Text("›", fontSize = 24.sp, color = colors.onSurfaceVariant)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(note.content, fontSize = 14.sp, color = colors.onSurfaceVariant, maxLines = 3, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
    }
}
