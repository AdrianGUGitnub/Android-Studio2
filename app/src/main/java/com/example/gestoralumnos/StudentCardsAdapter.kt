package com.example.gestoralumnos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestoralumnos.databinding.ItemStudentCardBinding
import com.example.login.Student

class StudentCardsAdapter(private val list: List<Student>) :
    RecyclerView.Adapter<StudentCardsAdapter.CardViewHolder>() {

    class CardViewHolder(val b: ItemStudentCardBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val b = ItemStudentCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(b)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val s = list[position]
        with(holder.b) {
            textViewName.text = "${s.name} ${s.surname}"
            textViewEmail.text = s.email
            textViewCenter.text = s.center
            textViewCity.text = s.city
            textViewTutorName.text = "Tutor: ${s.tutor.name} ${s.tutor.surname}"
            textViewTutorEmail.text = s.tutor.email
            imageViewStudentProfile.setImageResource(s.profilepic)
        }
    }

    override fun getItemCount() = list.size
}
