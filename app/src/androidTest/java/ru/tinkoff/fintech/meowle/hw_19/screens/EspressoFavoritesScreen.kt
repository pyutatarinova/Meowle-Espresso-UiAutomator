package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.recyclerview.widget.RecyclerView.ViewHolder
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.matcher.ViewMatchers.withText
import ru.tinkoff.fintech.meowle.R

class EspressoFavoritesScreen {

    private val favoritesTab = onView(withId(R.id.tab_btn_favourite))
    private val favoritesList = onView(withId(R.id.rv_cats_list))

    fun openFavorites() {
        favoritesTab.perform(click())
    }

    fun clickCatInFavorites(catName: String) {
        favoritesList.perform(
            RecyclerViewActions.actionOnItem<ViewHolder>(
                hasDescendant(withText(catName)),
                click()
            )
        )
    }

    fun checkCatInFavorites(catName: String) {
        favoritesList.check(matches(hasDescendant(withText(catName))))
    }

    fun checkNoCatInFavorites(catName: String) {
        Thread.sleep(1000)
        onView(withText(catName)).check(doesNotExist())
    }

    fun isFavoritesEmpty(): Boolean {
        return try {
            onView(withId(R.id.rv_cats_list)).check(matches(isDisplayed()))
            false
        } catch (e: NoMatchingViewException) {
            true
        }
    }
}
