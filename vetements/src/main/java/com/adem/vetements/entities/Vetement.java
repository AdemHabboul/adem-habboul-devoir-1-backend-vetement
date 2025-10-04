package com.adem.vetements.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import groovyjarjarantlr4.v4.runtime.misc.NotNull;

@Entity
public class Vetement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 4, max = 50)
    private String nomVetement;

    @Min(value = 10)
    @Max(value = 10000)
    private Double prixVetement;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent    
    private Date dateCreation;

    @ManyToOne
    private Marque marque;

    public Vetement() {
        super();
    }

    public Vetement(String nomVetement, Double prixVetement, Date dateCreation) {
        super();
        this.nomVetement = nomVetement;
        this.prixVetement = prixVetement;
        this.dateCreation = dateCreation;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomVetement() {
        return nomVetement;
    }

    public void setNomVetement(String nomVetement) {
        this.nomVetement = nomVetement;
    }

    public Double getPrixVetement() {
        return prixVetement;
    }

    public void setPrixVetement(Double prixVetement) {
        this.prixVetement = prixVetement;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    @Override
    public String toString() {
        return "Vetement [id=" + id + ", nomVetement=" + nomVetement
               + ", prixVetement=" + prixVetement
               + ", dateCreation=" + dateCreation + "]";
    }
}
