package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testCombinedLayoutAndNavigation() {
        // 1. Verify main screen container is displayed initially
        onView(withId(R.id.mainScreenContainer)).check(matches(isDisplayed()))
        onView(withId(R.id.textView2)).check(matches(isDisplayed()))

        // 2. Click login button to navigate to login screen
        onView(withId(R.id.btnGoToLogin)).perform(click())

        // 3. Verify login screen container is displayed
        onView(withId(R.id.loginScreenContainer)).check(matches(isDisplayed()))
        onView(withId(R.id.etEmail)).check(matches(isDisplayed()))

        // 4. Click back button to return to main screen
        onView(withId(R.id.btnBackFromLogin)).perform(click())

        // 5. Verify main screen container is displayed again
        onView(withId(R.id.mainScreenContainer)).check(matches(isDisplayed()))
    }
}
