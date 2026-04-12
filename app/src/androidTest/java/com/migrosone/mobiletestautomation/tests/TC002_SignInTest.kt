package com.migrosone.mobiletestautomation.tests

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import io.qameta.allure.kotlin.Feature
import io.qameta.allure.kotlin.Severity
import io.qameta.allure.kotlin.SeverityLevel
import io.qameta.allure.kotlin.Story
import io.qameta.allure.kotlin.junit4.DisplayName
import org.junit.Test
import com.migrosone.mobiletestautomation.base.BaseTest
import com.migrosone.mobiletestautomation.pages.InitialPage
import com.migrosone.mobiletestautomation.pages.ProfilePage
import com.migrosone.mobiletestautomation.util.TestDataFactory
import com.migrosone.mobiletestautomation.util.TestDataReader

@Feature("Authentication")
@Story("Sign In")
class TC002_SignInTest : BaseTest() {

    @Test
    @DisplayName("TC002-01 | Doğru bilgilerle giriş → Profile ekranında Welcome mesajı")
    @Severity(SeverityLevel.BLOCKER)
    fun signIn_withValidCredentials_navigatesToProfile() {
        val user = TestDataFactory.validUser()
        seedUser(user.name, user.email, user.password)

        InitialPage(composeRule)
            .clickSignIn()
            .enterEmail(user.email)
            .enterPassword(user.password)
            .clickSubmit()

        ProfilePage(composeRule)
            .assertWelcomeMessage(user.name)
            .assertEmailDisplayed(user.email)
    }

    @Test
    @DisplayName("TC002-02 | Giriş sonrası Sign Out → Sign In ekranına dönülür")
    @Severity(SeverityLevel.CRITICAL)
    fun signIn_thenSignOut_returnsToSignIn() {
        val user = TestDataFactory.validUser()
        seedUser(user.name, user.email, user.password)

        InitialPage(composeRule)
            .clickSignIn()
            .enterEmail(user.email)
            .enterPassword(user.password)
            .clickSubmit()

        ProfilePage(composeRule)
            .assertOnProfileScreen()
            .clickSignOut()
            .assertOnSignInScreen()
    }

    @Test
    @DisplayName("TC002-03 | Yanlış şifre → hata mesajı görünür")
    @Severity(SeverityLevel.CRITICAL)
    fun signIn_withWrongPassword_showsError() {
        val user = TestDataFactory.validUser()
        seedUser(user.name, user.email, user.password)

        InitialPage(composeRule)
            .clickSignIn()
            .enterEmail(user.email)
            .enterPassword(TestDataReader.getPassword("wrongPassword"))
            .clickSubmit()
            .assertInvalidCredentialError()
    }    }