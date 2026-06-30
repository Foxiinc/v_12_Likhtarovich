package com.example.likhtarovich_v_12

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, SCHEMA) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NAME TEXT,
                $COLUMN_SHOW_EXPIRY INTEGER DEFAULT 1,
                $COLUMN_SHOW_PROMOTIONS INTEGER DEFAULT 1,
                $COLUMN_NOTIFY_READY INTEGER DEFAULT 0
            );
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // no-op
    }

    fun saveUser(name: String) {
        val db = writableDatabase
        db.delete(TABLE, null, null)
        val values = ContentValues().apply {
            put(COLUMN_NAME, name)
            put(COLUMN_SHOW_EXPIRY, 1)
            put(COLUMN_SHOW_PROMOTIONS, 1)
            put(COLUMN_NOTIFY_READY, 0)
        }
        db.insert(TABLE, null, values)
    }

    fun getUserName(): String? {
        val db = readableDatabase
        val cursor = db.query(TABLE, arrayOf(COLUMN_NAME), null, null, null, null, null)
        cursor.use {
            if (it.moveToFirst()) {
                return it.getString(0)
            }
        }
        return null
    }

    fun saveSettings(showExpiry: Boolean, showPromotions: Boolean, notifyReady: Boolean) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_SHOW_EXPIRY, if (showExpiry) 1 else 0)
            put(COLUMN_SHOW_PROMOTIONS, if (showPromotions) 1 else 0)
            put(COLUMN_NOTIFY_READY, if (notifyReady) 1 else 0)
        }
        db.update(TABLE, values, null, null)
    }

    fun getSettings(): SettingsState {
        val db = readableDatabase
        val cursor = db.query(
            TABLE,
            arrayOf(COLUMN_SHOW_EXPIRY, COLUMN_SHOW_PROMOTIONS, COLUMN_NOTIFY_READY),
            null,
            null,
            null,
            null,
            null
        )
        cursor.use {
            if (it.moveToFirst()) {
                return SettingsState(
                    showExpiry = it.getInt(0) == 1,
                    showPromotions = it.getInt(1) == 1,
                    notifyReady = it.getInt(2) == 1
                )
            }
        }
        return SettingsState()
    }

    fun resetSettings() {
        saveSettings(showExpiry = true, showPromotions = true, notifyReady = false)
    }

    data class SettingsState(
        val showExpiry: Boolean = true,
        val showPromotions: Boolean = true,
        val notifyReady: Boolean = false
    )

    companion object {
        const val DATABASE_NAME = "bank.db"
        const val SCHEMA = 1
        const val TABLE = "users"
        const val COLUMN_ID = "id"
        const val COLUMN_NAME = "name"
        const val COLUMN_SHOW_EXPIRY = "show_expiry"
        const val COLUMN_SHOW_PROMOTIONS = "show_promotions"
        const val COLUMN_NOTIFY_READY = "notify_ready"
    }
}
