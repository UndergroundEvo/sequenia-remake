package com.undergroundevo.feature.movie_detail.impl.presentation.viewmodel

import com.undergroundevo.core.domain.models.Film

/**
 * Класс, представляющий состояние UI экрана с детальной информацией о фильме.
 */
data class FilmDetailUiState(
    val film: Film? = null
)
