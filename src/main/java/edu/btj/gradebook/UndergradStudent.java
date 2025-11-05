package edu.btj.gradebook;

import java.util.List;

public class UndergradStudent extends Student {
    public UndergradStudent(String name, int id) {
        super(name, id);
    }

    @Override
    public char gradeLetter() {
        List<Integer> ms = getMarks();
        for (int m : ms) {
            if (m < 40) return 'F';
        }
        return super.gradeLetter();
    }
}
