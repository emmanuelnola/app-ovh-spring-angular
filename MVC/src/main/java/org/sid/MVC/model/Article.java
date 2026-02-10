package org.sid.MVC.model;

import jakarta.persistence.*;

import java.util.List;



public class Article {

    private Long id;

    private String nom;
    private double prix;
    private String categorie;


    private List<String> images;


    private List<String> tailles;
    private List<String> couleurs;

    // getters & setters
    public Article() {}

    public Article(String nom, double prix, String categorie,
                   List<String> images, List<String> tailles, List<String> couleurs) {
        this.nom = nom;
        this.prix = prix;
        this.categorie = categorie;
        this.images = images;
        this.tailles = tailles;
        this.couleurs = couleurs;
    }

    // ===============================
    // Getters & Setters
    // ===============================

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public List<String> getTailles() {
        return tailles;
    }

    public void setTailles(List<String> tailles) {
        this.tailles = tailles;
    }

    public List<String> getCouleurs() {
        return couleurs;
    }

    public void setCouleurs(List<String> couleurs) {
        this.couleurs = couleurs;
    }
}
