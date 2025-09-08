package com.undergroundevo.source.network.api.models

import com.undergroundevo.core.domain.models.Film
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Data class содержащий информацию об одном фильме,
 * используется только в data слое :source:* модуля
 *
 * @param id Индификатор фильма в ответе с API (по умолчанию 0L).
 * @param localizedName Название фильма на русском (по умолчанию строка заглушка).
 * @param name Оригинальное название фильма (по умолчанию строка заглушка).
 * @param year Год выпуска фильма (по умолчанию 0).
 * @param rating Рейтинг фильма на Кинопоиск (по умолчанию 0.0).
 * @param imageUrl URL на обложку фильма (по умолчанию строка заглушка).
 * @param description Описание фильма с Кинопоиска (по умолчанию строка заглушка).
 * @param genres Список жанров указанных у фильма (по умолчанию пустой список типа String).
 */
@Serializable
data class FilmDto(
    val id: Long = 0L,
    @SerialName("localized_name") val localizedName: String = "",
    val name: String = "",
    val year: Int,
    val rating: Double = 0.0,
    @SerialName("image_url") val imageUrl: String = "",
    val description: String = "",
    val genres: List<String> = emptyList(),
) {
    /**
     * Метод для конвертации в Domain модель
     * @return Film - data class уровня Domain.
     */
    fun toDomain() = Film(
        id = id,
        localizedName = localizedName,
        name = name,
        year = year,
        rating = rating,
        imageUrl = imageUrl,
        description = description,
        genres = genres
    )
}
