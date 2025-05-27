package model;

import java.util.ArrayList;

public class Sportif {
    private String nom;
    private String sport;
    private int anneeNaissance;
    private String nationalite;
    private ArrayList<String> motsCles;
    private String imagePath;

    public Sportif(String nom, String sport, int anneeNaissance, String nationalite, String imagePath) {
        this.nom = nom;
        this.sport = sport;
        this.anneeNaissance = anneeNaissance;
        this.nationalite = nationalite;
        this.imagePath = imagePath;
        this.motsCles = new ArrayList<>();
    }


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public ArrayList<String> getMotsCles() {
        return motsCles;
    }

    public void setMotsCles(ArrayList<String> motsCles) {
        this.motsCles = motsCles;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Sportif sportif = (Sportif) o;

        return nom != null ? nom.equalsIgnoreCase(sportif.nom) : sportif.nom == null;
    }

    @Override
    public int hashCode() {
        return nom != null ? nom.toLowerCase().hashCode() : 0;
    }

}
