package com.projetstage.event.Model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
public class Space implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id ;

    private String name ;
    private String categorie ;
    private String discription ;
    private String localisation ;
    @OneToOne
    private Gerant gerant ;
    public Gerant getGerant() {
        return gerant;
    }

    public void setGerant(Gerant gerant) {
        this.gerant = gerant;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getDiscription() {
        return discription;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public Space(Long id, String name,String categorie , String discription, String localisation) {
        this.id = id;
        this.name = name;
        this.categorie = categorie ;
        this.discription = discription;
        this.localisation = localisation;
    }

    public Space() {
    }
}
