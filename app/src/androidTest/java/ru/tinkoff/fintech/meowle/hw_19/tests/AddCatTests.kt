package ru.tinkoff.fintech.meowle.hw_19.tests

import android.content.Intent
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.intent.matcher.IntentMatchers.hasType
import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.allOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoAddCatScreen

@RunWith(AndroidJUnit4::class)
class AddCatTests {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<MainActivity>()

    private val catName = "Пепсичка"
    private val catGender = "Жен."
    private val catDescription = "Милый кот"

    @Test
    fun successfulAddCatTest() {
        val addCatScreen = EspressoAddCatScreen()
        addCatScreen.openAddCat()
        addCatScreen.enterName(catName)
        addCatScreen.enterGender(catGender)
        addCatScreen.enterDescription(catDescription)
        addCatScreen.clickAddButton()
        addCatScreen.checkToastSuccess()
    }

    @Test
    fun openPhotoPickerTest() {
        val addCatScreen = EspressoAddCatScreen()
        Intents.init()
        addCatScreen.openAddCat()
        addCatScreen.clickAddPhoto()
        intended(allOf(
            hasAction(Intent.ACTION_OPEN_DOCUMENT),
            hasType("image/jpeg")
        ))
        Intents.release()
    }
}


