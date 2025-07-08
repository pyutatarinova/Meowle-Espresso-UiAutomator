package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert.assertEquals

class UiAutomatorSettingsScreen {

    private val uiDevice = UiDevice.getInstance(getInstrumentation())
    private val settingsButton = By.res("ru.tinkoff.fintech.meowle", "tab_btn_settings")
    private val logoutButton = By.res("ru.tinkoff.fintech.meowle", "logout_btn")
    private val userName = By.res("ru.tinkoff.fintech.meowle", "tw_desc_name")
    private val waitTimeout = 5_000L

    fun openSettings() {
        uiDevice.wait(Until.findObject(settingsButton), waitTimeout).click()
    }

    fun clickLogout() {
        uiDevice.wait(Until.findObject(logoutButton), waitTimeout).click()
    }

    fun checkName(expectedText: String) {
        val actualName = uiDevice.wait(Until.findObject(userName), waitTimeout).text
        assertEquals(expectedText, actualName)
    }
}
