package com.projetstage.event.Controller;

import com.projetstage.event.Model.Client;
import com.projetstage.event.Repository.ClientView;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/Client")
public class ClientController {
    @Autowired
    private ClientView clientView;

    @GetMapping("/All")
    public List<Client> listClient() {
        return clientView.findAll();
    }
/*
    @GetMapping("/getbyname")
    public List<Artiste> chercher (@RequestParam String nom) {
        return ArtisteView.findCategorieByNom (nom);
    }
    */

    @PostMapping("/Save")
    public Client saveClient(@RequestBody Client c) {
        return clientView.save(c);
    }

    @PostMapping("/login")
    public Client login(@RequestParam String email, @RequestParam String password) {
        return clientView.login(email, password);

    }




    @DeleteMapping("/delete/{Id}")
    public HashMap<String, String> delete(@PathVariable Long Id) {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            clientView.deleteById(Id);

            hashMap.put("etat", "Client supprimé ");
            return hashMap;
        } catch (Exception e) {
            hashMap.put("etat", "Client nom supprimé ");
            return hashMap;
        }

    }
}

