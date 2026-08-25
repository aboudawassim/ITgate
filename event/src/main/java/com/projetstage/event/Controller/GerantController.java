package com.projetstage.event.Controller;

import com.projetstage.event.Model.Artiste;
import com.projetstage.event.Model.Client;
import com.projetstage.event.Model.Gerant;
import com.projetstage.event.Model.Space;
import com.projetstage.event.Repository.ArtisteView;
import com.projetstage.event.Repository.GerantView;
import com.projetstage.event.Repository.SpaceView;
import com.projetstage.event.Services.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.OneToOne;
import javax.websocket.server.PathParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;







@RestController
@CrossOrigin("*")
@RequestMapping("/Gerant")
public class GerantController {
    @Autowired
    private GerantView gerantView;
    @Autowired
    private SpaceView spaceView ;
    @Autowired
    private ArtisteView artisteView ;

    @GetMapping("/All")
    public List<Gerant> listGerant() {
        return gerantView.findAll();
    }
/*
    @GetMapping("/getbyname")
    public List<Artiste> chercher (@RequestParam String nom) {
        return ArtisteView.findCategorieByNom (nom);
    }
    */
    @Autowired
    private StorageService storageService ;
    @PostMapping("/Save1/{idspace}")
    public Gerant saveGerantspace( Gerant g , @PathVariable Long idspace , @PathParam("file") MultipartFile file) {
        storageService.store(file) ;
        g.setPhoto(file.getOriginalFilename()) ;
        Space space=spaceView.getOne(idspace);
        g.setSpace(space);
        return gerantView.save(g);
    }
    @PostMapping("/Save/{idartiste}")
    public  Gerant saveGerantartiste( Gerant g ,@PathVariable Long idartiste , @PathParam("file") MultipartFile file ) {
        storageService.store(file);
        g.setPhoto(file.getOriginalFilename());
        Artiste artiste=artisteView.getOne(idartiste);
        g.setArtiste(artiste);
        return gerantView.save(g);
    }

    @PostMapping("/modif/{id}/{Idspace}")
    public Gerant modifspace(@RequestBody Gerant gerant, @PathVariable Long id ,@PathVariable Long Idspace) {
        gerant.setId(id);
        Space space=spaceView.getOne(Idspace);
        gerant.setSpace(space);
    return gerantView.saveAndFlush(gerant) ;
    }
    @PostMapping("/modif/{id}/{Idartiste}")
    public Gerant modifartiste(@RequestBody Gerant gerant , @PathVariable Long id , @PathVariable Long Idartiste) {
        gerant.setId(id);
        Artiste artiste=artisteView.getOne(Idartiste);
        gerant.setArtiste(artiste);
        return gerantView.saveAndFlush(gerant) ;
    }

    @DeleteMapping("/delete/{Id}")
    public HashMap<String, String> delete(@PathVariable Long Id) {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            gerantView.deleteById(Id);

            hashMap.put("etat", "Gerant supprimé ");
            return hashMap;
        } catch (Exception e) {
            hashMap.put("etat", "Gerant nom supprimé ");
            return hashMap;
        }

    }


        //@Autowired
        //StorageService storageService;

        List<String> files = new ArrayList<String>();

        @PostMapping("/post")
        public ResponseEntity<String> handleFileUpload(@RequestParam("file") MultipartFile file) {
            String message = "";
            try {
                storageService.store(file);
                files.add(file.getOriginalFilename());

                message = "You successfully uploaded " + file.getOriginalFilename() + "!";
                return ResponseEntity.status(HttpStatus.OK).body(message);
            } catch (Exception e) {
                message = "FAIL to upload " + file.getOriginalFilename() + "!";
                return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(message);
            }
        }

    @PostMapping("/login")
    public Gerant login(@RequestParam String email, @RequestParam String password) {
        return gerantView.login(email, password);
    }


}

