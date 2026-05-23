package com.example.lab15.models;

public class Apprenti {
    private int idUnique;
    private String nomFamille;
    private String prenomUsuel;

    public Apprenti(String nomFamille, String prenomUsuel) {
        this.nomFamille = nomFamille;
        this.prenomUsuel = prenomUsuel;
    }

    public Apprenti() { }

    public int getIdUnique() {
        return idUnique;
    }

    public void setIdUnique(int idUnique) {
        this.idUnique = idUnique;
    }

    public String getNomFamille() {
        return nomFamille;
    }

    public void setNomFamille(String nomFamille) {
        this.nomFamille = nomFamille;
    }

    public String getPrenomUsuel() {
        return prenomUsuel;
    }

    public void setPrenomUsuel(String prenomUsuel) {
        this.prenomUsuel = prenomUsuel;
    }
}
