package edu.btj.gradebook;

import java.util.Arrays;
import java.util.Scanner;

public class App {
    static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " ");
            String line = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(line);
                if (val < min || val > max) {
                    System.out.printf("Please enter between %d and %d.%n", min, max);
                    continue;
                }
                return val;
            } catch (NumberFormatException ex) {
                System.out.println("Not a valid integer. Try again.");
            } finally {
                // finally always runs
                System.out.println("It works always!!!");
            }
        }
    }

    static String gradeLabel(char letter) {
        switch (letter) {
            case 'A': return "A (Excellent)";
            case 'B': return "B (Good)";
            case 'C': return "C (Satisfactory)";
            case 'D': return "D (Pass)";
            default:  return "F (Fail)";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== GradeBook CLI (NetBeans/Maven) ===");
        System.out.print("Student name: ");
        String name = sc.nextLine().trim();
        int id = readIntInRange(sc, "Student ID (int):", 1, 1_000_000);

        int n = readIntInRange(sc, "How many marks (1..10)?", 1, 10);
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            marks[i] = readIntInRange(sc, "Mark #" + (i + 1) + " (0..100):", 0, 100);
        }

        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        double avg = sum * 1.0 / n;
        String passMsg = (avg >= 40.0) ? "PASS" : "FAIL";

        System.out.print("Use Undergrad strict policy (each mark >= 40 required)? (y/n): ");
        boolean strict = sc.nextLine().trim().toLowerCase().startsWith("y");

        Gradable g = strict ? new UndergradStudent(name, id) : new Student(name, id);
        if (g instanceof Student) {
            ((Student) g).addMarks(marks);
        }

        if (avg < 40) System.out.println("Heads up: average below 40.");
        else System.out.println("Nice: average >= 40.");

        char letter = g.gradeLetter();
        System.out.println("\n--- Summary ---");
        System.out.printf("Name: %s | ID: %d%n", name, id);
        System.out.printf("Marks: %s%n", Arrays.toString(marks));
        System.out.printf("Average: %.2f | %s%n", avg, passMsg);
        System.out.printf("Policy: %s%n", strict ? "Undergrad (strict per-mark)" : "Default (avg bands)");
        System.out.printf("Final grade: %s%n", gradeLabel(letter));

        System.out.print("Reversed: [");
        for (int i = marks.length - 1; i >= 0; i--) {
            System.out.print(marks[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println("]");
    }
}
