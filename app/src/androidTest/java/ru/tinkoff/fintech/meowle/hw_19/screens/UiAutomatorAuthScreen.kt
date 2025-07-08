package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert.assertTrue

class UiAutomatorAuthScreen {

    private val uiDevice = UiDevice.getInstance(getInstrumentation())
    private val nameField = By.res("ru.tinkoff.fintech.meowle", "et_name")
    private val phoneField = By.res("ru.tinkoff.fintech.meowle", "et_phone")
    private val submitButton = By.res("ru.tinkoff.fintech.meowle", "submit_button")
    private val waitTimeout = 5_000L

    fun enterName(name: String) {
        uiDevice.wait(Until.findObject(nameField), waitTimeout).text = name
    }

    fun enterPhone(phone: String) {
        uiDevice.wait(Until.findObject(phoneField), waitTimeout).text = phone
    }

    fun clickSubmit() {
        uiDevice.wait(Until.findObject(submitButton), waitTimeout).click()
    }

    fun checkAuthScreenOpened() {
        val isAuthScreen = uiDevice.wait(Until.hasObject(nameField), waitTimeout)
        assertTrue("Экран авторизации не открылся", isAuthScreen)
    }
}
