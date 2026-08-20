package com.example.cinescopesearcher.presentation.home

import com.example.cinescopesearcher.domain.model.Movie // Modelo de Domínio puro!

sealed interface HomeUiState
{
    object Loading : HomeUiState
    data class Success(val popularMovies: List<Movie>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}