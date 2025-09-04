package org.example;

public class Cour {
    private int id;
    private String label;
    private int credits;
    private Teacher enseignant;

    public Cour(int id, String label, int credits, Teacher enseignant) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.enseignant = enseignant;
    }

    // getters
    public int getId() { return id; }
    public String getLabel() { return label; }
    public int getCredits() { return credits; }
    public Teacher getEnseignant() { return enseignant; }
}
