package com.yomna.evenements.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.yomna.evenements.entities.Genre;
import com.yomna.evenements.repos.GenreRepository;

@RestController
@RequestMapping("/genres")
@CrossOrigin("*")
public class GenreRESTController {

    @Autowired
    private GenreRepository genreRepository;

    
    @RequestMapping(method = RequestMethod.GET)
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Genre getGenreById(@PathVariable("id") Long id) {
        return genreRepository.findById(id).orElse(null);
    }

  
    @RequestMapping(method = RequestMethod.POST)
    public Genre createGenre(@RequestBody Genre genre) {
        return genreRepository.save(genre);
    }

   
    @RequestMapping(method = RequestMethod.PUT)
    public Genre updateGenre(@RequestBody Genre genre) {
        return genreRepository.save(genre);
    }

    
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteGenre(@PathVariable("id") Long id) {
        genreRepository.deleteById(id);
    }

    
    @RequestMapping(value = "/nom/{nom}", method = RequestMethod.GET)
    public List<Genre> getGenresByNom(@PathVariable("nom") String nom) {
        return genreRepository.findByNomGenre(nom);
    }
}
