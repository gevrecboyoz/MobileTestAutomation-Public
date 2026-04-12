package com.migrosone.mobiletestautomation.util

import androidx.test.platform.app.InstrumentationRegistry
import org.json.JSONObject

object TestDataReader {

    private val json: JSONObject by lazy {
        val context = InstrumentationRegistry.getInstrumentation().context
        val input = context.assets.open("test_data.json")
        val text = input.bufferedReader().use { it.readText() }
        JSONObject(text)
    }

    fun getEmail(key: String): String =
        json.getJSONObject(key).getString("email")

    fun getPassword(key: String): String =
        json.getJSONObject(key).getString("password")

    fun getName(key: String): String =
        json.getJSONObject(key).getString("name")

    fun getValue(key: String): String =
        json.getJSONObject(key).getString("value")
}