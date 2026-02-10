package org.sid.MVC.entities;

import jakarta.persistence.*;


@Entity
public class ArticleColor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;   // "Rouge", "Noir", ...
    private String rgba;   // "rgba(255,0,0,1)"

    // getters & setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRgba() { return rgba; }
    public void setRgba(String rgba) { this.rgba = rgba; }
}
