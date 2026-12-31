package com.example.a220969_rimaniza_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    viewModel: StudeeViewModel,
    onBackClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    // Keep draft input separate from saved profile until Save Changes.
    var name by rememberSaveable { mutableStateOf(viewModel.profileName) }
    var matric by rememberSaveable { mutableStateOf(viewModel.matricNumber) }
    var programme by rememberSaveable { mutableStateOf(viewModel.programme) }
    val fieldShape = RoundedCornerShape(16.dp)
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = colors.primary,
        unfocusedBorderColor = colors.outlineVariant,
        focusedContainerColor = colors.surface,
        unfocusedContainerColor = colors.surface
    )

    Scaffold(
        containerColor = colors.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Edit Profile", fontWeight = FontWeight.Bold, color = colors.primary) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Text("‹", fontSize = 30.sp, color = colors.onBackground)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = colors.background,
                    titleContentColor = colors.onBackground
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .imePadding().verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box(Modifier.size(96.dp).background(
                    if (StudeePreferences.darkMode) Color(0xFF48375E) else Color(0xFFE9DAFC), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Icon(painterResource(R.drawable.account), "Profile", tint = colors.primary,
                        modifier = Modifier.size(48.dp))
                }
            }
            OutlinedTextField(name, { name = it }, label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(), singleLine = true, shape = fieldShape, colors = fieldColors)
            OutlinedTextField(matric, { matric = it }, label = { Text("Matric Number") },
                modifier = Modifier.fillMaxWidth(), singleLine = true, shape = fieldShape, colors = fieldColors)
            OutlinedTextField(programme, { programme = it }, label = { Text("Programme") },
                modifier = Modifier.fillMaxWidth(), singleLine = true, shape = fieldShape, colors = fieldColors)
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = {
                    viewModel.updateProfile(name, matric, programme)
                    onBackClick()
                },
                enabled = name.isNotBlank() && matric.isNotBlank() && programme.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = fieldShape,
                colors = ButtonDefaults.buttonColors(containerColor = colors.primary)
            ) { Text("Save Changes", fontSize = 16.sp, fontWeight = FontWeight.Bold) }
            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = fieldShape
            ) { Text("Cancel") }
        }
    }
}
