package org.example;

import org.example.Tuteur;

import java.time.LocalDate;

public class Student {
    private int id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String email;
    private String telephone;
    private String groupe;
    private Tuteur tuteur;

    public Student(int id, String nom, String prenom, LocalDate dateNaissance,
                   String email, String telephone, String groupe, Tuteur tuteur) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.groupe = groupe;
        this.tuteur = tuteur;
    }

    // getters
    public int getId() {
         return id;
         }
    public String getNom() {
         return nom; 
        }
    public String getPrenom() { 
        return prenom; 
    }
    public LocalDate getDateNaissance() { 
        return dateNaissance; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getTelephone() { 
        return telephone; 
    }
    public String getGroupe() { 
        return groupe; 
    }
    public Tuteur getTuteur() { return tuteur; }
}
