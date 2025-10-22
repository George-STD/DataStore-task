package com.example.compose5

import android.app.Application
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserViewModel(app: Application) : AndroidViewModel(app) {
    private val dataStore = app.dataStore
    private val NAME = stringPreferencesKey("name")
    private val EMAIL = stringPreferencesKey("email")
    val name = dataStore.data.map { it[NAME] ?: "No Name" }
        .stateIn(viewModelScope, SharingStarted.Lazily, "")
    val email = dataStore.data.map { it[EMAIL] ?: "No Email" }
        .stateIn(viewModelScope, SharingStarted.Lazily, "")

    fun saveUser(name: String, email: String) {
        viewModelScope.launch {
            dataStore.edit { prefs ->
                prefs[NAME] = name
                prefs[EMAIL] = email
            }
        }
    }

    fun removeUser(){
        viewModelScope.launch {
            dataStore.edit { prefs ->
                prefs.remove(NAME)
                prefs.remove(EMAIL)
            }
        }
    }
}