package com.biblio;

import com.biblio.database.DatabaseManager;
import com.biblio.database.LivreDAO;
import com.biblio.models.Livre;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // 1. Initialisation
        DatabaseManager.initialiserBaseDeDonnees();

        // 2. Création d'un livre de test
        Livre monLivre = new Livre(0, "Le Petit Prince", "Saint-Exupéry", "123456", true);

        // 3. Sauvegarde dans la base de données
        LivreDAO livreDAO = new LivreDAO();
        livreDAO.ajouterLivre(monLivre);

        // 4. Vérification : Afficher tous les livres stockés
        List<Livre> liste = livreDAO.listerTousLesLivres();
        System.out.println("Nombre de livres en base : " + liste.size());
        for (Livre l : liste) {
            System.out.println("- " + l.getTitre() + " par " + l.getAuteur());
        }
    }
}