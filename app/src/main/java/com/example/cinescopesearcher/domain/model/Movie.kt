package com.example.cinescopesearcher.domain.model

data class Movie(val id: Int,
                 val title: String,
                 val overview: String,
                 val posterUrl: String,
                 val backdropUrl: String,
                 val voteAverage: Double,
                 val isFavorite: Boolean = false)