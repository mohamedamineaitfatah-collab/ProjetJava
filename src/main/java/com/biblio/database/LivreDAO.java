package com.biblio.database;

import com.biblio.models.Livre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDAO {

    // Méthode pour AJOUTER un livre dans la base
    public void ajouterLivre(Livre livre) {
        String sql = "INSERT INTO livres(titre, auteur, isbn, disponible) VALUES(?,?,?,?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, livre.getTitre());
            pstmt.setString(2, livre.getAuteur());
            pstmt.setString(3, livre.getIsbn());
            pstmt.setBoolean(4, livre.isDisponible());

            pstmt.executeUpdate();
            System.out.println("Livre ajouté en base : " + livre.getTitre());

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout du livre : " + e.getMessage());
        }
    }

    // Méthode pour RÉCUPÉRER tous les livres de la base
    public List<Livre> listerTousLesLivres() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Livre livre = new Livre(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getString("isbn"),
                        rs.getBoolean("disponible")
                );
                livres.add(livre);
            }
        } catch (SQLException e) {
            System.out.println("Erreur de lecture : " + e.getMessage());
        }
        return livres;
    }
}