package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import org.hamcrest.Matchers.containsString
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.isEnabled
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import org.hamcrest.Matchers.allOf
import com.google.android.material.textfield.TextInputEditText
import ru.tinkoff.fintech.meowle.R


class EspressoCatCardScreen {

    private val catName = onView(withId(R.id.cat_name))
    private val likeButton = onView(withId(R.id.ib_like))
    private val likesNumber = onView(withId(R.id.tw_likes))
    private val descriptionField = onView(withId(R.id.cat_description))
    private val editDescriptionButton = onView(withId(R.id.btn_edit))
    private val descriptionEditField = onView(withId(R.id.til_desc))
    private val saveDescriptionButton = onView(withId(R.id.confirm_button))
    private val favoriteButton = onView(withId(R.id.ib_favorite))

    fun checkCardName(name: String) {
        catName.check(matches(withText(containsString(name))))
    }

    fun likeCat() {
        likeButton.perform(click())
    }

    fun clickEditDescription() {
        editDescriptionButton.perform(click())
    }

    fun checkDescriptionFieldEnabled() {
        descriptionEditField.check(matches(isEnabled()))
    }

    fun editDescription(newDescription: String) {
        onView(allOf(
            isDescendantOfA(withId(R.id.til_desc)),
            isAssignableFrom(TextInputEditText::class.java)
        )).perform(replaceText(newDescription))
        Thread.sleep(1000)
    }

    fun saveDescription() {
        saveDescriptionButton.perform(click())
    }

    fun checkLikes(expectedLikes: String) {
        likesNumber.check(matches(withText(expectedLikes)))
    }

    fun checkDescription(expectedDescription: String) {
        descriptionField.check(matches(withText(expectedDescription)))
    }

    fun clickFavoriteButton() {
        favoriteButton.perform(click())
    }
}