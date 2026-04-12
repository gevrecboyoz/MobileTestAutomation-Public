package com.migrosone.mobiletestautomation.pages

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

class SignUpPage(private val rule: ComposeTestRule) {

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

    fun enterName(name: String) = apply {
        rule.onNode(hasSetTextAction() and hasText("Name"))
            .performTextClearance()
        rule.onNode(hasSetTextAction() and hasText("Name"))
            .performTextInput(name)
    }

    fun clickSubmit(): SignUpSuccessPage {
        rule.onNode(hasText("Sign Up") and hasClickAction()).performClick()
        return SignUpSuccessPage(rule)
    }
}