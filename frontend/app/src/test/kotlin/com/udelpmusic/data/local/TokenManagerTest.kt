package com.udelpmusic.data.local

import android.content.Context
import android.content.SharedPreferences
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class TokenManagerTest {

    private lateinit var context: Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor
    private lateinit var tokenManager: TokenManager

    @Before
    fun setup() {
        context = mockk()
        sharedPreferences = mockk()
        editor = mockk(relaxed = true)

        every { context.getSharedPreferences("udelp_prefs", Context.MODE_PRIVATE) } returns sharedPreferences
        every { sharedPreferences.edit() } returns editor
        every { editor.putString(any(), any()) } returns editor
        every { editor.remove(any()) } returns editor

        tokenManager = TokenManager(context)
    }

    @Test
    fun `saveToken should store token in shared preferences`() {
        tokenManager.saveToken("test_token")
        verify { editor.putString("jwt_token", "test_token") }
        verify { editor.apply() }
    }

    @Test
    fun `getToken should retrieve token from shared preferences`() {
        every { sharedPreferences.getString("jwt_token", null) } returns "test_token"
        val token = tokenManager.getToken()
        assertEquals("test_token", token)
    }

    @Test
    fun `clearToken should remove token from shared preferences`() {
        tokenManager.clearToken()
        verify { editor.remove("jwt_token") }
        verify { editor.apply() }
    }
}
