package com.alixmontesinos.zero.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alixmontesinos.zero.data.datastore.ThemePreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val prefs: ThemePreferences
) : ViewModel() {

    val isDark: StateFlow<Boolean> =
        prefs.isDarkFlow
            .map { it }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun toggle() = viewModelScope.launch {
        prefs.setDark(!isDark.value)
    }

    fun setDark(enabled: Boolean) = viewModelScope.launch {
        prefs.setDark(enabled)
    }
}
