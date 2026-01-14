package com.example.racetracker

import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Test

import org.junit.Assert.*



class RaceParticipantsTest {

    private val raceParticipants  =  RaceParticipants(
        ""
    )
    @Test
    fun raceParticipant_RaceStarted_ProgressUpdated() = runTest {
        val expectedProgress  = 1
        launch { raceParticipants.run() }
        advanceTimeBy(raceParticipants.progressDelayMillis)
        runCurrent()
        assertEquals(expectedProgress , raceParticipants.currentProgress)

    }
    @Test
    fun raceParticipant_RaceFinished_ProgressUpdated() = runTest {
        val expectedProgress = 100
        launch { raceParticipants.run() }
        advanceTimeBy(raceParticipants.maxProgress *raceParticipants.progressDelayMillis)
        runCurrent()
        assertEquals(expectedProgress , raceParticipants.currentProgress)
    }

}