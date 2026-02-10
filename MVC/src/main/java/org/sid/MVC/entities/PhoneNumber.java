package org.sid.MVC.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "phone_number")
public class PhoneNumber {

    @Id
    private Long id = 1L; // TOUJOURS 1 → un seul numéro

    @Column(nullable = false, unique = true)
    private String number;

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}

