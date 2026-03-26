package com.example.gestoralumnos

import java.io.Serializable

data class Tutor(
    val name: String,
    val surname: String,
    val email: String
): Serializable {
    override fun toString(): String = "$name, $surname, $email"
}
object TutorRepository {
    private val tutors = listOf(

        Tutor("Javier","RODRIGUEZ","joao@alten.es"),
        Tutor("Francisco","AVILES","fran@alten.es")
    )
    fun getTutors(): List<Tutor> = tutors
}