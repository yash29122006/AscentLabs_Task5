
import java.io.*;
import java.nio.file.*;
import java.util.*;

class Student {

    String name, grade;
    double marks, max, percentage;

    Student(String name, double marks, double max) {
        this.name = name;
        this.marks = marks;
        this.max = max;
        this.percentage = (marks / max) * 100;

        grade = percentage >= 90 ? "A+"
                : percentage >= 80 ? "A"
                        : percentage >= 70 ? "B"
                                : percentage >= 60 ? "C"
                                        : percentage >= 50 ? "D" : "F";
    }
}

public class Main {

    public static void main(String[] args) {

        Path input = Path.of("students.txt");
        Path output = Path.of("report.txt");

        List<Student> students = new ArrayList<>();

        Map<String, Integer> gradeCount = new LinkedHashMap<>();

        for (String g : List.of("A+", "A", "B", "C", "D", "F")) {
            gradeCount.put(g, 0);
        }

        int row = 0, passed = 0, failed = 0;
        double totalPercentage = 0;
        Student topper = null;

        try (BufferedReader r = Files.newBufferedReader(input); BufferedWriter w = Files.newBufferedWriter(output)) {

            String line;

            while ((line = r.readLine()) != null) {

                row++;

                if (line.isBlank()) {
                    continue;
                }

                String[] p = line.split(",");

                if (p.length != 3) {
                    w.write("Line " + row + ": Invalid format");
                    w.newLine();
                    continue;
                }

                try {
                    String name = p[0].trim();
                    double marks = Double.parseDouble(p[1].trim());
                    double max = Double.parseDouble(p[2].trim());

                    if (name.isEmpty() || max <= 0
                            || marks < 0 || marks > max) {
                        throw new IllegalArgumentException();
                    }

                    Student s = new Student(name, marks, max);

                    students.add(s);

                    totalPercentage += s.percentage;

                    gradeCount.put(s.grade,
                            gradeCount.get(s.grade) + 1);

                    if (s.percentage >= 50) {
                        passed++;
                    } else {
                        failed++;
                    }

                    if (topper == null
                            || s.percentage > topper.percentage) {
                        topper = s;
                    }

                } catch (RuntimeException ex) {
                    w.write("Line " + row + ": Invalid student data");
                    w.newLine();
                }
            }

            w.newLine();
            w.write("                    STUDENT REPORT CARD");
            w.newLine();

            w.write(String.format(
                    "%-20s %-12s %-12s %-12s %-8s",
                    "NAME", "MARKS", "MAX MARKS", "PERCENTAGE", "GRADE"));

            w.newLine();

            w.write("-------------------------------------------------------------------");
            w.newLine();

            for (Student s : students) {

                w.write(String.format(
                        "%-20s %-12.2f %-12.2f %-11.2f%% %-8s",
                        s.name, s.marks, s.max,
                        s.percentage, s.grade));

                w.newLine();
            }
            w.newLine();

            w.write("\n         CLASS SUMMARY");
            w.newLine();

            w.write("Total Students : " + students.size());
            w.newLine();

            if (!students.isEmpty()) {

                w.write(String.format(
                        "Class Average  : %.2f%%",
                        totalPercentage / students.size()));

                w.newLine();

                w.write("Passed Students: " + passed);
                w.newLine();

                w.write("Failed Students: " + failed);
                w.newLine();

                w.write(String.format(
                        "Topper         : %s (%.2f%%)",
                        topper.name, topper.percentage));

                w.newLine();

            } else {
                w.write("No valid student records found.");
                w.newLine();
            }

            w.write("\n         GRADE SUMMARY");
            w.newLine();

            for (String g : gradeCount.keySet()) {

                w.write(String.format(
                        "Grade %-3s : %d students",
                        g, gradeCount.get(g)));

                w.newLine();
            }
            w.newLine();

            w.write("Processed Records: " + students.size());

            System.out.println("Report generated successfully!");
            System.out.println("Location: " + output.toAbsolutePath());

        } catch (IOException ex) {

            System.out.println(
                    "File error: " + ex.getMessage()
                    + "; ensure students.txt exists.");
        }
    }
}