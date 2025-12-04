package com.example.laba4.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.laba4.data.model.University
import com.example.laba4.data.repository.UniversityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class UniversitiesViewModel(
    private val repository: UniversityRepository
) : ViewModel() {

    private val _universities = MutableStateFlow<List<University>>(emptyList())
    val universities: StateFlow<List<University>> = _universities.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadUniversities()
    }

    private fun loadUniversities() {
        // Спочатку завантажуємо дані з БД
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            repository.getAllUniversitiesFlow()
                .catch { e ->
                    _error.value = e.message
                    _isLoading.value = false
                }
                .collect { universities ->
                    _universities.value = universities
                    if (_isLoading.value) {
                        _isLoading.value = false
                        // Після першого завантаження з БД, оновлюємо з мережі
                        refreshFromNetwork()
                    }
                }
        }
    }
    
    private fun refreshFromNetwork() {
        viewModelScope.launch {
            try {
                repository.refreshUniversities()
            } catch (e: Exception) {
                // Помилка мережі не критична, дані вже є в БД
                if (_universities.value.isEmpty()) {
                    _error.value = e.message ?: "Помилка завантаження даних"
                }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                repository.refreshUniversities()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    companion object {
        fun provideFactory(repository: UniversityRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return UniversitiesViewModel(repository) as T
                }
            }
        }
    }
}

