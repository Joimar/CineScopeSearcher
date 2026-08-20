package com.example.cinescopesearcher.data.repository

import com.example.cinescopesearcher.domain.model.Movie
import com.example.cinescopesearcher.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow


class MovieRepositoryImpl:MovieRepository{

    override fun getPopularMovies(): Flow<List<Movie>> {
        TODO("Not yet implemented")
    }
}