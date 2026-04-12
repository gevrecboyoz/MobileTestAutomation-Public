package com.migrosone.mobiletestautomation.pages

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

class SignUpSuccessPage(private val rule: ComposeTestRule) {

    fun assertSuccessMessageDisplayed() = apply {
        rule.onNodeWithText("Membership successful!").assertIsDisplayed()
    }

    fun clickSignInNow(): SignInPage {
        rule.onNode(hasText("Sign In Now") and hasClickAction()).performClick()
        return SignInPage(rule)
    }
}