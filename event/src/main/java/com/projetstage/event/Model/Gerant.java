package com.projetstage.event.Model;

import javax.persistence.*;
import java.io.Serializable;

@Entity

public class Gerant extends User implements Serializable {
    @OneToOne
    private Artiste artiste ;
    @OneToOne
    private Space space ;

    public Artiste getArtiste() {
        return artiste;
    }

    public void setArtiste(Artiste artiste) {
        this.artiste = artiste;
    }

    public Space getSpace() {
        return space;
    }

    public void setSpace(Space space) {
        this.space = space;
    }

    private String photo ;


    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Gerant(long id, String nom, String prenom, String email, String tel, String password, String username, String photo) {
        super(id, nom, prenom, email, tel, password, username);
        this.photo = photo;
    }

    public Gerant(String photo) {
        this.photo = photo;
    }

    public Gerant() {
    }
}
