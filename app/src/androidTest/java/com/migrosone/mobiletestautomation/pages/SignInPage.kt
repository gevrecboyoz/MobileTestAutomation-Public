package com.migrosone.mobiletestautomation.pages

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

class SignInPage(private val rule: ComposeTestRule) {

    fun enterEmail(email: String) = apply {
        rule.onNode(hasSetTextAction() and hasText("Email"))
            .performTextClearance()
        rule.onNode(hasSetTextAction() and hasText("Email"))
            .performTextInput(email)
    }

    fun enterPassword(password: String) = apply {
        rule.onNode(hasSetTextAction() and hasText("Password"))
            .performTextClearance()
        rule.onNode(hasSetTextAction() and hasText("Password"))
            .performTextInput(password)
    }

    fun clickSubmit() = apply {
        rule.onNode(hasText("Sign In") and hasClickAction()).performClick()
    }

    fun assertEmailErrorDisplayed() = apply {
        rule.onNodeWithText("Email is required").assertIsDisplayed()
    }

    fun assertPasswordErrorDisplayed() = apply {
        rule.onNodeWithText("Password is required").assertIsDisplayed()
    }

    fun assertInvalidCredentialError() = apply {
        rule.onNodeWithText("User not found or incorrect credentials").assertIsDisplayed()
    }

    fun assertOnSignInScreen() = apply {
        rule.onNode(hasText("Sign In") and hasClickAction().not()).assertIsDisplayed()
    }
}