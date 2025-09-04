package org.example;

import java.time.Instant;
import java.util.List;

public class GradeService {
    private List<Grade> notes;

    public GradeService(List<Grade> notes) {
        this.notes = notes;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        return notes.stream()
                .filter(g -> g.getExam().equals(exam) && g.getStudent().equals(student))
                .map(g -> g.getCurrentValue(t))
                .findFirst()
                .orElse(0.0);
    }

    public double getCourseGrade(Cour cour, Student student, Instant t) {
        List<Grade> notesCours = notes.stream()
                .filter(g -> g.getExam().getCours().equals(cour) && g.getStudent().equals(student))
                .toList();

        double total = 0.0;
        int totalCoef = 0;
        for (Grade g : notesCours) {
            total += g.getCurrentValue(t) * g.getExam().getCoefficient();
            totalCoef += g.getExam().getCoefficient();
        }

        return totalCoef == 0 ? 0.0 : total / totalCoef;
    }
}
