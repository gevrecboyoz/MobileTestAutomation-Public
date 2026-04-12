package com.migrosone.mobiletestautomation.base

import android.content.Context
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onRoot
import com.migrosone.mobiletestautomation.MainActivity
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import org.junit.runner.RunWith
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onRoot
import android.graphics.Bitmap

@RunWith(AndroidJUnit4::class)
abstract class BaseTest {

    @get:Rule(order = 1)
    val composeRule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity> =
        createAndroidComposeRule<MainActivity>()

    @get:Rule(order = 2)
    val screenshotRule = object : TestWatcher() {
        override fun failed(e: Throwable?, description: Description?) {
            takeScreenshot(description?.methodName ?: "unknown_test")
        }
    }

    private lateinit var context: Context

    @Before
    open fun setUp() {
        context = InstrumentationRegistry.getInstrumentation().targetContext
        clearAuthPreferences()
    }

    @After
    open fun tearDown() { }

    private fun takeScreenshot(testName: String) {
        try {
            val bmp = composeRule.onRoot()
                .captureToImage()
                .asAndroidBitmap()

            val dir = java.io.File(
                InstrumentationRegistry.getInstrumentation()
                    .targetContext
                    .getExternalFilesDir(null),
                "screenshots"
            )
            dir.mkdirs()

            val file = java.io.File(dir, "FAILED_${testName}_${System.currentTimeMillis()}.png")
            file.outputStream().use { out ->
                bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    protected fun clearAuthPreferences() {
        context
            .getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
    }

    protected fun seedUser(name: String, email: String, password: String) {
        context
            .getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
            .edit()
            .putString("name", name)
            .putString("email", email)
            .putString("password", password)
            .commit()
    }
}