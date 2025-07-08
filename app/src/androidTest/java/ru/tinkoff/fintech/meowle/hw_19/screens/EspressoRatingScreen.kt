package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.recyclerview.widget.RecyclerView.ViewHolder
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import ru.tinkoff.fintech.meowle.R

class EspressoRatingScreen {

    private val ratingTab = onView(withId(R.id.tab_btn_rating))
    private val catsRatingList = onView(withId(R.id.rv_cats_list))
    private val topDislikesTab = onView(withText("Топ по дизлайкам"))
    private val topLikesTab = onView(withText("Топ по лайкам"))

    fun openRatingTab() {
        ratingTab.perform(click())
    }

    fun switchToTopDisliked() {
        topDislikesTab.perform(click())
    }

    fun switchToTopLiked() {
        topLikesTab.perform(click())
    }

    fun clickFirstCatInRating() {
        catsRatingList.perform(RecyclerViewActions.actionOnItemAtPosition<ViewHolder>(0, click()))
    }
}