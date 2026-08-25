package com.projetstage.event.Controller;

import com.projetstage.event.Model.Space;

import com.projetstage.event.Repository.SpaceView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;







@RestController
@CrossOrigin ("*")
@RequestMapping("/Space")
public class SpaceController {
    @Autowired
    private SpaceView spaceView;

    @GetMapping("/All")
    public List<Space> listSpace() {
        return spaceView.findAll();
    }
/*
    @GetMapping("/getbyname")
    public List<Artiste> chercher (@RequestParam String nom) {
        return ArtisteView.findCategorieByNom (nom);
    }
    */

    @PostMapping("/Save")
    public Space saveSpace(@RequestBody Space s) {
        return spaceView.save(s);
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
            spaceView.deleteById(Id);

            hashMap.put("etat", "Gerant supprimé ");
            return hashMap;
        } catch (Exception e) {
            hashMap.put("etat", "Gerant nom supprimé ");
            return hashMap;
        }

    }
}

