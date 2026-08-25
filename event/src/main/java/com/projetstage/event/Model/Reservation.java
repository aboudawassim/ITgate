package com.projetstage.event.Model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
@Entity

public class Reservation implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @ManyToOne
   private Client clients ;
    @ManyToOne
    private Event event ;

    private String nom_reservation ;
    private Date date_reservation ;
    private String table_reservation ;
    private long prix_totale ;

    public Client getClients() {
        return clients;
    }

    public void setClients(Client clients) {
        this.clients = clients;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom_reservation() {
        return nom_reservation;
    }

    public void setNom_reservation(String nom_reservation) {
        this.nom_reservation = nom_reservation;
    }

    public Date getDate_reservation() {
        return date_reservation;
    }

    public void setDate_reservation(Date date_reservation) {
        this.date_reservation = date_reservation;
    }

    public String getTable_reservation() {
        return table_reservation;
    }

    public void setTable_reservation(String table_reservation) {
        this.table_reservation = table_reservation;
    }

    public long getPrix_totale() {
        return prix_totale;
    }

    public void setPrix_totale(long prix_totale) {
        this.prix_totale = prix_totale;
    }


    public Reservation(Client clients, Event event, Long id, String nom_reservation, Date date_reservation, String table_reservation, long prix_totale) {
        this.clients = clients;
        this.event = event;
        this.id = id;
        this.nom_reservation = nom_reservation;
        this.date_reservation = date_reservation;
        this.table_reservation = table_reservation;
        this.prix_totale = prix_totale;
    }

    public Reservation() {
    }
}
