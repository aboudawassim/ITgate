package com.projetstage.event.Model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity

public class Event implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    public Gerant getGerants() {
        return gerants;
    }

    public void setGerants(Gerant gerants) {
        this.gerants = gerants;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
    @ManyToOne
    private Gerant gerants;
    @OneToMany (mappedBy ="event" )
    private List<Reservation> reservations;

    private String event_title ;
    private String event_description ;
    private Date event_date ;
    private Date event_created_date ;
    private String event_ville ;
    private String prix ;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEvent_title() {
        return event_title;
    }

    public void setEvent_title(String event_title) {
        this.event_title = event_title;
    }

    public String getEvent_description() {
        return event_description;
    }

    public void setEvent_description(String event_description) {
        this.event_description = event_description;
    }

    public Date getEvent_date() {
        return event_date;
    }

    public void setEvent_date(Date event_date) {
        this.event_date = event_date;
    }

    public Date getEvent_created_date() {
        return event_created_date;
    }

    public void setEvent_created_date(Date event_created_date) {
        this.event_created_date = event_created_date;
    }

    public String getEvent_ville() {
        return event_ville;
    }

    public void setEvent_ville(String event_ville) {
        this.event_ville = event_ville;
    }

    public String getPrix() {
        return prix;
    }

    public void setPrix(String prix) {
        this.prix = prix;
    }

    public Event(long id, String event_title, String event_description, Date event_date, Date event_created_date, String event_ville, String prix) {
        this.id = id;
        this.event_title = event_title;
        this.event_description = event_description;
        this.event_date = event_date ;
        this.event_created_date = event_created_date;
        this.event_ville = event_ville;
        this.prix = prix ;
    }

    public Event() {
    }
}
