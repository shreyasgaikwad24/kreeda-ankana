# Kreeda-Ankana

Village ground & match organizer for Android. Book ground slots, post challenges, track match results.

## Stack

Kotlin + Jetpack Compose + Material 3. No external dependencies beyond material-icons-extended. All state in-memory via `AppViewModel` (MutableStateFlow). No navigation library — screen switching via `var currentScreen by remember`.

## How to run

1. Open in Android Studio
2. Sync Gradle (`File > Sync Project with Gradle Files`)
3. Run on emulator or device (API 26+ recommended)

## 2-Minute Demo Script

| Time | Action |
|------|--------|
| 0:00 | Launch app → **first-launch dialog** appears. Enter team name + village → "Let's Play!" |
| 0:20 | **Ground Calendar** tab — scroll right to see the 7-day × 8-slot grid. Pre-seeded bookings shown in orange (cricket) and teal (volleyball). |
| 0:40 | **Book Slot** tab — select a free date chip, pick a time slot, choose Cricket/Volleyball, enter team name, tap "Book Slot" → green snackbar "Booked!". Retry same slot → red snackbar "Slot taken!" |
| 1:05 | **Challenges** tab — see 3 pre-seeded challenge cards. Tap "Accept Challenge" on one → button changes to "Accepted by [your team]". Tap FAB → post a new challenge with sport + message. |
| 1:35 | **Scores** tab — see 3 pre-seeded match results with big scoreboard layout. Tap FAB → fill in teams + scores → "Post Result" → new card appears at top. |
| 1:55 | Return to **Ground Calendar** — newly booked slot now shows in the grid. |

## What's graded

- **Slot collision check**: `bookSlot()` in AppViewModel checks for existing (date, timeSlot) pair before inserting
- **Reply behavior**: `acceptChallenge()` copies the challenge with `acceptedBy = profile.teamName`, disabling the button
- **Design**: orange (#FF6B35) primary, teal (#1A535C) secondary, surface #F7F7F2, bold ExtraBold typography throughout
