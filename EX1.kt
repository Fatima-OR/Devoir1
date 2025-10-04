package TP13


//figure 1
class Livre(val titre: String, val auteur: String, val isbn: String, var nombreExemplaires: Int) {
    fun afficherDetails() {
        println("Titre: $titre, Auteur: $auteur, ISBN: $isbn, Exemplaires: $nombreExemplaires")
    }

    fun disponiblePourEmprunt(): Boolean {
        return nombreExemplaires > 0
    }

    fun mettreAJourStock(nouveauStock: Int) {
        nombreExemplaires = nouveauStock
    }
}

//figure 2
class Utilisateur(val nom: String, val prenom: String, val email: String, val idUtilisateur: Int) {
    val emprunts = mutableListOf<Emprunt>()

    fun emprunterLivre(livre: Livre, dateEmprunt: String) {
        if (livre.disponiblePourEmprunt()) {
            emprunts.add(Emprunt(this, livre, dateEmprunt, null))
            livre.mettreAJourStock(livre.nombreExemplaires - 1)
        } else {
            println("Le livre ${livre.titre} n’est pas disponible.")
        }
    }

    fun afficherEmprunts() {
        emprunts.forEach { it.afficherDetails() }
    }
}

//figure 3
class Bibliotheque {
    val utilisateurs = mutableListOf<Utilisateur>()
    val livres = mutableListOf<Livre>()

    fun ajouterUtilisateur(utilisateur: Utilisateur) {
        utilisateurs.add(utilisateur)
    }

    fun ajouterLivre(livre: Livre) {
        livres.add(livre)
    }

    fun afficherTousLesLivres() {
        livres.forEach { it.afficherDetails() }
    }

    fun rechercherLivreParTitre(titre: String): Livre? {
        return livres.find { it.titre == titre }
    }
}

//figure 4 + figure 6

class Emprunt(val utilisateur: Utilisateur, val livre: Livre, val dateEmprunt: String, var dateRetour: String?) {
    fun afficherDetails() {
        println("Livre: ${livre.titre}, Utilisateur: ${utilisateur.nom}, Emprunté le: $dateEmprunt, Retour: $dateRetour")
    }

    fun retournerLivre(dateRetourEffectif: String) {
        dateRetour = dateRetourEffectif
        livre.mettreAJourStock(livre.nombreExemplaires + 1)
    }
}

//figure 5
fun afficherInfosBibliotheque(biblio: Bibliotheque) {
    println("===== Livres dans la bibliothèque =====")
    biblio.afficherTousLesLivres()

    println("\n===== Utilisateurs et leurs emprunts =====")
    biblio.utilisateurs.forEach { utilisateur ->
        println("${utilisateur.nom} ${utilisateur.prenom}:")
        utilisateur.afficherEmprunts()
    }
}

//figure 7
fun main() {
    val biblio = Bibliotheque()
    val livre1 = Livre("Kotlin Avancé", "Martin", "12345", 3)
    val livre2 = Livre("POO en Kotlin", "Dupont", "67890", 2)
    val user1 = Utilisateur("Ali", "Ahmed", "ali@gmail.com", 1)
    biblio.ajouterLivre(livre1)
    biblio.ajouterLivre(livre2)
    biblio.ajouterUtilisateur(user1)
    user1.emprunterLivre(livre1, "01-10-2025")
    afficherInfosBibliotheque(biblio)
    user1.emprunts[0].retournerLivre("05-10-2025")
    afficherInfosBibliotheque(biblio)
}
