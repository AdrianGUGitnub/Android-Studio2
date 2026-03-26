package com.example.login

import com.example.gestoralumnos.R
import com.example.gestoralumnos.Tutor
import com.example.gestoralumnos.TutorRepository
import java.io.Serializable

data class Student (
    val name: String,
    val surname: String,
    val email: String,
    val center: String,
    val city: String,
    val profilepic: Int,
    val tutor: Tutor
) : Serializable {
    override fun toString(): String = "$name,$email,$center,$city"
}

object UserRepository {
    private val students = listOf(
        Student("Alejandro","GADEA","Alejandro@alten.es", "Madrid", "Madrid", R.drawable.user, TutorRepository.getTutors()[0]),
        Student("Sergio","ALVAREZ","Sergio@alten.es", "Madrid", "Madrid", R.drawable.user, TutorRepository.getTutors()[0]),
        Student("Gabriel","SANCHEZ","Gabriel@alten.es", "Málaga", "Andalucía", R.drawable.user, TutorRepository.getTutors()[1]),
        Student("Ricardo","VILLALBA","Ricardo@alten.es", "Málaga", "Andalucía", R.drawable.user, TutorRepository.getTutors()[1])
    )
    fun getStudents(): List<Student> = students

}