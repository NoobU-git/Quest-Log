package com.NoobUProject.questlog

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class QuestAdapter(
    private var questList: List<Quest>,
    private val onDeleteClick: (Quest) -> Unit
): RecyclerView.Adapter<QuestAdapter.QuestViewHolder>() {

    class QuestViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTile: TextView = itemView.findViewById(R.id.tvItemTitle)
        val tvDeadLine: TextView = itemView.findViewById(R.id.tvItemDeadline)
        val tvPriority: TextView = itemView.findViewById(R.id.tvItemPriority)
        val btnDelete: ImageView = itemView.findViewById(R.id.btnDelete)
    }

    override fun getItemCount(): Int = questList.size

    fun updateData(newList: List<Quest>) {
        questList = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_quest, parent, false)
        return QuestViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuestViewHolder, position: Int) {
        val quest = questList[position]
        holder.tvTile.text = quest.title
        holder.tvDeadLine.text = "Deadlline: ${quest.deadlineText}"

        when {
            quest.isImportant && quest.isUrgent -> {
                holder.tvPriority.text = "Kuadran 1: Penting & Mendesak (Do First)"
                holder.tvPriority.setTextColor(Color.RED)
            }
            quest.isImportant && !quest.isUrgent -> {
                holder.tvPriority.text = "Kuadran 2: Penting, Tidak Mendesak (Schedule)"
                holder.tvPriority.setTextColor(Color.parseColor("#FF9800"))
            }
            !quest.isImportant && quest.isUrgent -> {
                holder.tvPriority.text = "Kuadran 3: Tidak Penting, Mendesak (Delegate)"
                holder.tvPriority.setTextColor(Color.BLUE)
            }
            else -> {
                holder.tvPriority.text = "Kuadran 4: Tidak Penting, Tidak Mendesak (Eliminate)"
                holder.tvPriority.setTextColor(Color.GRAY)
            }
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(quest)
        }
    }
}