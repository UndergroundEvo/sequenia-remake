package com.undergroundevo.source.network.api.models

import kotlinx.serialization.Serializable

/**
 * Data class отображающий ответ JSON ответ от API
 *
 * @property films Список фильмов, в виде FilmDto
 * @see [FilmDto] Отдельная информация об одном фильме
 */
@Serializable
data class FilmsResponseDto(
    val films: List<FilmDto>
)