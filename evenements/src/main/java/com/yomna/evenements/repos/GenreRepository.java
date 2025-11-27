package com.yomna.evenements.repos;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.yomna.evenements.entities.Genre;
import java.util.List;


@CrossOrigin("http://localhost:4200/") 
public interface GenreRepository extends JpaRepository<Genre, Long> {
    
    List<Genre> findByNomGenre(String nomGenre);
}