package org.sid.MVC.entities;
import org.sid.MVC.model.ArticleStatus;

import jakarta.persistence.*;
import java.util.List;


import jakarta.persistence.*;
import java.util.List;

@Entity
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom de l'article
     */
    @Column(nullable = false)
    private String nom;

    /**
     * Prix de l'article
     */
    @Column(nullable = false)
    private double prix;

    /**
     * Catégorie de l'article
     */
    @Column(nullable = false)
    private String categorie;

    /**
     * Liste des images (URL ou nom de fichier)
     */
    @ElementCollection
    @CollectionTable(
            name = "article_images",
            joinColumns = @JoinColumn(name = "article_id")
    )
    @Column(name = "image")
    private List<String> images;

    /**
     * Tailles disponibles pour l'article
     */
    @ElementCollection
    @CollectionTable(
            name = "article_tailles",
            joinColumns = @JoinColumn(name = "article_id")
    )
    @Column(name = "taille")
    private List<String> tailles;

    /**
     * Couleurs disponibles pour l'article
     */
    @ManyToMany
    @JoinTable(
            name = "article_colors",
            joinColumns = @JoinColumn(name = "article_id"),
            inverseJoinColumns = @JoinColumn(name = "color_id")
    )
    private List<ArticleColor> colors;

    /**
     * Statut de l'article
     */
    @Enumerated(EnumType.STRING)
    private ArticleStatus status = ArticleStatus.NONE;

    // getters & setters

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

    public List<ArticleColor> getColors() {
        return colors;
    }

    public void setColors(List<ArticleColor> colors) {
        this.colors = colors;
    }

    public ArticleStatus getStatus() {
        return status;
    }

    public void setStatus(ArticleStatus status) {
        this.status = status;
    }
}
