package com.charnonproject.readingapp.util

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Error(val error: Throwable) : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
}