package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.diffutil

import androidx.recyclerview.widget.DiffUtil
import com.undergroundevo.feature.movie_list.api.ui.item.FilmListRecycleViewItem
/**
 * Реализация [DiffUtil.ItemCallback] для сравнения элементов в списке [FilmListRecycleViewItem].
 */
class FilmListDiffCallback : DiffUtil.ItemCallback<FilmListRecycleViewItem>() {
    /**
     * Проверяет, являются ли два элемента одинаковыми.
     */
    override fun areItemsTheSame(oldItem: FilmListRecycleViewItem, newItem: FilmListRecycleViewItem): Boolean {
        return oldItem.itemId == newItem.itemId
    }

    /**
     * Проверяет, одинаково ли содержимое двух элементов.
     */
    override fun areContentsTheSame(oldItem: FilmListRecycleViewItem, newItem: FilmListRecycleViewItem): Boolean {
        return oldItem == newItem
    }
}