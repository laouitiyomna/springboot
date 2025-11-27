package com.yomna.evenements.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;

@RepositoryRestResource(path = "rest")
public interface EvenementRepository extends JpaRepository<Evenement, Long> {
	
	List<Evenement> findByNomEvenement(String nom);
	 List<Evenement> findByNomEvenementContains(String nom); 
	 
	 /*@Query("select e from Evenement e where e.nomEvenement like %?1% and e.lieu like %?2%")
	 List<Evenement> findByNomAndLieu(String nom, String lieu);*/

	 @Query("select e from Evenement e where e.nomEvenement like %:nom% and e.lieu like %:lieu%")
	 List<Evenement> findByNomAndLieu(@Param("nom") String nom, @Param("lieu") String lieu);
	 
	 @Query("select e from Evenement e where e.genre = ?1")
	 List<Evenement> findByGenre(Genre genre);
	 
	 List<Evenement> findByGenreIdGenre(Long idGenre);
	 
	 List<Evenement> findByOrderByNomEvenementAsc();
	 
	 @Query("select e from Evenement e order by e.nomEvenement ASC, e.dateEvenement DESC")
	 List<Evenement> trierEvenementsNomDate();
}