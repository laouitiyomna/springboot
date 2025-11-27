package com.yomna.evenements;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.yomna.evenements.entities.Evenement;
import com.yomna.evenements.entities.Genre;
import com.yomna.evenements.repos.EvenementRepository;

@SpringBootTest
class EvenementsApplicationTests {
	

    @Autowired
    private EvenementRepository evenementRepository;

	@Test
	public void testCreateEvenement() {
	    Evenement ev = new Evenement(
	        "Conférence BDD",
	        "Salle 101",
	        new Date(),
	        "Université Rades",
	        "contact@univ-rades.tn"
	    );
	    evenementRepository.save(ev);
	    System.out.println(ev);
	}

	@Test
	public void testFindEvenement() {
	    Evenement ev = evenementRepository.findById(1L).get();
	    System.out.println(ev);
	}

	@Test
	public void testUpdateEvenement() {
	    Evenement ev = evenementRepository.findById(1L).get();
	    ev.setNomEvenement("Conférence Spring Boot");
	    evenementRepository.save(ev);
	}

	@Test
	public void testDeleteEvenement() {
	    evenementRepository.deleteById(1L);
	}

	@Test
	public void testListerTousEvenements() {
	    List<Evenement> evs = evenementRepository.findAll();
	    for (Evenement ev : evs) {
	        System.out.println(ev);
	    }
	}
	
	@Test
	public void testFindByNomEvenement()
	{
	    List<Evenement> events = evenementRepository.findByNomEvenement("Conférence Java");
	    for (Evenement e : events)
	    {
	        System.out.println(e);
	    }
	}
	
	
	@Test
	public void testFindByNomEvenementContains()
	{
	    List<Evenement> events = evenementRepository.findByNomEvenementContains("Conférence");
	    for (Evenement e : events)
	    {
	        System.out.println(e);
	    }
	}
	
	@Test
	public void testFindByNomAndLieu() {
	    List<Evenement> events = evenementRepository.findByNomAndLieu("Conférence a", "Salle 101");
	    for (Evenement e : events) {
	        System.out.println(e);
	    }
	}
	
	@Test
	public void testFindByGenre() {

	    Genre g = new Genre();
	    g.setIdGenre(1L); 
	    List<Evenement> events = evenementRepository.findByGenre(g);
	    events.forEach(System.out::println);
	}

	@Test
	public void testFindByGenreId() {
	    List<Evenement> events = evenementRepository.findByGenreIdGenre(1L);
	    events.forEach(System.out::println);
	}
	
	@Test
	public void testFindByOrderByNomEvenementAsc() {
	    List<Evenement> evs = evenementRepository.findByOrderByNomEvenementAsc();
	    for (Evenement ev : evs) {
	        System.out.println(ev);
	    }
	}
	
	
	@Test
	public void testTrierEvenementsNomDate() {
	    List<Evenement> evs = evenementRepository.trierEvenementsNomDate();
	    for (Evenement ev : evs) {
	        System.out.println(ev);
	    }
	}
	
	
	
	
}
