package com.example.cinescopesearcher.data.repository

import com.example.cinescopesearcher.data.mapper.toDomain
import com.example.cinescopesearcher.data.mapper.toEntity
import com.example.cinescopesearcher.data.local.MovieDao
import com.example.cinescopesearcher.data.local.entities.MovieEntity
import com.example.cinescopesearcher.data.remote.TmdbApiService
import com.example.cinescopesearcher.domain.model.Movie
import com.example.cinescopesearcher.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class MovieRepositoryImpl(
    private val apiService: TmdbApiService, // Cliente Retrofit
    private val movieDao: MovieDao           // Acesso ao banco Room
    ):MovieRepository{

    override fun getPopularMovies(): Flow<List<Movie>> {
        // 1. O Room é a fonte única de verdade: expõe um Flow reativo
        // Convertemos as entidades do banco (MovieEntity) para o modelo puro (Movie)
        return movieDao.getPopularMovies().map { entities:List<MovieEntity> ->
            entities.map { entity -> entity.toDomain() }

            }
    }

    /**
     * Função para atualizar os dados locais a partir da rede (ex: disparada via Pull-to-Refresh)
     */

    suspend fun refreshPopularMovies(){
        try
        {
            // 2. Busca os dados atualizados na API (Retrofit)
            val response = apiService.getPopularMovies()

            // 3. Converte os modelos da API (MovieResponse) para Entidades de Banco (MovieEntity)
            val movieEntities = response.results.map { dto -> dto.toEntity() }

            // 4. Salva/Atualiza os dados no banco de dados local (Room)
            // O Room notifica automaticamente o Flow emitido em getPopularMovies()!
            movieDao.insertAll(movieEntities)
        }catch (e: Exception)
        {
            // Trata erros de rede sem derrubar o app
            e.printStackTrace()
        }
    }
    }