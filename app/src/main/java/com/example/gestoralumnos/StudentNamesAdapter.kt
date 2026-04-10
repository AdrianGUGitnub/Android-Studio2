package com.example.gestoralumnos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.gestoralumnos.databinding.ItemStudentNameBinding
import com.example.login.Student
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
class StudentNamesAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Student, StudentNamesAdapter.NameViewHolder>(StudentDiffCallback()) {
    private var selectedPosition = 0
    fun updateSelection(newPosition: Int) {
        val oldPosition = selectedPosition
        selectedPosition = newPosition
        notifyItemChanged(oldPosition)
        notifyItemChanged(selectedPosition)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NameViewHolder =
        NameViewHolder(ItemStudentNameBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    //Modificación de NameViewHolder para que actue de intermediario entre el adapter y el fragment
    class NameViewHolder(val binding: ItemStudentNameBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(student: Student, isSelected: Boolean, onItemClick: (Int) -> Unit, position: Int) {
            with(binding) {
                textViewStudentNameIndicator.text = student.name
                val context = itemView.context
                val colorRes = if (isSelected) R.color.cyran else android.R.color.darker_gray
                textViewStudentNameIndicator.setTextColor(ContextCompat.getColor(context, colorRes))
                viewSelectionIndicator.visibility = if (isSelected) View.VISIBLE else View.INVISIBLE
                root.setOnClickListener { onItemClick(position) }
            }
        }
    }

    override fun onBindViewHolder(holder: NameViewHolder, position: Int) {
        //Según he estado mirando, ahora getItem(position) es seguro porque ListAdapter gestiona la lista internamente
        holder.bind(
            student = getItem(position),
            isSelected = position == selectedPosition,
            onItemClick = onItemClick,
            position = position
        )
    }
    class StudentDiffCallback : DiffUtil.ItemCallback<Student>() {
        override fun areItemsTheSame(oldItem: Student, newItem: Student): Boolean {
            return oldItem.email == newItem.email
        }
        override fun areContentsTheSame(oldItem: Student, newItem: Student): Boolean {
            return oldItem == newItem
        }
    }
}
