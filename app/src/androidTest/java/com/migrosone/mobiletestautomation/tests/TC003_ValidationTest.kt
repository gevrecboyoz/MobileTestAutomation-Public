package com.migrosone.mobiletestautomation.tests

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import io.qameta.allure.kotlin.Feature
import io.qameta.allure.kotlin.Issue
import io.qameta.allure.kotlin.Severity
import io.qameta.allure.kotlin.SeverityLevel
import io.qameta.allure.kotlin.Story
import io.qameta.allure.kotlin.junit4.DisplayName
import org.junit.Ignore
import org.junit.Test
import com.migrosone.mobiletestautomation.base.BaseTest
import com.migrosone.mobiletestautomation.pages.InitialPage
import com.migrosone.mobiletestautomation.pages.SignInPage
import com.migrosone.mobiletestautomation.util.TestDataReader

@Feature("Validation")
@Story("Form Validation")
class TC003_ValidationTest : BaseTest() {

    @Test
    @DisplayName("TC003-01 | SignIn — boş email → 'Email is required'")
    @Severity(SeverityLevel.NORMAL)
    fun signIn_emptyEmail_showsEmailError() {
        InitialPage(composeRule)
            .clickSignIn()
            .enterPassword(TestDataReader.getPassword("emptyFieldTest"))
            .clickSubmit()
            .assertEmailErrorDisplayed()
    }

    @Test
    @DisplayName("TC003-02 | SignIn — boş şifre → 'Password is required'")
    @Severity(SeverityLevel.NORMAL)
    fun signIn_emptyPassword_showsPasswordError() {
        InitialPage(composeRule)
            .clickSignIn()
            .enterEmail(TestDataReader.getEmail("emptyFieldTest"))
            .clickSubmit()
            .assertPasswordErrorDisplayed()
    }

    @Test
    @DisplayName("TC003-03 | SignIn iki alan boş → iki hata birden")
    @Severity(SeverityLevel.NORMAL)
    fun signIn_bothFieldsEmpty_showsBothErrors() {
        InitialPage(composeRule).clickSignIn()
        SignInPage(composeRule)
            .clickSubmit()
            .assertEmailErrorDisplayed()
            .assertPasswordErrorDisplayed()
    }

    @Test
    @DisplayName("TC003-04 | Var olmayan kullanıcı → credential hatası")
    @Severity(SeverityLevel.NORMAL)
    fun signIn_nonExistentUser_showsCredentialError() {
        InitialPage(composeRule)
            .clickSignIn()
            .enterEmail(TestDataReader.getEmail("wrongCredentials"))
            .enterPassword(TestDataReader.getPassword("wrongCredentials"))
            .clickSubmit()
            .assertInvalidCredentialError()
    }

    @Test
    @Ignore("DEFECT-001: SignUpScreen boş alan validasyonu yok. Fix sonrası aktifleştir.")
    @DisplayName("TC003-05 | [KNOWN BUG] SignUp boş alanlar → hata mesajları gösterilmeli")
    @Issue("DEFECT-001")
    @Severity(SeverityLevel.CRITICAL)
    fun signUp_emptyFields_shouldShowErrors() {
        InitialPage(composeRule)
            .clickSignUp()
            .clickSubmit()
        composeRule.onNode(hasText("Name is required")).assertIsDisplayed()
    }

    @Test
    @Ignore("DEFECT-002: Email format validasyonu yok. Fix sonrası aktifleştir.")
    @DisplayName("TC003-06 | [KNOWN BUG] SignUp geçersiz email → format hatası")
    @Issue("DEFECT-002")
    @Severity(SeverityLevel.NORMAL)
    fun signUp_invalidEmailFormat_shouldShowError() {
        InitialPage(composeRule)
            .clickSignUp()
            .enterName(TestDataReader.getName("validUser"))
            .enterEmail(TestDataReader.getEmail("invalidEmail"))
            .enterPassword(TestDataReader.getPassword("validUser"))
            .clickSubmit()
        composeRule.onNode(hasText("Invalid email format")).assertIsDisplayed()
    }
}