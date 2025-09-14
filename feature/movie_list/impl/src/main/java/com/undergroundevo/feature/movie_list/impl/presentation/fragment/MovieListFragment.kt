package com.undergroundevo.feature.movie_list.impl.presentation.fragment

import android.os.Bundle
import android.os.VibrationEffect
import android.view.View
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.undergroundevo.common.vibration.VibrationHelper
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.navigation.AppNavigator
import com.undergroundevo.core.ui.fragment.FragmentEdgeToEdge
import com.undergroundevo.feature.movie_list.api.mapper.FilmListRecycleViewMapper
import com.undergroundevo.feature.movie_list.api.ui.listener.FilmListListener
import com.undergroundevo.feature.movie_list.impl.R
import com.undergroundevo.feature.movie_list.impl.databinding.FragmentFilmListBinding
import com.undergroundevo.feature.movie_list.impl.presentation.fragment.MovieListFragment.Companion.SPAN_COUNT
import com.undergroundevo.feature.movie_list.impl.presentation.recycleview.decoration.FilmListItemDecoration
import com.undergroundevo.feature.movie_list.impl.presentation.recycleview.mapper.FilmListRecycleViewMapperImpl
import com.undergroundevo.feature.movie_list.impl.presentation.recycleview.viewholder.FilmListScreenAdapter
import com.undergroundevo.feature.movie_list.impl.presentation.viewmodel.FilmListUiState
import com.undergroundevo.feature.movie_list.impl.presentation.viewmodel.FilmListViewmodel
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

/**
 * Фрагмент, предназначенный для отображения списка фильмов с возможностью фильтрации по жанрам.
 *
 * @property _binding Приватная переменная для хранения экземпляра [FragmentFilmListBinding].
 * @property binding Удобный геттер для доступа к экземпляру привязки, гарантирующий его не-null состояние.
 * @property viewModel Экземпляр [FilmListViewmodel], получаемый с помощью делегата `viewModel()`.
 * @property navigator Экземпляр [AppNavigator], внедряемый с помощью Koin, для обработки навигации.
 * @property mainAdapter Адаптер для [RecyclerView], используемый для отображения различных типов элементов списка.
 */
class MovieListFragment : FragmentEdgeToEdge(R.layout.fragment_film_list) {
    private var _binding: FragmentFilmListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: FilmListViewmodel by viewModel()
    private val navigator: AppNavigator by inject { parametersOf(requireActivity()) }
    private lateinit var vibrationHelper: VibrationHelper

    private lateinit var mainAdapter: FilmListScreenAdapter

    companion object {
        /**
         * Количество столбцов в [GridLayoutManager].
         */
        private const val SPAN_COUNT = 2
    }

    /**
     * Вызывается, на создании фрагмента
     *
     * настраивает [vibrationHelper].
     */

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vibrationHelper = VibrationHelper(requireContext())
    }
    /**
     * Вызывается, когда представление фрагмента создано.
     *
     * Инициализирует привязку к представлению, настраивает поддержку "edge-to-edge",
     * настраивает [RecyclerView] и начинает наблюдение за состоянием UI из ViewModel.
     *
     * @param view Корневое представление фрагмента.
     * @param savedInstanceState Сохраненное состояние фрагмента.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFilmListBinding.bind(view)

        setupEdgeToEdge(
            toolbar = binding.appToolbar,
            scrollableView = binding.filmListRecyclerView,
            statusBarBackground = binding.statusBarBackground
        )

        setupRecyclerView()
        observeUiState()

        binding.appToolbar.title = getString(R.string.film_header)
    }
    /**
     * Настраивает [RecyclerView] для отображения списка фильмов и жанров.
     *
     * Инициализирует [FilmListScreenAdapter], создает [GridLayoutManager] с [SPAN_COUNT] столбцами.
     * Определяет [GridLayoutManager.SpanSizeLookup] для правильного отображения элементов
     * разного типа (заголовки, жанры, фильмы) на всю ширину или в один столбец.
     * Также добавляет [FilmListItemDecoration] для управления отступами между элементами.
     */
    private fun setupRecyclerView() {
        mainAdapter = getFilmListScreenAdapter()
        val layoutManager = GridLayoutManager(requireContext(), SPAN_COUNT)

        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                if (mainAdapter.currentList.isEmpty()) return SPAN_COUNT
                return when (mainAdapter.getItemViewType(position)) {
                    FilmListScreenAdapter.TYPE_HEADER,
                    FilmListScreenAdapter.TYPE_GENRES -> SPAN_COUNT

                    FilmListScreenAdapter.TYPE_MOVIES -> 1
                    else -> throw IllegalArgumentException(
                        "Неверный viewType ${
                            mainAdapter.getItemViewType(
                                position
                            )
                        }"
                    )
                }
            }
        }

        binding.filmListRecyclerView.layoutManager = layoutManager
        binding.filmListRecyclerView.adapter = mainAdapter

        binding.filmListRecyclerView.addItemDecoration(
            FilmListItemDecoration(
                itemSpacing = resources.getDimensionPixelSize(R.dimen.grid_spacing),
                edgePadding = resources.getDimensionPixelSize(R.dimen.edge_grid_spacing),
                headerSpacing = resources.getDimensionPixelSize(R.dimen.header_spacing),
            )
        )
    }
    /**
     * Наблюдает за состоянием UI, предоставляемым [FilmListViewmodel].
     *
     * Запускает корутину в `viewLifecycleOwner.lifecycleScope` и собирает состояние
     * из потока `viewModel.state` с помощью `repeatOnLifecycle`. В зависимости от
     * состояния ([FilmListUiState.Loading], [FilmListUiState.Success],
     * [FilmListUiState.Error]) обновляет видимость элементов UI (ProgressBar,
     * RecyclerView) и отображает данные или сообщение об ошибке.
     */
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when (state) {
                        FilmListUiState.Loading -> {
                            binding.listProgressBar.visibility = View.VISIBLE
                            binding.filmListRecyclerView.visibility = View.INVISIBLE
                        }

                        is FilmListUiState.Success -> {
                            val screenMapper = getFilmListRecycleViewMapper().map(
                                genresHeader = getString(R.string.genre_header),
                                genres = viewModel.getAllGenres(),
                                selectedGenre = state.selectedGenre,
                                filmHeader = getString(R.string.film_header),
                                films = state.films
                            )
                            binding.listProgressBar.visibility = View.GONE
                            binding.filmListRecyclerView.visibility = View.VISIBLE
                            mainAdapter.submitList(screenMapper)
                        }

                        is FilmListUiState.Error -> {
                            binding.listProgressBar.visibility = View.GONE
                            binding.filmListRecyclerView.visibility = View.INVISIBLE
                            getErrorSnackbar()
                        }
                    }
                }
            }
        }
    }
    /**
     * Создает и возвращает адаптер [FilmListRecycleViewMapper].
     *
     * @return Экземпляр [FilmListRecycleViewMapperImpl].
     */
    private fun getFilmListRecycleViewMapper(): FilmListRecycleViewMapper =
        FilmListRecycleViewMapperImpl()
    /**
     * Создает и возвращает адаптер [FilmListScreenAdapter] с обработчиками событий.
     *
     * Определяет логику навигации при нажатии на фильм и вызов метода ViewModel
     * при выборе жанра.
     *
     * @return Экземпляр [FilmListScreenAdapter].
     */
    private fun getFilmListScreenAdapter() = FilmListScreenAdapter(
        listener = object : FilmListListener {
            override fun onFilmClicked(film: Film) {
                // Запускаем вибрацию в CoroutineScope, так как vibrateHaptic — suspend-функция
                lifecycleScope.launch {
                    // Вызываем haptic-эффект "лёгкий клик"
                    vibrationHelper.vibrateHaptic(VibrationEffect.EFFECT_CLICK)
                }
                navigator.navigateToFilmDetail(film)
            }

            override fun onGenreSelected(genre: String) {
                lifecycleScope.launch {
                    // Вызываем haptic-эффект "тяжёлый клик", чтобы выделить действие
                    vibrationHelper.vibrateHaptic(VibrationEffect.EFFECT_HEAVY_CLICK)
                }
                viewModel.onGenreSelected(genre)
            }
        }
    )
    /**
     * Отображает Snackbar с сообщением об ошибке сети и кнопкой для повторной загрузки.
     *
     * При нажатии на кнопку "Повторить" вызывается метод `viewModel.loadData()` для перезагрузки данных.
     */
    private fun getErrorSnackbar() {
        val snackbar = Snackbar.make(
            binding.root,
            ContextCompat.getString(requireContext(), R.string.snackbar_error_network_message),
            Snackbar.LENGTH_INDEFINITE
        )

        val snackbarView = snackbar.view

        val params = snackbarView.layoutParams as CoordinatorLayout.LayoutParams
        params.bottomMargin = 120
        snackbarView.layoutParams = params

        snackbar.apply {
            setActionTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    com.undergroundevo.core.ui.R.color.secondary_app_color
                )
            )
        }
            .setAction(
                ContextCompat.getString(requireContext(), R.string.snackbar_error_button_text)
            ) {
                viewModel.loadData()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}