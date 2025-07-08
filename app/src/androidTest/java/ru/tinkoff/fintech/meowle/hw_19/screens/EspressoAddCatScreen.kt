package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.RootMatchers
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import ru.tinkoff.fintech.meowle.R
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice


class EspressoAddCatScreen {

    private val addCatTab = onView(withId(R.id.tab_btn_add))
    private val nameField = onView(withId(R.id.et_name))
    private val genderField = onView(withId(R.id.til_gender))
    private val descriptionField = onView(withId(R.id.cat_description))
    private val addCatButton = onView(withId(R.id.btn_add))
    private val photoPickIcon = onView(withId(R.id.iw_add_cat_avatar))

    fun openAddCat() {
        addCatTab.perform(click())
    }

    fun enterName(name: String) {
        nameField.perform(replaceText(name))
    }

    fun enterGender(gender: String) {
        genderField.perform(click())
        onView(withText(gender)).inRoot(RootMatchers.isPlatformPopup()).perform(click())
    }

    fun enterDescription(description: String) {
        descriptionField.perform(replaceText(description))
    }

    fun clickAddButton() {
        addCatButton.perform(click())
    }

    fun clickAddPhoto() {
        photoPickIcon.perform(click())
    }

    fun checkToastSuccess() {
        Thread.sleep(1000)
        onView(withText("Котик добавлен")).check(matches(isDisplayed()))
    }
}


