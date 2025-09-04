import org.example.*;
import org.junit.Test;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class GradeServiceTest {

    @Test
    public void testGetExamGrade() {
        Tuteur tutor = new Tuteur(1, "Dupont", "Jean", LocalDate.of(1980,1,1),
                "tutor@test.com", "0000", "Père");
        Student student = new Student(1, "Martin", "Paul", LocalDate.of(2000,1,1),
                "paul@test.com", "1111", "G1", tutor);
        Teacher teacher = new Teacher(1, "Prof", "Alice", LocalDate.of(1975,1,1),
                "prof@test.com", "2222", "Backend");

        Cour prog2 = new Cour(1, "PROG2", 6, teacher);
        Exam exam1 = new Exam(1, "Partiel", prog2, Instant.parse("2025-01-10T08:00:00Z"), 2);

        Grade grade = new Grade(student, exam1, 12.0, "Initial", Instant.parse("2025-01-11T10:00:00Z"));
        grade.addHistory(14.0, "Correction erreur", Instant.parse("2025-01-12T12:00:00Z"));

        List<Grade> notes = new ArrayList<>();
        notes.add(grade);

        GradeService service = new GradeService(notes);

        assertEquals(12.0, service.getExamGrade(exam1, student, Instant.parse("2025-01-11T11:00:00Z")));
        assertEquals(14.0, service.getExamGrade(exam1, student, Instant.parse("2025-01-13T10:00:00Z")));
    }

    @Test
    public void testGetCourseGrade() {
        Tuteur tutor = new Tuteur(1, "Dupont", "Jean", LocalDate.of(1980,1,1),
                "tutor@test.com", "0000", "Père");
        Student student = new Student(1, "Martin", "Paul", LocalDate.of(2000,1,1),
                "paul@test.com", "1111", "G1", tutor);
        Teacher teacher = new Teacher(1, "Prof", "Alice", LocalDate.of(1975,1,1),
                "prof@test.com", "2222", "Backend");

        Cour prog2 = new Cour(1, "PROG2", 6, teacher);
        Exam exam1 = new Exam(1, "Partiel", prog2, Instant.parse("2025-01-10T08:00:00Z"), 2);
        Exam exam2 = new Exam(2, "Final", prog2, Instant.parse("2025-02-20T08:00:00Z"), 3);

        Grade g1 = new Grade(student, exam1, 10.0, "Initial", Instant.parse("2025-01-11T10:00:00Z"));
        Grade g2 = new Grade(student, exam2, 15.0, "Initial", Instant.parse("2025-02-21T10:00:00Z"));

        List<Grade> notes = new ArrayList<>();
        notes.add(g1);
        notes.add(g2);

        GradeService service = new GradeService(notes);

        double expected = (6 * 2 + 13 * 3) / 5.0;
        assertEquals(expected, service.getCourseGrade(prog2, student, Instant.parse("2025-03-01T10:00:00Z")));
    }
}



