package com.example.cinescopesearcher.domain.usecases

import com.example.cinescopesearcher.domain.model.Movie
import com.example.cinescopesearcher.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow

class GetPopularMoviesUseCase(private val repository: MovieRepository)
{
    /**
     * O operador invoke permite executar a classe diretamente.
     * Exemplo de uso: getPopularMoviesUseCase()
     */

    operator fun invoke(): Flow<List<Movie>>
    {
        // Aqui posso adicionar validações ou regras de negócio do domínio antes de retornar do repositório
        return repository.getPopularMovies()
    }
}