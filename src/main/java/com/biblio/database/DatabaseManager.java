package com.biblio.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    // Le nom du fichier qui sera créé à la racine de ton projet
    private static final String URL = "jdbc:sqlite:bibliotheque.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialiserBaseDeDonnees() {
        // Le "try-with-resources" ferme la connexion automatiquement à la fin
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {

            // 1. Création de la table Livres
            String sqlLivres = "CREATE TABLE IF NOT EXISTS livres (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "titre TEXT NOT NULL," +
                    "auteur TEXT," +
                    "isbn TEXT UNIQUE," +
                    "disponible BOOLEAN DEFAULT 1)";
            stmt.execute(sqlLivres);

            // 2. Création de la table Utilisateurs (pour Adhérents et Bibliothécaires)
            String sqlUsers = "CREATE TABLE IF NOT EXISTS utilisateurs (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nom TEXT NOT NULL," +
                    "email TEXT UNIQUE," +
                    "mot_de_passe TEXT," +
                    "role TEXT)"; // Ici role sera 'ADHERENT' ou 'BIBLIO'
            stmt.execute(sqlUsers);

            System.out.println("Base de données initialisée avec succès !");

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'initialisation : " + e.getMessage());
        }
    }
}