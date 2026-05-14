package com.kreeda.ankana

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import java.util.UUID

class AppViewModel : ViewModel() {

    private val today = LocalDate.now()

    private val _profile = MutableStateFlow<TeamProfile?>(null)
    val profile: StateFlow<TeamProfile?> = _profile.asStateFlow()

    private val _bookings = MutableStateFlow(
        listOf(
            Booking(UUID.randomUUID().toString(), today, "06:00-08:00", Sport.CRICKET, "Tigers FC"),
            Booking(UUID.randomUUID().toString(), today.plusDays(1), "10:00-12:00", Sport.VOLLEYBALL, "Village Stars"),
            Booking(UUID.randomUUID().toString(), today.plusDays(2), "14:00-16:00", Sport.CRICKET, "Lion Hearts")
        )
    )
    val bookings: StateFlow<List<Booking>> = _bookings.asStateFlow()

    private val _challenges = MutableStateFlow(
        listOf(
            Challenge(UUID.randomUUID().toString(), Sport.CRICKET, "Red Wolves", "Nashik", today.plusDays(3), "Ready to challenge any village!"),
            Challenge(UUID.randomUUID().toString(), Sport.VOLLEYBALL, "Blue Eagles", "Pune", today.plusDays(1), "Come face us if you dare!"),
            Challenge(UUID.randomUUID().toString(), Sport.CRICKET, "Stone Kings", "Satara", today.plusDays(5), "We are the district champions!")
        )
    )
    val challenges: StateFlow<List<Challenge>> = _challenges.asStateFlow()

    private val _matches = MutableStateFlow(
        listOf(
            Match(UUID.randomUUID().toString(), "Tigers FC", "Red Wolves", Sport.CRICKET, 156, 134, today.minusDays(2)),
            Match(UUID.randomUUID().toString(), "Village Stars", "Blue Eagles", Sport.VOLLEYBALL, 25, 21, today.minusDays(3)),
            Match(UUID.randomUUID().toString(), "Lion Hearts", "Stone Kings", Sport.CRICKET, 201, 189, today.minusDays(5))
        )
    )
    val matches: StateFlow<List<Match>> = _matches.asStateFlow()

    fun setProfile(teamName: String, village: String) {
        _profile.value = TeamProfile(teamName, village)
    }

    fun bookSlot(date: LocalDate, timeSlot: String, sport: Sport, teamName: String): Boolean {
        if (_bookings.value.any { it.date == date && it.timeSlot == timeSlot }) return false
        _bookings.value = _bookings.value + Booking(UUID.randomUUID().toString(), date, timeSlot, sport, teamName)
        return true
    }

    fun postChallenge(sport: Sport, message: String) {
        val p = _profile.value ?: return
        _challenges.value = listOf(
            Challenge(UUID.randomUUID().toString(), sport, p.teamName, p.village, today, message)
        ) + _challenges.value
    }

    fun acceptChallenge(id: String) {
        val p = _profile.value ?: return
        _challenges.value = _challenges.value.map {
            if (it.id == id) it.copy(acceptedBy = p.teamName) else it
        }
    }

    fun postResult(teamA: String, teamB: String, sport: Sport, scoreA: Int, scoreB: Int) {
        _matches.value = listOf(
            Match(UUID.randomUUID().toString(), teamA, teamB, sport, scoreA, scoreB, today)
        ) + _matches.value
    }
}
