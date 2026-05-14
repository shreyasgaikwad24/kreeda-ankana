package com.kreeda.ankana

import java.time.LocalDate

data class TeamProfile(val teamName: String, val village: String)

enum class Sport { CRICKET, VOLLEYBALL }

data class Booking(
    val id: String,
    val date: LocalDate,
    val timeSlot: String,
    val sport: Sport,
    val teamName: String
)

data class Challenge(
    val id: String,
    val sport: Sport,
    val teamName: String,
    val village: String,
    val date: LocalDate,
    val message: String,
    val acceptedBy: String? = null
)

data class Match(
    val id: String,
    val teamA: String,
    val teamB: String,
    val sport: Sport,
    val scoreA: Int,
    val scoreB: Int,
    val date: LocalDate
)
