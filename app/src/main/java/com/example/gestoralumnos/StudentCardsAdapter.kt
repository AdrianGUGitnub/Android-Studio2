package com.example.gestoralumnos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestoralumnos.databinding.ItemStudentCardBinding
import com.example.login.Student
class StudentCardsAdapter(private val list: List<Student>) :
    RecyclerView.Adapter<StudentCardsAdapter.CardViewHolder>() {
    class CardViewHolder(val binding: ItemStudentCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        return CardViewHolder(ItemStudentCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val student = list[position]
        val context = holder.itemView.context
        val tutorLabel = context.getString(R.string.tutor)
        with(holder.binding) {
            textViewName.text = "${student.name} ${student.surname}"
            textViewEmail.text = student.email
            textViewCenter.text = student.center
            textViewCity.text = student.city
            textViewTutorName.text = "${tutorLabel} ${student.tutor.name} ${student.tutor.surname}"
            textViewTutorEmail.text = student.tutor.email
            imageViewStudentProfile.setImageResource(student.profilepic)
        }
    }
    override fun getItemCount() = list.size
}
