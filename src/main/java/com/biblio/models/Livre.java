package com.biblio.models;

public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private String isbn;
    private boolean disponible;

    // Constructeur : Pour créer un livre facilement
    public Livre(int id, String titre, String auteur, String isbn, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    // Getters : Pour récupérer les informations
    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }
    public boolean isDisponible() { return disponible; }

    // Setter : Pour changer la disponibilité (ex: lors d'un emprunt)
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Une méthode pratique pour afficher les infos du livre dans la console (pour tester)
    @Override
    public String toString() {
        return titre + " - " + auteur + " [" + (disponible ? "Disponible" : "Emprunté") + "]";
    }
}
