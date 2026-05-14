package com.gramayatri.app.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gramayatri.app.databinding.ItemRouteCardBinding
import com.gramayatri.app.model.RouteSummary
import com.gramayatri.app.utils.TimeFormatters

class RoutesAdapter(
    private val onClick: (RouteSummary) -> Unit,
) : ListAdapter<RouteSummary, RoutesAdapter.VH>(Diff) {

    object Diff : DiffUtil.ItemCallback<RouteSummary>() {
        override fun areItemsTheSame(oldItem: RouteSummary, newItem: RouteSummary): Boolean =
            oldItem.routeId == newItem.routeId

        override fun areContentsTheSame(oldItem: RouteSummary, newItem: RouteSummary): Boolean =
            oldItem == newItem
    }

    inner class VH(private val binding: ItemRouteCardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RouteSummary) {
            binding.routeName.text = item.routeName
            binding.busStatus.text = item.busStatusText.ifBlank { "No live status yet" }
            val rel = if (item.lastPingAtMs > 0L) TimeFormatters.relativeTime(System.currentTimeMillis(), item.lastPingAtMs) else "never"
            binding.meta.text = "Last ping: $rel • ${item.villagesCount} villages"
            binding.etaStatus.text = item.etaStatusText.ifBlank { "ETA: waiting for pings" }

            binding.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemRouteCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }
}

