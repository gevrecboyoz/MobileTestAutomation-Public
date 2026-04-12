package com.migrosone.mobiletestautomation.pages

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

class ProfilePage(private val rule: ComposeTestRule) {

    fun assertWelcomeMessage(name: String) = apply {
        rule.onNodeWithText("Welcome, $name").assertIsDisplayed()
    }

    fun assertEmailDisplayed(email: String) = apply {
        rule.onNodeWithText("email: $email").assertIsDisplayed()
    }

    fun clickSignOut(): SignInPage {
        rule.onNode(hasText("Sign Out") and hasClickAction()).performClick()
        return SignInPage(rule)
    }

    fun assertOnProfileScreen() = apply {
        rule.onNode(hasText("Sign Out") and hasClickAction()).assertIsDisplayed()
    }
}