package com.example.cinescopesearcher.data.mapper

import com.example.cinescopesearcher.data.local.entities.MovieEntity
import com.example.cinescopesearcher.data.remote.dto.MovieDto
import com.example.cinescopesearcher.domain.model.Movie

// 1. Rede (MovieDto) -> Banco de Dados (MovieEntity)
fun MovieDto.toEntity(): MovieEntity {
    return MovieEntity(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        isFavorite = false // Por padrão entra como não favorito ao vir da API
    )
}

// 2. Banco de Dados (MovieEntity) -> Domínio (Movie)
fun MovieEntity.toDomain(): Movie
{
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }.orEmpty(),
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w780$it" }.orEmpty(),
        voteAverage = voteAverage,
        isFavorite = isFavorite
    )
}