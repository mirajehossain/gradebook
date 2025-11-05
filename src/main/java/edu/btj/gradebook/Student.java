package edu.btj.gradebook;

import java.util.ArrayList;
import java.util.List;

public class Student implements Gradable {
    private final String name;
    private final int id;
    private final List<Integer> marks = new ArrayList<>();

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void addMark(int mark) {
        if (mark < 0 || mark > 100) throw new IllegalArgumentException("mark 0..100");
        marks.add(mark);
    }

    public void addMarks(int[] arr) {
        if (arr == null) return;
        for (int m : arr) addMark(m);
    }

    public List<Integer> getMarks() { return new ArrayList<>(marks); }

    @Override
    public double avg() {
        if (marks.isEmpty()) return 0.0;
        int sum = 0; for (int m : marks) sum += m;
        return sum * 1.0 / marks.size();
    }

    @Override
    public char gradeLetter() {
        double a = avg();
        if      (a >= 80) return 'A';
        else if (a >= 70) return 'B';
        else if (a >= 60) return 'C';
        else if (a >= 50) return 'D';
        else              return 'F';
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + ", avg=" + String.format("%.2f", avg()) + ", marks=" + marks + "}";
    }
}
