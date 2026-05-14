package com.gramayatri.app.ui.route

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gramayatri.app.databinding.ItemStopTimelineBinding

data class StopTimelineRow(
    val stopId: String,
    val stopName: String,
    val isCurrent: Boolean,
    val metaText: String,
    val isFirst: Boolean,
    val isLast: Boolean,
)

class StopsAdapter : ListAdapter<StopTimelineRow, StopsAdapter.VH>(Diff) {
    object Diff : DiffUtil.ItemCallback<StopTimelineRow>() {
        override fun areItemsTheSame(oldItem: StopTimelineRow, newItem: StopTimelineRow): Boolean =
            oldItem.stopId == newItem.stopId

        override fun areContentsTheSame(oldItem: StopTimelineRow, newItem: StopTimelineRow): Boolean =
            oldItem == newItem
    }

    inner class VH(private val binding: ItemStopTimelineBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: StopTimelineRow) {
            binding.stopName.text = item.stopName
            binding.stopMeta.text = item.metaText
            binding.lineTop.isVisible = !item.isFirst
            binding.lineBottom.isVisible = !item.isLast
            binding.dot.alpha = if (item.isCurrent) 1f else 0.45f
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemStopTimelineBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }
}

