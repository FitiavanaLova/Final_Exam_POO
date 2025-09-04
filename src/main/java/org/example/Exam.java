package org.example;

import java.time.Instant;

import javax.print.attribute.standard.DateTimeAtCompleted;

public class Exam {
    private int id;
    private String titre;
    private Cour cours;
    private Instant dateHeure;
    private int coefficient;

    public Exam(int id, String titre, Cour cours, Instant dateHeure, int coefficient) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.dateHeure = dateHeure;
        this.coefficient = coefficient;
    }

    
    public int getId() { 
        return id; 
    }
    public String getTitre() { 
        return titre; 
    }
    public Cour getCours() { 
        return cours; 
    }
    public Instant getDateHeure() { 
        return dateHeure; 
    }
    public int getCoefficient() { 
        return coefficient; 
    }
}
}
