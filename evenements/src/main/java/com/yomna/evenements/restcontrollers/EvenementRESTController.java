package com.yomna.evenements.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;
import com.yomna.evenements.service.EvenementService;

@RestController
@RequestMapping("/api/evenements")
public class EvenementRESTController {
    @Autowired
    private EvenementService evenementService;

    @GetMapping()
    public List<Evenement> getAllEvenements() {
        return evenementService.getAllEvenements();
    }
    
    
  //@RequestMapping(value="/{id}",method = RequestMethod.GET)
    @GetMapping("/{id}")
    public Evenement getEvenementById(@PathVariable("id") Long id) {
        return evenementService.getEvenement(id);
    }
    
  //@RequestMapping(method = RequestMethod.POST)
    @PostMapping()
    public Evenement createEvenement(@RequestBody Evenement evenement) {
        return evenementService.saveEvenement(evenement);
    }
    
  //@RequestMapping(method = RequestMethod.PUT)
    @PutMapping()
    public Evenement updateEvenement(@RequestBody Evenement evenement) {
        return evenementService.updateEvenement(evenement);
    }
    
  //@RequestMapping(value="/{id}",method = RequestMethod.DELETE)
    @DeleteMapping("/{id}")
    public void deleteEvenement(@PathVariable("id") Long id) {
        evenementService.deleteEvenementById(id);
    }
    
    
  //@RequestMapping(value="/genre/{genre}", method = RequestMethod.GET)
    @GetMapping("/genre/{idGenre}")
    public List<Evenement> getEvenementsByGenre(@PathVariable("idGenre") Long idGenre) {
        return evenementService.findByGenreIdGenre(idGenre);
    }

}