package com.projetstage.event.Controller;

import com.projetstage.event.Model.Event;
import com.projetstage.event.Model.Gerant;
import com.projetstage.event.Repository.EventView;
import com.projetstage.event.Repository.GerantView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.xml.stream.events.EndElement;
import java.util.Date;
import java.util.HashMap;
import java.util.List;




@RestController
@RequestMapping("/Event")
public class EventController {
    @Autowired
    private EventView eventView;
    @Autowired
    private GerantView gerantView ;

    @GetMapping("/All")
    public List<Event> listEvent() {
        return eventView.findAll();
    }
/*
    @GetMapping("/getbyname")
    public List<Artiste> chercher (@RequestParam String nom) {
        return ArtisteView.findCategorieByNom (nom);
    }
    */
    @GetMapping("/one/{id}")
    public Gerant getoneevent(@PathVariable Long id) {
        return gerantView.getOne(id);
    }

    @PostMapping("/Save/{idgerant}")
    public Event saveEvent(@RequestBody Event e,@PathVariable Long idgerant) {
        Gerant gerant= gerantView.getOne(idgerant) ;
    e.setGerants(gerant);
    e.setEvent_date(new Date());
    e.setEvent_created_date(new Date());
        return eventView.save(e);
    }

    @PostMapping("/modif/{Id}")
    public Event modif(@RequestBody Event event, @PathVariable Long Id) {
        event.setId(Id);
        Event event1=eventView.getOne(Id);
        event.setGerants(event1.getGerants());
return eventView.saveAndFlush(event);

    }



    @DeleteMapping("/delete/{Id}")
    public HashMap<String, String> delete(@PathVariable Long Id) {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            eventView.deleteById(Id);

            hashMap.put("etat", "Event supprimé ");
            return hashMap;
        } catch (Exception e) {
            hashMap.put("etat", "Event nom supprimé ");
            return hashMap;
        }

    }
}

