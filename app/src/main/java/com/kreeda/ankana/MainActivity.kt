package com.kreeda.ankana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.SportsCricket
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kreeda.ankana.ui.theme.KreedaAnkanaTheme

enum class Screen { CALENDAR, BOOK, CHALLENGES, SCORES }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KreedaAnkanaTheme {
                val vm: AppViewModel = viewModel()
                KreedaAnkanaApp(vm)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KreedaAnkanaApp(vm: AppViewModel) {
    val profile by vm.profile.collectAsState()
    var currentScreen by remember { mutableStateOf(Screen.CALENDAR) }
    var onboardingDone by remember { mutableStateOf(false) }

    if (!onboardingDone && profile == null) {
        OnboardingDialog { teamName, village ->
            vm.setProfile(teamName, village)
            onboardingDone = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.SportsCricket, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
                        Spacer(Modifier.width(8.dp))
                        Text("Kreeda-Ankana", fontWeight = FontWeight.ExtraBold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar {
                listOf(
                    Triple(Screen.CALENDAR, Icons.Default.DateRange, "Calendar"),
                    Triple(Screen.BOOK, Icons.Default.Edit, "Book"),
                    Triple(Screen.CHALLENGES, Icons.Default.EmojiEvents, "Challenges"),
                    Triple(Screen.SCORES, Icons.Default.Leaderboard, "Scores")
                ).forEach { (screen, icon, label) ->
                    NavigationBarItem(
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        when (currentScreen) {
            Screen.CALENDAR -> CalendarScreen(vm, Modifier.padding(padding))
            Screen.BOOK -> BookSlotScreen(vm, Modifier.padding(padding))
            Screen.CHALLENGES -> ChallengeScreen(vm, Modifier.padding(padding))
            Screen.SCORES -> ScoreScreen(vm, Modifier.padding(padding))
        }
    }
}

@Composable
fun OnboardingDialog(onConfirm: (String, String) -> Unit) {
    var teamName by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = {},
        title = { Text("Welcome to Kreeda-Ankana!", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Your village ground organizer. Let's set you up!")
                OutlinedTextField(
                    value = teamName,
                    onValueChange = { teamName = it },
                    label = { Text("Your Team Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = village,
                    onValueChange = { village = it },
                    label = { Text("Your Village") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { if (teamName.isNotBlank() && village.isNotBlank()) onConfirm(teamName, village) },
                enabled = teamName.isNotBlank() && village.isNotBlank()
            ) {
                Text("Let's Play!", fontWeight = FontWeight.Bold)
            }
        }
    )
}
