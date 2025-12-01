package com.example.dolgozat.data

import android.content.Context

object UserRepository {
    fun saveUser(context: Context, user: User){
        val pref = context.getSharedPreferences("user_data",
            Context.MODE_PRIVATE)
        pref.edit().apply{
            putString("email", user.email)
            putString("password", user.password)
            apply()
        }
    }

    fun loadUser(context: Context): User? {
        val prefs = context.getSharedPreferences("user_data",
            Context.MODE_PRIVATE)
        val email = prefs.getString("email", null)
        val password = prefs.getString("password", null)
        if (email == null || password == null) return null
        return User(email, password)
    }

    fun setRememberMe(context: Context, remember: Boolean){
        val prefs = context.getSharedPreferences("user_data",
            Context.MODE_PRIVATE)
        prefs.edit().putBoolean("remember",
            remember).apply()
    }

    fun isRemembered(context: Context): Boolean{
        val prefs = context.getSharedPreferences("user_data",
            Context.MODE_PRIVATE)
        return  prefs.getBoolean("remember", false)
    }


}