package com.example.dolgozat.data

import android.content.Context

object HabitReposatory {
    fun saveHabit(context: Context): Habit? {
        val prefs = context.getSharedPreferences("habit_data",
            Context.MODE_PRIVATE)
        val name = prefs.getString("name", null)
        val goal = prefs.getString("goal", null)
        return Habit(name, goal)
    }
}