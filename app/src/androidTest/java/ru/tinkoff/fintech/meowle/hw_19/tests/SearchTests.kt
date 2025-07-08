package ru.tinkoff.fintech.meowle.hw_19.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoCatCardScreen
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoSearchScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity


@RunWith(AndroidJUnit4::class)
class SearchTests {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<MainActivity>()

    private val catName = "Барсик"

    @Test
    fun positiveSearchTest() {
        val searchScreen = EspressoSearchScreen()
        searchScreen.searchCatName(catName)
        searchScreen.checkFirstResultName(catName)
    }

    @Test
    fun goToDetailsTest() {
        val searchScreen = EspressoSearchScreen()
        val catCardScreen = EspressoCatCardScreen()
        searchScreen.searchCatName(catName)
        searchScreen.clickFirstResult()
        catCardScreen.checkCardName(catName)
    }
}
