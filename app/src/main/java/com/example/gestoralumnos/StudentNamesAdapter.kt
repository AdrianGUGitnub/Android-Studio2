package com.example.gestoralumnos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.gestoralumnos.databinding.ItemStudentNameBinding
import com.example.login.Student

class StudentNamesAdapter(
    private val list: List<Student>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<StudentNamesAdapter.NameViewHolder>() {

    private var selectedPosition = 0

    fun updateSelection(newPosition: Int) {
        val oldPosition = selectedPosition
        selectedPosition = newPosition
        notifyItemChanged(oldPosition)
        notifyItemChanged(selectedPosition)
    }
    class NameViewHolder(val binding: ItemStudentNameBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NameViewHolder {
        val binding = ItemStudentNameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NameViewHolder, position: Int) {
        val student = list[position]
        holder.binding.textViewStudentNameIndicator.text = student.name
        if (position == selectedPosition) {
            holder.binding.textViewStudentNameIndicator.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.cyran))
            holder.binding.viewSelectionIndicator.visibility = View.VISIBLE
        } else {
            holder.binding.textViewStudentNameIndicator.setTextColor(ContextCompat.getColor(holder.itemView.context, android.R.color.darker_gray))
            holder.binding.viewSelectionIndicator.visibility = View.INVISIBLE
        }
        holder.itemView.setOnClickListener { onItemClick(position) }
    }
    override fun getItemCount() = list.size
}
