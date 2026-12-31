package com.example.a220969_rimaniza_project1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StudyScreen(
    viewModel: StudeeViewModel,
    onSubjectClick: (Int) -> Unit,
    onNotesClick: (Int) -> Unit,
    onAddSubjectClick: () -> Unit,
    onTasksClick: () -> Unit,
    onHomeClick: () -> Unit,
    onTimetableClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colors.background,
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().background(colors.surface)
                    .height(76.dp)
                    .padding(start = 8.dp, end = 8.dp, top = 4.dp, bottom = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FloatingNavItem(R.drawable.nav_tasks, "Tasks", false, onClick = onTasksClick)
                FloatingNavItem(R.drawable.nav_study, "Study", true)
                FloatingNavItem(R.drawable.nav_home, "Home", false, onClick = onHomeClick)
                FloatingNavItem(R.drawable.nav_timetable, "Timetable", false, onClick = onTimetableClick)
                FloatingNavItem(R.drawable.settings, "Settings", false, onClick = onSettingsClick)
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddSubjectClick,
                containerColor = colors.primary,
                contentColor = colors.onPrimary,
                shape = CircleShape,
                modifier = Modifier.size(58.dp)
            ) {
                Text(text = "+", fontSize = 32.sp, fontWeight = FontWeight.Light)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(20.dp))
            Text("My Study", style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, color = colors.primary)
            Spacer(Modifier.height(4.dp))
            Text("Your learning space", style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant)
            Spacer(Modifier.height(22.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = colors.primary)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Keep learning!", color = colors.onPrimary,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text("Organize your subjects and study notes in one place.",
                        color = colors.onPrimary.copy(alpha = 0.9f),
                        style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("My Subjects", style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold, color = colors.onSurface)
                Surface(color = colors.primaryFixed, shape = RoundedCornerShape(20.dp)) {
                    Text("${viewModel.subjects.size} Subjects",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        color = colors.primary,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                items(viewModel.subjects.size) { index ->
                    val subject = viewModel.subjects[index]
                    val id = viewModel.subjectId(index)
                    val count = viewModel.notesForSubject(id).size
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = colors.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Row(Modifier.fillMaxWidth().clickable { onSubjectClick(index) },
                                verticalAlignment = Alignment.CenterVertically) {

                                // Replaced emoji with an icon
                                Box(
                                    modifier = Modifier.size(48.dp)
                                        .background(colors.primaryFixed, RoundedCornerShape(14.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.book), // Change to your preferred book icon
                                        contentDescription = "Subject",
                                        tint = colors.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(subject.name, style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold, color = colors.onSurface)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(subject.code, style = MaterialTheme.typography.bodySmall,
                                        color = colors.onSurfaceVariant)
                                }
                                Text("›", fontSize = 24.sp, color = colors.onSurfaceVariant)
                            }

                            Spacer(Modifier.height(12.dp))

                            HorizontalDivider(color = colors.outlineVariant)
                            Row(Modifier.fillMaxWidth().clickable { onNotesClick(id) }.padding(top = 10.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Text("$count Study Notes", color = colors.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                Text("View Notes", color = colors.primary, fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }
        }
    }
}