package com.yomna.evenements.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Evenement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvenement;

    private String nomEvenement;
    private String lieu;
    private Date dateEvenement;
    private String organisateur;
    private String email;

    @ManyToOne
    private Genre genre; // Relation ManyToOne

    public Evenement() {}

    public Evenement(String nomEvenement, String lieu, Date dateEvenement,
                     String organisateur, String email) {
        this.nomEvenement = nomEvenement;
        this.lieu = lieu;
        this.dateEvenement = dateEvenement;
        this.organisateur = organisateur;
        this.email = email;
    }

    public Long getIdEvenement() {
        return idEvenement;
    }

    public void setIdEvenement(Long idEvenement) {
        this.idEvenement = idEvenement;
    }

    public String getNomEvenement() {
        return nomEvenement;
    }

    public void setNomEvenement(String nomEvenement) {
        this.nomEvenement = nomEvenement;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public Date getDateEvenement() {
        return dateEvenement;
    }

    public void setDateEvenement(Date dateEvenement) {
        this.dateEvenement = dateEvenement;
    }

    public String getOrganisateur() {
        return organisateur;
    }

    public void setOrganisateur(String organisateur) {
        this.organisateur = organisateur;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Evenement [idEvenement=" + idEvenement +
               ", nomEvenement=" + nomEvenement +
               ", lieu=" + lieu +
               ", dateEvenement=" + dateEvenement +
               ", organisateur=" + organisateur +
               ", email=" + email +
               (genre != null && genre.getNomGenre() != null ? ", genre=" + genre.getNomGenre() : "") +
               "]";
    }
}
