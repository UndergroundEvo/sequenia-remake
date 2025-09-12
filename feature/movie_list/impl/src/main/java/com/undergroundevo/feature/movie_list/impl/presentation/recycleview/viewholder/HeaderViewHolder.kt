package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.viewholder

import androidx.recyclerview.widget.RecyclerView
import com.undergroundevo.feature.movie_list.impl.databinding.ItemHeaderBinding

/**
 * ViewHolder для отображения заголовка в [RecyclerView].
 *
 * @property binding Объект привязки [ItemHeaderBinding], который предоставляет
 * доступ к представлению заголовка.
 */
class HeaderViewHolder(private val binding: ItemHeaderBinding) :
    RecyclerView.ViewHolder(binding.root) {
    /**
     * Привязывает заголовок к представлению ViewHolder.
     *
     * @param title Строка, которая будет установлена в качестве заголовка.
     */
    fun bind(title: String) {
        binding.headerTitle.text = title
    }
}