package com.undergroundevo.core.domain.models

import kotlinx.serialization.Serializable

/**
 * Data class уровня domain, содержащий информацию об одном фильме,
 *
 * @param id Индификатор фильма.
 * @param localizedName Название фильма на русском.
 * @param name Оригинальное название фильма.
 * @param year Год выпуска фильма.
 * @param rating Рейтинг фильма на Кинопоиск.
 * @param imageUrl URL на обложку фильма.
 * @param description Описание фильма с Кинопоиска.
 * @param genres Список жанров указанных у фильма.
 */
@Serializable
data class Film(
    val id: Long,
    val localizedName: String,
    val name: String,
    val year: Int,
    val rating: Double,
    val imageUrl: String,
    val description: String,
    val genres: List<String>,
)