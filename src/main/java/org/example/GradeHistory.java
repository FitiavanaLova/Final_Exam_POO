package org.example;

import java.time.Instant;

public class GradeHistory {
    private double valeur;
    private String motif;
    private Instant date;

    public GradeHistory(double valeur, String motif, Instant date) {
        this.valeur = valeur;
        this.motif = motif;
        this.date = date;
    }

    // getters
    public double getValeur() { return valeur; }
    public String getMotif() { return motif; }
    public Instant getDate() { return date; }
}

