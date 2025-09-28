// ProfileManager.kt
package com.example.nexa.profile

import android.content.Context
import java.util.UUID

object ProfileManager {
    private const val PREFS = "nexa_profile"
    private const val KEY_NAME = "name"
    private const val KEY_AVATAR = "avatar"
    private const val KEY_STATUS = "status"
    private const val KEY_NODE_ID = "node_id"

    fun isProfileSetup(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.contains(KEY_NAME) && prefs.contains(KEY_NODE_ID)
    }

    fun saveProfile(context: Context, name: String, avatar: String, status: String) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val nodeId = UUID.randomUUID().toString()
        prefs.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_AVATAR, avatar)
            .putString(KEY_STATUS, status)
            .putString(KEY_NODE_ID, nodeId)
            .apply()
    }

    fun getName(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_NAME, "") ?: ""

    fun getAvatar(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_AVATAR, "?") ?: "?"

    fun getStatus(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_STATUS, "") ?: ""

    fun getNodeId(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_NODE_ID, "") ?: ""
}
