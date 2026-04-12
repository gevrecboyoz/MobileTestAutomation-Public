package com.migrosone.mobiletestautomation.pages

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

class InitialPage(private val rule: ComposeTestRule) {

    fun clickSignIn(): SignInPage {
        rule.onNode(hasText("Sign In") and hasClickAction()).performClick()
        return SignInPage(rule)
    }

    fun clickSignUp(): SignUpPage {
        rule.onNode(hasText("Sign Up") and hasClickAction()).performClick()
        return SignUpPage(rule)
    }
}