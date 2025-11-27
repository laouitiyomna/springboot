
package com.yomna.evenements.service;

import java.util.List;
import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;

public interface EvenementService {

    // CRUD de base
    Evenement saveEvenement(Evenement e);
    Evenement updateEvenement(Evenement e);
    void deleteEvenement(Evenement e);
    void deleteEvenementById(Long id);
    Evenement getEvenement(Long id);
    List<Evenement> getAllEvenements();

    // Requêtes par nom
    List<Evenement> findByNomEvenement(String nom);
    List<Evenement> findByNomEvenementContains(String nom);

    // Requête par nom et lieu
    List<Evenement> findByNomAndLieu(String nom, String lieu);

    // Requêtes par genre
    List<Evenement> findByGenre(Genre genre);
    List<Evenement> findByGenreIdGenre(Long id);

    // Tri
    List<Evenement> findByOrderByNomEvenementAsc();
    List<Evenement> trierEvenementsNomDate(); // équivalent trierProduitsNomsPrix
}
