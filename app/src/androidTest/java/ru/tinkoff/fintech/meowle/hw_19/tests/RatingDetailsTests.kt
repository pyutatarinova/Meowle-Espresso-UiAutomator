package ru.tinkoff.fintech.meowle.hw_19.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoCatCardScreen
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoRatingScreen
import androidx.test.uiautomator.UiDevice


@RunWith(AndroidJUnit4::class)
class RatingDetailsTests {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<MainActivity>()

    private val expectedLikesNumber = "32767"
    private val catDescription = "Старое описание"
    private val newCatDescription = "Новое описание"
    private val device = UiDevice.getInstance(getInstrumentation())

    @Test
    fun likeTopLikedCatTest() {
        val ratingScreen = EspressoRatingScreen()
        val detailsScreen = EspressoCatCardScreen()
        ratingScreen.openRatingTab()
        ratingScreen.switchToTopLiked()
        ratingScreen.clickFirstCatInRating()
        detailsScreen.likeCat()
        detailsScreen.checkLikes(expectedLikesNumber)
        device.pressBack()
    }

    @Test
    fun editTopDislikedCatDescriptionTest() {
        val detailsScreen = EspressoCatCardScreen()
        val ratingScreen = EspressoRatingScreen()
        ratingScreen.openRatingTab()
        ratingScreen.switchToTopDisliked()
        ratingScreen.clickFirstCatInRating()
        detailsScreen.checkDescription(catDescription)
        detailsScreen.clickEditDescription()
        detailsScreen.checkDescriptionFieldEnabled()
        detailsScreen.editDescription(newCatDescription)
        detailsScreen.saveDescription()
        device.pressBack()
        ratingScreen.switchToTopDisliked()
        ratingScreen.clickFirstCatInRating()
        detailsScreen.checkDescription(newCatDescription)
    }
}
