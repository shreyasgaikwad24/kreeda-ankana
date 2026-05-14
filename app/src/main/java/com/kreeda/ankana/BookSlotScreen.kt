package com.kreeda.ankana

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val BOOK_SLOTS = listOf(
    "06:00-08:00", "08:00-10:00", "10:00-12:00", "12:00-14:00",
    "14:00-16:00", "16:00-18:00", "18:00-20:00", "20:00-22:00"
)

@Composable
fun BookSlotScreen(vm: AppViewModel, modifier: Modifier = Modifier) {
    val profile by vm.profile.collectAsState()
    val today = remember { LocalDate.now() }
    val days = remember { (0..6).map { today.plusDays(it.toLong()) } }
    val dayFmt = remember { DateTimeFormatter.ofPattern("EEE M/d") }

    var selectedDay by remember { mutableStateOf(today) }
    var selectedSlot by remember { mutableStateOf(BOOK_SLOTS[0]) }
    var selectedSport by remember { mutableStateOf(Sport.CRICKET) }
    var teamName by remember(profile) { mutableStateOf(profile?.teamName ?: "") }
    var isError by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Book a Slot",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold
            )

            // Date selection
            Text("Select Date", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(days) { day ->
                    FilterChip(
                        selected = selectedDay == day,
                        onClick = { selectedDay = day },
                        label = { Text(day.format(dayFmt)) },
                        leadingIcon = if (selectedDay == day) {
                            { Icon(Icons.Default.Check, null) }
                        } else null
                    )
                }
            }

            // Time slot selection
            Text("Select Time Slot", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(BOOK_SLOTS) { slot ->
                    FilterChip(
                        selected = selectedSlot == slot,
                        onClick = { selectedSlot = slot },
                        label = { Text(slot.take(5)) }
                    )
                }
            }

            // Sport toggle
            Text("Sport", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FilterChip(
                    selected = selectedSport == Sport.CRICKET,
                    onClick = { selectedSport = Sport.CRICKET },
                    label = { Text("Cricket") },
                    leadingIcon = if (selectedSport == Sport.CRICKET) {
                        { Icon(Icons.Default.Check, null) }
                    } else null
                )
                FilterChip(
                    selected = selectedSport == Sport.VOLLEYBALL,
                    onClick = { selectedSport = Sport.VOLLEYBALL },
                    label = { Text("Volleyball") },
                    leadingIcon = if (selectedSport == Sport.VOLLEYBALL) {
                        { Icon(Icons.Default.Check, null) }
                    } else null
                )
            }

            // Team name
            OutlinedTextField(
                value = teamName,
                onValueChange = { teamName = it },
                label = { Text("Team Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Submit
            Button(
                onClick = {
                    val success = vm.bookSlot(selectedDay, selectedSlot, selectedSport, teamName)
                    isError = !success
                    scope.launch {
                        snackbarHostState.showSnackbar(if (success) "Booked!" else "Slot taken!")
                    }
                },
                enabled = teamName.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Book Slot", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) { data ->
            Snackbar(
                snackbarData = data,
                containerColor = if (isError) Color(0xFFB71C1C) else Color(0xFF2E7D32),
                contentColor = Color.White
            )
        }
    }
}
