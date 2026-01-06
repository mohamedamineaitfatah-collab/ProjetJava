package com.biblio.models;

public class Adherent extends Utilisateur {
    // Un adhérent pourrait avoir un numéro de carte unique par exemple
    private String numCarte;

    public Adherent(int id, String nom, String email, String motDePasse, String numCarte) {
        super(id, nom, email, motDePasse);
        this.numCarte = numCarte;
    }

    public String getNumCarte() { return numCarte; }
}