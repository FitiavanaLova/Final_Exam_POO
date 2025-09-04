package org.example;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Grade {
    private Student student;
    private Exam exam;
    private List<GradeHistory> historique = new ArrayList<>();

    public Grade(Student student, Exam exam, double valeurInitiale, String motif, Instant date) {
        this.student = student;
        this.exam = exam;
        addHistory(valeurInitiale, motif, date);
    }

    public void addHistory(double valeur, String motif, Instant date) {
        historique.add(new GradeHistory(valeur, motif, date));
    }

    public double getCurrentValue(Instant t) {
        return historique.stream()
                .filter(h -> !h.getDate().isAfter(t))
                .reduce((first, second) -> second)
                .map(GradeHistory::getValeur)
                .orElse(0.0);
    }

    public Student getStudent() { return student; }
    public Exam getExam() { return exam; }

}
