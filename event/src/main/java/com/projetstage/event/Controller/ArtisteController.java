package com.projetstage.event.Controller;

import com.projetstage.event.Model.Artiste;
import org.springframework.web.bind.annotation.*;
import com.projetstage.event.Repository.ArtisteView;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/Artiste")
public class ArtisteController {
    @Autowired
    private ArtisteView artisteView;

    @GetMapping("/All")
    public List<Artiste> listArtiste() {
        return artisteView.findAll();
    }
/*
    @GetMapping("/getbyname")
    public List<Artiste> chercher (@RequestParam String nom) {
        return ArtisteView.findCategorieByNom (nom);
    }
    */

    @PostMapping("/Save")
    public Artiste saveCategorie(@RequestBody Artiste a) {
        return artisteView.save(a);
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
            artisteView.deleteById(Id);

            hashMap.put("etat", "Artiste supprimé ");
            return hashMap;
        } catch (Exception e) {
            hashMap.put("etat", "Artiste nom supprimé ");
            return hashMap;
        }

    }
    /*
        return artisteView.saveAndFlush(artiste);

     */
}
