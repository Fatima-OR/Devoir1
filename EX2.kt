package TP13

//figure 8
open class Vehicule(val immatriculation: String, val marque: String, val modele: String, var kilometrage: Int, var disponible: Boolean = true) {
    fun afficherDetails() {
        println("Immatriculation: $immatriculation, Marque: $marque, Modèle: $modele, Km: $kilometrage, Disponible: $disponible")
    }
}

class Voiture(immatriculation: String, marque: String, modele: String, kilometrage: Int, val nombrePortes: Int, val typeCarburant: String)
    : Vehicule(immatriculation, marque, modele, kilometrage) {
    override fun toString() = "Voiture $marque $modele ($nombrePortes portes, $typeCarburant)"
}

class Moto(immatriculation: String, marque: String, modele: String, kilometrage: Int, val cylindree: Int)
    : Vehicule(immatriculation, marque, modele, kilometrage) {
    override fun toString() = "Moto $marque $modele ($cylindree cc)"
}

//figure 9
class Conducteur(val nom: String, val prenom: String, val numeroPermis: String) {
    fun afficherDetails() {
        println("Conducteur: $nom $prenom, Permis: $numeroPermis")
    }
}

//figure 10

class Reservation(val vehicule: Vehicule, val conducteur: Conducteur, val dateDebut: String, val dateFin: String,
                  val kilometrageDebut: Int, var kilometrageFin: Int? = null) {
    fun cloturerReservation(kilometrageRetour: Int) {
        kilometrageFin = kilometrageRetour
        vehicule.kilometrage = kilometrageRetour
        vehicule.disponible = true
    }

    fun afficherDetails() {
        println("Véhicule: ${vehicule.modele}, Conducteur: ${conducteur.nom}, Début: $dateDebut, " +
                "Fin: $dateFin, KmDébut: $kilometrageDebut, KmFin: $kilometrageFin")
    }
}
//figure 11

class VehiculeIndisponibleException(message: String) : Exception(message)
class VehiculeNonTrouveException(message: String) : Exception(message)


//figure 12

class ParcAutomobile {
    val vehicules = mutableListOf<Vehicule>()
    val reservations = mutableListOf<Reservation>()

    fun afficherReservations() {
        println("===== Réservations en cours =====")
        reservations.forEach { it.afficherDetails() }
    }
}

//figure 13
fun main() {
    val parc = ParcAutomobile()
    val voiture1 = Voiture("AB123CD", "Toyota", "Corolla", 50000, 4, "Essence")
    val moto1 = Moto("XY789ZT", "Yamaha", "R1", 20000, 1000)

    val conducteur1 = Conducteur("Karim", "Ali", "PERMIS123")

    parc.vehicules.add(voiture1)
    parc.vehicules.add(moto1)

    val reservation = Reservation(voiture1, conducteur1, "02-10-2025", "05-10-2025", 50000)
    parc.reservations.add(reservation)

    parc.afficherReservations()

    reservation.cloturerReservation(50200)
    voiture1.afficherDetails()
}
