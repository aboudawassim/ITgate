package com.projetstage.event.Model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
public class Artiste implements Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id ;
    @OneToOne
    private Gerant gerant ;
    private  String nom ;
    private  String prenom ;
    private String domaine ;
    private String carriere ;
    private String nationalite ;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public String getCarriere() {
        return carriere;
    }

    public void setCarriere(String carriere) {
        this.carriere = carriere;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public Gerant getGerant() {
        return gerant;
    }

    public void setGerant(Gerant gerant) {
        this.gerant = gerant;
    }

    public Artiste(Long id, String nom, String prenom, String domaine, String carriere, String nationalite) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.domaine = domaine;
        this.carriere = carriere;
        this.nationalite = nationalite;
    }

    public Artiste() {
    }
}
