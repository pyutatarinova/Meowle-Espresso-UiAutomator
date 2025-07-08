package ru.tinkoff.fintech.meowle.hw_19.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.tinkoff.fintech.meowle.hw_19.screens.UiAutomatorAuthScreen
import ru.tinkoff.fintech.meowle.hw_19.screens.UiAutomatorSettingsScreen
import ru.tinkoff.fintech.meowle.presentation.view.AuthActivity


@RunWith(AndroidJUnit4::class)
class AuthTests {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<AuthActivity>()

    private val name = "Пользователь"
    private val phone = "+72345678903"

    @Test
    fun logoutTest() {
        val authScreen = UiAutomatorAuthScreen()
        val settingsScreen = UiAutomatorSettingsScreen()
        authScreen.enterName(name)
        authScreen.enterPhone(phone)
        authScreen.clickSubmit()
        settingsScreen.openSettings()
        settingsScreen.clickLogout()
        authScreen.checkAuthScreenOpened()
    }

    @Test
    fun checkNameInSettingsTest() {
        val authScreen = UiAutomatorAuthScreen()
        val settingsScreen = UiAutomatorSettingsScreen()
        authScreen.enterName(name)
        authScreen.enterPhone(phone)
        authScreen.clickSubmit()
        settingsScreen.openSettings()
        settingsScreen.checkName(name)
    }
}
