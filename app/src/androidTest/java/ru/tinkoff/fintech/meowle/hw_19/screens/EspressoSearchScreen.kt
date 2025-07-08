package ru.tinkoff.fintech.meowle.hw_19.screens

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.pressImeActionButton
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import org.hamcrest.Matchers.containsString
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import ru.tinkoff.fintech.meowle.R


class EspressoSearchScreen {

    private val searchField = onView(withId(R.id.et_search))
    private val searchList = onView(withId(R.id.rv_search_result_list))

    fun searchCatName(name: String) {
        searchField.perform(replaceText(name), pressImeActionButton())
        Thread.sleep(1000)
    }

    fun checkFirstResultName(name: String) {
        searchList.check(matches(hasMinimumChildCount(1)))
        searchList.check(matches(hasDescendant(withText(containsString(name)))))
    }

    fun clickFirstResult() {
        searchList.check(matches(hasMinimumChildCount(1)))
        searchList.perform(RecyclerViewActions.actionOnItemAtPosition<ViewHolder>(0, click()))
        Thread.sleep(1000)
    }
}