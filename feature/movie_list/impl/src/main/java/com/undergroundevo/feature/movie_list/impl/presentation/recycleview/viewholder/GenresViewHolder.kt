package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.viewholder

import android.graphics.Color
import androidx.recyclerview.widget.RecyclerView
import com.undergroundevo.core.ui.R
import com.undergroundevo.feature.movie_list.impl.databinding.ItemGenreBinding

/**
 * ViewHolder для отображения отдельного элемента жанра в [RecyclerView].
 *
 * @property binding Объект привязки [ItemGenreBinding], который предоставляет
 * доступ к представлениям внутри элемента списка.
 */
class GenresViewHolder(
    private val binding: ItemGenreBinding,
) : RecyclerView.ViewHolder(binding.root) {

    /**
     * Привязывает данные жанра к представлению ViewHolder.
     *
     * @param title Заголовок жанра для отображения.
     * @param isSelected Флаг, указывающий, выбран ли данный жанр.
     */
    fun bind(title: String, isSelected: Boolean) {
        binding.genreTitle.text = title
        binding.root.setTextColor(binding.root.context.getColor(R.color.text_color))

        if (isSelected)
            binding.root.setBackgroundColor(binding.root.context.getColor(R.color.secondary_app_color))
        else
            binding.root.setBackgroundColor(Color.TRANSPARENT)

    }
}