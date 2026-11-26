package com.example.tasksapp

import androidx.activity.compose.setContent
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Rule

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    var currentWaterAmount = 100
    var streakDays = 0

    @Test
    fun counterIncrementsOnClick() {
        composeTestRule.setContent {
            WaterTrackerTask8()
        }

        currentWaterAmount = addWaterAmount(7)

        finishDay()

        currentWaterAmount = addWaterAmount(7)

        finishDay()

        currentWaterAmount = addWaterAmount(5)

        finishDay()
    }

    fun addWaterAmount(count:Int): Int {
        for(ignored in 1..count){
            currentWaterAmount+=250
            composeTestRule.onNodeWithText("+250 мл").performClick()
            composeTestRule.onNodeWithText("$currentWaterAmount мл").assertIsDisplayed()
        }
        return currentWaterAmount
    }

    fun finishDay(){
        composeTestRule.onNodeWithText("Завершить день").performClick()
        streakDays = if(currentWaterAmount>=1500) streakDays+1 else 0
        currentWaterAmount = 0
        composeTestRule.onNodeWithText("Кол-во соблюденных суточных норм: $streakDays").assertIsDisplayed()
        composeTestRule.onNodeWithText("$currentWaterAmount мл").assertIsDisplayed()
    }
}