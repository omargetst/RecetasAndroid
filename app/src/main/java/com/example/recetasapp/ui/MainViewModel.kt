package com.example.recetasapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetasapp.data.local.entity.RecetaEntity
import com.example.recetasapp.data.repository.RecetasRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: RecetasRepository
) : ViewModel() {

    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    private val _selectedTag = MutableStateFlow<String?>(null)
    val selectedTag: StateFlow<String?> = _selectedTag

    private val _recetas = MutableStateFlow<List<RecetaEntity>>(emptyList())
    val recetas: StateFlow<List<RecetaEntity>> = _recetas

    private val _allTags = MutableStateFlow<List<String>>(emptyList())
    val allTags: StateFlow<List<String>> = _allTags

    private val _selectedReceta = MutableStateFlow<RecetaEntity?>(null)
    val selectedReceta: StateFlow<RecetaEntity?> = _selectedReceta

    init {
        viewModelScope.launch {
            repository.getAllRecetas().map { recetas ->
                recetas.flatMap { it.tags }.distinct()
            }.collect { tags ->
                _allTags.value = tags
            }
        }

        viewModelScope.launch {
            combine(
                searchText,
                selectedTag
            ) { text, tag ->
                when {
                    text.isNotEmpty() -> repository.searchRecetas(text)
                    tag != null -> repository.filterRecetasByTag(tag)
                    else -> repository.getAllRecetas()
                }
            }.collect { flow ->
                flow.catch {
                    // Manejar errores si es necesario
                }.collect { recetas ->
                    _recetas.value = recetas
                }
            }
        }
    }

    fun onSearchTextChange(text: String) {
        _searchText.value = text
        _selectedTag.value = null
    }

    fun onTagSelected(tag: String?) {
        _selectedTag.value = tag
        _searchText.value = ""
    }

    fun onRecetaSelected(recetaId: Long) {
        viewModelScope.launch {
            _selectedReceta.value = repository.getRecetaById(recetaId).first()
        }
    }
}