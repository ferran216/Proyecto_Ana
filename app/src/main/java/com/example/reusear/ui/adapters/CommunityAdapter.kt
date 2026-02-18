package com.example.reusear.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.reusear.data.models.CommunityItem
import com.example.reusear.data.models.ItemCondition
import com.example.reusear.databinding.ItemCommunityBinding

class CommunityAdapter(
    private val onItemClick: (CommunityItem) -> Unit
) : ListAdapter<CommunityItem, CommunityAdapter.CommunityViewHolder>(CommunityDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommunityViewHolder {
        val binding = ItemCommunityBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CommunityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CommunityViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CommunityViewHolder(
        private val binding: ItemCommunityBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CommunityItem) {
            binding.apply {
                itemTitle.text = item.title
                itemDescription.text = item.description
                itemCategory.text = item.category
                itemLocation.text = item.location
                itemCondition.text = when (item.condition) {
                    ItemCondition.NUEVO -> "Nuevo"
                    ItemCondition.COMO_NUEVO -> "Como nuevo"
                    ItemCondition.BUEN_ESTADO -> "Buen estado"
                    ItemCondition.USADO -> "Usado"
                    ItemCondition.NECESITA_REPARACION -> "Necesita reparación"
                }

                itemType.text = if (item.isOffered) "Ofrezco" else "Busco"
                itemType.setBackgroundColor(
                    if (item.isOffered)
                        android.graphics.Color.parseColor("#4CAF50")
                    else
                        android.graphics.Color.parseColor("#2196F3")
                )

                root.setOnClickListener { onItemClick(item) }
            }
        }
    }

    class CommunityDiffCallback : DiffUtil.ItemCallback<CommunityItem>() {
        override fun areItemsTheSame(oldItem: CommunityItem, newItem: CommunityItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CommunityItem, newItem: CommunityItem): Boolean {
            return oldItem == newItem
        }
    }
}

