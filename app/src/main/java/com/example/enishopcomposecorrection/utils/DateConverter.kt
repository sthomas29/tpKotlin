package com.example.enishopcompose.utils

import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//Création d'une classe outil por gérer la conversion de date
// object == Raccourci pour le pattern singleton
object DateConverter {

    // Utilisation de la classe SimpleDateFormat()
    //val formatter = SimpleDateFormat("dd/MM/yyyy")

    // Utilisation de la classe DateFormat, plus sécure et prend en charge la Locale du poste
    // pour un affichageplus dynamique.
    val formatter = DateFormat.getDateInstance(DateFormat.SHORT, Locale.FRANCE)

    fun convertDateToSimpleString(date: Date): String {
        return formatter.format(date)
    }
}