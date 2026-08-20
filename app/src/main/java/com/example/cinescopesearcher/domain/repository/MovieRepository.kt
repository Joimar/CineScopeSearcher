package com.example.cinescopesearcher.domain.repository

import kotlinx.coroutines.flow.Flow
import com.example.cinescopesearcher.domain.model.Movie

interface MovieRepository
{
    // Retorna o fluxo reativo direto da Única Fonte de Verdade (SSOT)
    fun getPopularMovies(): Flow<List<Movie>>
}