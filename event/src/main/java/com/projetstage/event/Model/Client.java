package com.projetstage.event.Model;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.List;

@Entity

public class Client extends User implements Serializable {
    @OneToMany (mappedBy = "clients")
    private List<Reservation> reservations ;
    public Client(Long id, String nom, String prenom, String email, String tel, String password, String username) {
        super(id, nom, prenom, email, tel, password, username);
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public Client() {
    }
}
