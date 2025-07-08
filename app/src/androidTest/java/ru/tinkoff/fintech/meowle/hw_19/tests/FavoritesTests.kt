package ru.tinkoff.fintech.meowle.hw_19.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoFavoritesScreen
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoRatingScreen
import ru.tinkoff.fintech.meowle.hw_19.screens.EspressoCatCardScreen
import androidx.test.uiautomator.UiDevice


@RunWith(AndroidJUnit4::class)
class FavoritesTests {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<MainActivity>()

    private val catName = "Чарлик"
    private val device = UiDevice.getInstance(getInstrumentation())

    @Test
    fun addCatToFavoritesFromRatingTest() {
        val ratingScreen = EspressoRatingScreen()
        val detailsScreen = EspressoCatCardScreen()
        val favoritesScreen = EspressoFavoritesScreen()
        ratingScreen.openRatingTab()
        ratingScreen.switchToTopLiked()
        ratingScreen.clickFirstCatInRating()
        detailsScreen.clickFavoriteButton()
        device.pressBack()
        favoritesScreen.openFavorites()
        favoritesScreen.checkCatInFavorites(catName)
    }

    @Test
    fun removeCatFromFavoritesTest() {
        val detailsScreen = EspressoCatCardScreen()
        val ratingScreen = EspressoRatingScreen()
        val favoritesScreen = EspressoFavoritesScreen()
        if (favoritesScreen.isFavoritesEmpty()) {
            ratingScreen.openRatingTab()
            ratingScreen.switchToTopLiked()
            ratingScreen.clickFirstCatInRating()
            detailsScreen.clickFavoriteButton()
            device.pressBack()
        }
        favoritesScreen.openFavorites()
        favoritesScreen.clickCatInFavorites(catName)
        detailsScreen.clickFavoriteButton()
        device.pressBack()
        favoritesScreen.checkNoCatInFavorites(catName)
    }
}
