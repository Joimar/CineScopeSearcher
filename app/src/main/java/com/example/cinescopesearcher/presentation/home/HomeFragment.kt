package com.example.cinescopesearcher.presentation.home


import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cinescopesearcher.R
import com.example.cinescopesearcher.data.local.MovieDatabase
import com.example.cinescopesearcher.data.remote.RetrofitClient
import com.example.cinescopesearcher.data.remote.TmdbApiService
import com.example.cinescopesearcher.data.repository.MovieRepositoryImpl
import com.example.cinescopesearcher.databinding.FragmentHomeBinding
import com.example.cinescopesearcher.domain.repository.MovieRepository
import com.example.cinescopesearcher.domain.usecases.GetPopularMoviesUseCase
import com.example.cinescopesearcher.presentation.home.adapter.MovieAdapter
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : androidx.fragment.app.Fragment() {
    // TODO: Rename and change types of parameters
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private var param1: String? = null
    private var param2: String? = null
    // Inicialização do ViewModel via ViewModelProvider.Factory manual
    private val viewModel: HomeViewModel by viewModels{
        object : ViewModelProvider.Factory
        {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T
            {
                // 1. Instância do Banco Local (Room)
                val database = MovieDatabase.getInstance(requireContext())
                val movieDao = database.movieDao()

                // 2. Instância do Serviço de Rede (Retrofit)
                val apiService = RetrofitClient.apiService

                // 3. Instância da Camada de Dados (Repository)
                val repository = MovieRepositoryImpl(apiService, movieDao)

                // 4. Instância da Camada de Domínio (UseCase)
                val getPopularMoviesUseCase = GetPopularMoviesUseCase(repository)
                Log.d("ViewModel", "Funcionou")
                // 5. Retorna o ViewModel pronto
                return HomeViewModel(getPopularMoviesUseCase) as T
            }
        }
    }

    // Instância do Adapter
    private val popularMoviesAdapter by lazy{
        MovieAdapter{movie ->
            // Ação ao clicar no filme (Ex: abrir tela de detalhes)
            Toast.makeText(requireContext(), "Clicou em: ${movie.title}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)
        // Criar as dependências manualmente

       observeUiState()
    }

    private fun observeUiState()
    {
        // Coleta o StateFlow respeitando o ciclo de vida do Fragment
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    renderUiState(state)
                }
            }
        }
    }

    private fun setupRecyclerView()
    {
        // Configura a lista em formato horizontal ou de grade

       
    }

    private fun renderUiState(state: HomeUiState)
    {
        when(state)
        {
            is HomeUiState.Loading ->
                {
                    // Exibe indicador de carregamento, oculta o conteúdo
                    binding.progressBar.visibility = View.VISIBLE
                    //binding.homeContent.visibility = View.GONE
                    
                }
            is HomeUiState.Error ->
                {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                }
            is HomeUiState.Success ->
                {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(requireContext(), "Sucesso", Toast.LENGTH_LONG).show()

                    // Pega o primeiro filme retornado pela API/Room para testar no CardView

                    val firstMovie = state.popularMovies.firstOrNull()

                    firstMovie?.let { movie ->
                        binding.tvTestTitle.text = movie.title
                        binding.tvTestRating.text = "★ ${movie.voteAverage}"
                        movie.posterUrl
                    }
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Limpa a referência do Binding para evitar vazamentos de memória
        _binding = null
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment HomeFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HomeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}