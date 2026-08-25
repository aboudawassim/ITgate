package com.projetstage.event.Controller;

import com.projetstage.event.Model.Reservation;
import com.projetstage.event.Repository.ReservationView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;







@RestController
@RequestMapping("/Reservation")
public class ReservationController {
    @Autowired
    private ReservationView reservationView;

    @GetMapping("/All")
    public List<Reservation> listReservation() {
        return reservationView.findAll();
    }
/*
    @GetMapping("/getbyname")
    public List<Artiste> chercher (@RequestParam String nom) {
        return ArtisteView.findCategorieByNom (nom);
    }
    */

    @PostMapping("/Save")
    public Reservation saveReservation(@RequestBody Reservation r) {

        r.setDate_reservation(new Date());
        return reservationView.save(r);
    }
/*
    @PostMapping("/modif/{Id}")
    public Artiste modif(@RequestBody Artiste artiste, @PathVariable Long Id) {
        artiste.setId(Id);

    }
    */


    @DeleteMapping("/delete/{Id}")
    public HashMap<String, String> delete(@PathVariable Long Id) {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            reservationView.deleteById(Id);

            hashMap.put("etat", "Gerant supprimé ");
            return hashMap;
        } catch (Exception e) {
            hashMap.put("etat", "Gerant nom supprimé ");
            return hashMap;
        }

    }
}

