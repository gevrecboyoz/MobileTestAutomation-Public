package com.migrosone.mobiletestautomation.tests

import io.qameta.allure.kotlin.Feature
import io.qameta.allure.kotlin.Severity
import io.qameta.allure.kotlin.SeverityLevel
import io.qameta.allure.kotlin.Story
import io.qameta.allure.kotlin.junit4.DisplayName
import org.junit.Test
import com.migrosone.mobiletestautomation.base.BaseTest
import com.migrosone.mobiletestautomation.pages.InitialPage
import com.migrosone.mobiletestautomation.util.TestDataFactory

@Feature("Authentication")
@Story("Sign Up")
class TC001_SignUpTest : BaseTest() {

    @Test
    @DisplayName("TC001-01 | Geçerli bilgilerle kayıt → Membership successful ekranı")
    @Severity(SeverityLevel.BLOCKER)
    fun signUp_withValidData_showsSuccessScreen() {
        val user = TestDataFactory.validUser()

        InitialPage(composeRule)
            .clickSignUp()
            .enterEmail(user.email)
            .enterPassword(user.password)
            .enterName(user.name)
            .clickSubmit()
            .assertSuccessMessageDisplayed()
    }

    @Test
    @DisplayName("TC001-02 | Kayıt sonrası Sign In Now → Sign In ekranına dönülür")
    @Severity(SeverityLevel.CRITICAL)
    fun signUp_thenClickSignInNow_navigatesToSignIn() {
        val user = TestDataFactory.validUser()

        InitialPage(composeRule)
            .clickSignUp()
            .enterEmail(user.email)
            .enterPassword(user.password)
            .enterName(user.name)
            .clickSubmit()
            .clickSignInNow()
            .assertOnSignInScreen()
    }
}