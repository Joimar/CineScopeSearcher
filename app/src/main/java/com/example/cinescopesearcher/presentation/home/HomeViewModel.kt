package com.example.cinescopesearcher.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.cinescopesearcher.data.repository.MovieRepositoryImpl
import com.example.cinescopesearcher.domain.repository.MovieRepository
import com.example.cinescopesearcher.domain.usecases.GetPopularMoviesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeViewModel(private val getPopularMoviesUseCase: GetPopularMoviesUseCase) : ViewModel()
{
    // Estado interno mutável
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)

    // Estado público imutável exposto para o HomeFragment observar
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init
    {
        fetchHomeData()
    }

    fun fetchHomeData()
    {
        viewModelScope.launch{
            _uiState.value = HomeUiState.Loading

            // Coleta os dados vindo do UseCase/Repository (SSOT)
            getPopularMoviesUseCase()
                .catch { exception ->
                    _uiState.value = HomeUiState.Error(
                        exception.localizedMessage ?: "Erro desconhecido ao carregar filmes"
                    )
                }
                .collect{ movies ->
                    _uiState.value = HomeUiState.Success(popularMovies = movies)

            }
        }
    }

    class ViewModelFactory(private val getPopularMoviesUseCase: GetPopularMoviesUseCase):ViewModelProvider.Factory
    {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            //return super.create(modelClass)
            if (modelClass.isAssignableFrom(HomeViewModel::class.java))
            {
                val repository: MovieRepository = MovieRepositoryImpl()

                val getPopularMoviesUseCase = GetPopularMoviesUseCase(repository)

                return modelClass.getConstructor(GetPopularMoviesUseCase::class.java).newInstance(getPopularMoviesUseCase)
            }
            throw IllegalArgumentException("Classe ViewModel desconhecida")
        }
    }
}

