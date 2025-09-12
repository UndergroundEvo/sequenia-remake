package com.undergroundevo.feature.movie_list.impl.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.undergroundevo.common.logger.LogHelper
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.feature.movie_list.api.usecase.GetListFilmsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

/**
 * ViewModel для управления состоянием экрана со списком фильмов.
 *
 * Использует [getListFilmsUseCase] для получения данных и управляет состоянием UI
 * с помощью [StateFlow]. Предоставляет методы для загрузки фильмов, фильтрации
 * по жанрам и получения списка всех доступных жанров.
 *
 * @property getListFilmsUseCase Use Case для получения списка фильмов.
 */
class FilmListViewmodel(
    private val getListFilmsUseCase: GetListFilmsUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<FilmListUiState>(FilmListUiState.Loading)
    val state: StateFlow<FilmListUiState> = _state
    /**
     * Локальное хранилище для всех загруженных фильмов.
     */
    private var allFilms: List<Film> = emptyList()

    init {
        loadData()
    }

    /**
     * Запускает асинхронную загрузку списка фильмов.
     *
     * Устанавливает состояние UI в [FilmListUiState.Loading], затем пытается
     * получить данные через [getListFilmsUseCase]. В случае успеха обновляет
     * состояние на [FilmListUiState.Success]. В случае ошибки (например,
     * сетевой) обновляет состояние на [FilmListUiState.Error].
     */
    fun loadData() {
        viewModelScope.launch {
            _state.value = FilmListUiState.Loading
            try {
                val films = getListFilmsUseCase.getListFilms().sortedBy { it.localizedName }
                if (films.isEmpty()) {
                    _state.value = FilmListUiState.Error("Список фильмов пуст")
                    return@launch
                }
                allFilms = films
                _state.update {
                    FilmListUiState.Success(
                        films = allFilms
                    )
                }

            } catch (e: IOException) {
                LogHelper.e(
                    tag = "FilmListViewmodel",
                    message = "Ошибка подключения к сети",
                    throwable = e
                )
                _state.value = FilmListUiState.Error("Ошибка подключения к сети")
            }
        }
    }
    /**
     * Обрабатывает выбор жанра пользователем.
     *
     * Если выбранный жанр совпадает с текущим, фильтрация отменяется. В противном
     * случае, список фильмов фильтруется по выбранному жанру.
     *
     * @param genre Выбранный жанр.
     */
    fun onGenreSelected(genre: String) {
        val currentState = _state.value

        if (currentState is FilmListUiState.Success) {
            val currentSelectedGenre = currentState.selectedGenre
            val newSelectedGenre = if (currentSelectedGenre == genre) null else genre

            _state.update {
                val newFilms = if (newSelectedGenre == null) {
                    allFilms
                } else {
                    allFilms.filter { film: Film ->
                        film.genres.any { genreFilter: String ->
                            genreFilter.equals(other = newSelectedGenre, ignoreCase = true)
                        }
                    }
                }
                FilmListUiState.Success(
                    films = newFilms,
                    selectedGenre = newSelectedGenre
                )
            }
        }
    }
    /**
     * Возвращает список всех уникальных жанров, отсортированных и с первой
     * заглавной буквой.
     *
     * @return Список строк, представляющих жанры.
     */
    fun getAllGenres(): List<String> =
        allFilms
            .flatMap { it.genres }
            .distinct()
            .map {
                it.replaceFirstChar {
                    it.uppercase()
                }
            }
            .sorted()
}