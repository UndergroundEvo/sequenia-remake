package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.decoration

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.undergroundevo.feature.movie_list.impl.presentation.recycleview.viewholder.FilmListScreenAdapter

/**
 * Декоратор для элементов RecyclerView, который применяет разные отступы
 * в зависимости от типа элемента и его позиции.
 *
 * Подходит для использования с адаптерами, имеющими несколько типов ViewHolders,
 * например, для отображения фильмов и заголовков.
 *
 * @param itemSpacing Пространство между элементами в сетке.
 * @param headerSpacing Пространство над заголовками.
 * @param edgePadding Отступы по краям для элементов, находящихся по бокам сетки.
 */
class FilmListItemDecoration(
    private val itemSpacing: Int,
    private val headerSpacing: Int,
    private val edgePadding: Int,
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val position = parent.getChildAdapterPosition(view)
        if (position == RecyclerView.NO_POSITION) {
            outRect.set(0, 0, 0, 0)
            return
        }

        val adapter = parent.adapter as? FilmListScreenAdapter ?: return
        val itemType = adapter.getItemViewType(position)

        when (itemType) {
            FilmListScreenAdapter.TYPE_MOVIES -> {
                val layoutManager = parent.layoutManager as? GridLayoutManager ?: return
                val spanCount = layoutManager.spanCount
                val column = layoutManager.spanSizeLookup.getSpanIndex(position, spanCount)

                outRect.top = itemSpacing
                outRect.bottom = itemSpacing

                outRect.left = if (column == 0) edgePadding else itemSpacing / 2
                outRect.right = if (column == 1) edgePadding else itemSpacing / 2
            }
            FilmListScreenAdapter.TYPE_HEADER -> {
                outRect.top = if (position == 0) headerSpacing else headerSpacing * 2
            }
            FilmListScreenAdapter.TYPE_GENRES -> {
                outRect.set(0, 0, 0, 0)
            }

            else -> outRect.set(0, 0, 0, 0)
        }
    }
}
