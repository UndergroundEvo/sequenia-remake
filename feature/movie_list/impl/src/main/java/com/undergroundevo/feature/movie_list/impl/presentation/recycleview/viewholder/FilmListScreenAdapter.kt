package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.viewholder

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.undergroundevo.common.logger.LogHelper
import com.undergroundevo.feature.movie_list.api.ui.item.FilmItem
import com.undergroundevo.feature.movie_list.api.ui.item.FilmListRecycleViewItem
import com.undergroundevo.feature.movie_list.api.ui.item.GenreItem
import com.undergroundevo.feature.movie_list.api.ui.item.HeaderItem
import com.undergroundevo.feature.movie_list.api.ui.listener.FilmListListener
import com.undergroundevo.feature.movie_list.impl.databinding.ItemFilmBinding
import com.undergroundevo.feature.movie_list.impl.databinding.ItemGenreBinding
import com.undergroundevo.feature.movie_list.impl.databinding.ItemHeaderBinding
import com.undergroundevo.feature.movie_list.impl.presentation.recycleview.diffutil.FilmListDiffCallback


/**
 * Адаптер для отображения различных типов элементов на главном экране (заголовок, жанры, фильмы).
 *
 * Использует ListAdapter для эффективного обновления списка с помощью DiffUtil.
 *
 * @param listener Обработчик кликов по элементам списка.
 */
class FilmListScreenAdapter(
    private val listener: FilmListListener
) : ListAdapter<FilmListRecycleViewItem, RecyclerView.ViewHolder>(FilmListDiffCallback()) {

    companion object {
        const val TYPE_HEADER = 1
        const val TYPE_GENRES = 2
        const val TYPE_MOVIES = 3
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is HeaderItem -> TYPE_HEADER
            is GenreItem -> TYPE_GENRES
            is FilmItem -> TYPE_MOVIES
            else -> {
                LogHelper.e(
                    tag = "FilmListScreenAdapter",
                    message = "Неизвестный тип элемента на позиции: $position"
                )
                throw IllegalArgumentException("Неизвестный тип элемента на позиции: $position")
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_HEADER -> HeaderViewHolder(ItemHeaderBinding.inflate(inflater, parent, false))
            TYPE_GENRES -> GenresViewHolder(
                ItemGenreBinding.inflate(
                    inflater,
                    parent,
                    false
                )
            ).apply {
                itemView.setOnClickListener {
                    val position = bindingAdapterPosition
                    if (position != RecyclerView.NO_POSITION) {
                        (getItem(position) as? GenreItem)?.let { genreItem ->
                            listener.onGenreSelected(genreItem.genre)
                        }
                    }
                }
            }

            TYPE_MOVIES -> FilmViewHolder(ItemFilmBinding.inflate(inflater, parent, false)).apply {
                itemView.setOnClickListener {
                    val position = bindingAdapterPosition
                    if (position != RecyclerView.NO_POSITION) {
                        (getItem(position) as? FilmItem)?.let { filmItem ->
                            listener.onFilmClicked(filmItem.film)
                        }
                    }
                }
            }

            else -> {
                LogHelper.e(
                    tag = "FilmListScreenAdapter",
                    message = "Неизвестный viewType: $viewType"
                )
                throw IllegalArgumentException("Неизвестный viewType: $viewType")
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is HeaderItem -> (holder as HeaderViewHolder).bind(item.title)
            is GenreItem -> (holder as GenresViewHolder).bind(item.genre, item.selected)
            is FilmItem -> (holder as FilmViewHolder).bind(item.film)
            else -> {
                LogHelper.e(
                    tag = "FilmListScreenAdapter",
                    message = "Неизвестный тип элемента: $item"
                )
                throw IllegalArgumentException("Неизвестный тип элемента: $item")
            }
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        if (holder is FilmViewHolder) {
            holder.binding.filmCardPoster.layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT
            holder.clear()
        }
    }
}