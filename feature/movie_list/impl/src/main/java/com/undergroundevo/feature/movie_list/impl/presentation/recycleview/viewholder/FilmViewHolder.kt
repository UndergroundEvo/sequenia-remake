package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.viewholder

import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil3.dispose
import coil3.load
import coil3.request.CachePolicy
import coil3.request.crossfade
import coil3.request.placeholder
import coil3.size.Scale
import com.undergroundevo.common.logger.LogHelper
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.feature.movie_list.impl.databinding.ItemFilmBinding

/**
 * ViewHolder для отображения отдельного элемента фильма в [RecyclerView].
 *
 * Этот класс отвечает за привязку данных фильма к элементам UI. Он использует
 * библиотеку Coil для асинхронной загрузки изображений и предоставляет
 * эффекты "шиммера" для улучшения пользовательского опыта во время загрузки.
 *
 * @property binding Объект привязки [ItemFilmBinding], предоставляющий доступ
 * к представлениям элемента списка.
 */
class FilmViewHolder(
    val binding: ItemFilmBinding
) : RecyclerView.ViewHolder(binding.root) {

    /**
     * Очищает состояние ViewHolder, подготавливая его к повторному использованию.
     *
     * Сбрасывает изображение, останавливает эффекты "шиммера" и устанавливает
     * размеры контейнера изображения в 0. Это необходимо для предотвращения
     * мерцания и некорректного отображения старых данных.
     */
    fun clear() {
        binding.filmPoster.dispose()
        binding.filmPoster.setImageResource(com.undergroundevo.core.ui.R.drawable.film_placeholder)
        binding.shimmerImage.hideShimmer()
        binding.shimmerName.hideShimmer()
        binding.filmCardPoster.layoutParams.height = 0
        binding.filmCardPoster.layoutParams.width = 0
    }
    /**
     * Привязывает данные фильма к представлениям ViewHolder.
     *
     * @param film Объект [Film], данные которого будут привязаны к представлению.
     */
    fun bind(film: Film) {
        clear()
        binding.filmCardPoster.layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT
        binding.shimmerName.startShimmer()
        binding.filmName.text = film.localizedName

        if (film.imageUrl.isEmpty() or film.imageUrl.isBlank()) {
            LogHelper.d(
                tag = "FilmViewHolder",
                message = "Coli ❌ not started, image is Null/Blank/Empty ${film.localizedName} ${film.imageUrl}"
            )
            binding.filmPoster.setImageResource(com.undergroundevo.core.ui.R.drawable.film_placeholder)
            binding.shimmerImage.hideShimmer()
        } else
            binding.filmPoster.load(film.imageUrl) {
                placeholder(com.undergroundevo.core.ui.R.drawable.film_placeholder)
                crossfade(true)
                scale(Scale.FILL)
                memoryCachePolicy(CachePolicy.ENABLED)
                diskCachePolicy(CachePolicy.ENABLED)
                listener(
                    onStart = {
                        LogHelper.d(
                            tag = "FilmViewHolder",
                            message = "Coli 🟡 started ${film.localizedName} ${film.imageUrl}"
                        )
                        binding.shimmerImage.startShimmer()
                    },
                    onSuccess = { _, _ ->
                        LogHelper.d(
                            tag = "FilmViewHolder",
                            message = "Coli 🟢 success ${film.localizedName}  ${film.imageUrl}"
                        )
                        binding.shimmerImage.hideShimmer()
                        binding.filmPoster.visibility = View.VISIBLE
                    },
                    onError = { _, err ->
                        LogHelper.e(
                            tag = "FilmViewHolder",
                            message = "Coli 🔴 error ${film.localizedName}  ${film.imageUrl} err = $err"
                        )
                        binding.filmPoster.setImageResource(com.undergroundevo.core.ui.R.drawable.film_placeholder)
                        binding.shimmerImage.hideShimmer()
                        binding.filmPoster.visibility = View.VISIBLE
                    },
                    onCancel = {
                        binding.filmPoster.setImageResource(com.undergroundevo.core.ui.R.drawable.film_placeholder)
                    }
                )
            }
    }
}