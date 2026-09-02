package com.example.cinescopesearcher.domain.usecases

import com.example.cinescopesearcher.data.repository.MovieRepositoryImpl
import com.example.cinescopesearcher.domain.model.Movie
import com.example.cinescopesearcher.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow

class GetPopularMoviesUseCase(private val repository: MovieRepository)
{
    /**
     * O operador invoke permite executar a classe diretamente.
     * Exemplo de uso: getPopularMoviesUseCase()
     */

    suspend operator fun invoke(): Flow<List<Movie>>
    {
        // Se a instância for a implementação concreta, ela dispara o refresh da API
        (repository as? MovieRepositoryImpl)?.refreshPopularMovies()

        // Aqui posso adicionar validações ou regras de negócio do domínio antes de retornar do repositório
        return repository.getPopularMovies()
    }
}