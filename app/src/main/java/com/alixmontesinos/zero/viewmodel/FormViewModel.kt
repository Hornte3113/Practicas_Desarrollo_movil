package com.alixmontesinos.zero.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alixmontesinos.zero.data.room.FormEntity
import com.alixmontesinos.zero.data.room.FormRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class FormViewModel @Inject constructor(
    private val repo: FormRepository
) : ViewModel() {


    val entries: StateFlow<List<FormEntity>> = repo.getEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _nombreDraft = MutableStateFlow("")
    val nombre: StateFlow<String> = _nombreDraft.asStateFlow()

    private val _emailDraft = MutableStateFlow("")
    val email: StateFlow<String> = _emailDraft.asStateFlow()

    private val _telefonoDraft = MutableStateFlow("")
    val telefono: StateFlow<String> = _telefonoDraft.asStateFlow()

    private var isDraftLoaded = false

    init {
        viewModelScope.launch {
            val initialDraft = repo.getDraft().firstOrNull()
            if (initialDraft != null) {
                _nombreDraft.value = initialDraft.nombre
                _emailDraft.value = initialDraft.email
                _telefonoDraft.value = initialDraft.telefono
            }
            isDraftLoaded = true
        }

        combine(_nombreDraft, _emailDraft, _telefonoDraft) { nombre, email, telefono ->

            Triple(nombre, email, telefono)
        }
            .drop(1)
            .debounce(300L)
            .onEach { (nombre, email, telefono) ->

                if (isDraftLoaded) {
                    repo.updateDraft(nombre, email, telefono)
                }
            }
            .launchIn(viewModelScope)
    }

    fun onNombreChange(nuevoNombre: String) {
        _nombreDraft.value = nuevoNombre
    }

    fun onEmailChange(nuevoEmail: String) {
        _emailDraft.value = nuevoEmail
    }

    fun onTelefonoChange(nuevoTelefono: String) {
        _telefonoDraft.value = nuevoTelefono
    }

    fun save() {
        if (nombre.value.isNotBlank() && email.value.isNotBlank()) {
            viewModelScope.launch {
                repo.saveDraftAsEntry()
                // Limpiamos los campos después de guardar
                _nombreDraft.value = ""
                _emailDraft.value = ""
                _telefonoDraft.value = ""
            }
        }
    }
}
