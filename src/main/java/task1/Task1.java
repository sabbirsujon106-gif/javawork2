package task1;

import java.util.Arrays;

class student {
    private String name;
    private int grade;

    public student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class Task1 {
    public static void main(String[] args) {

        student[] students = {
                new student("Marta", 82),
                new student("Jonas", 95),
                new student("Ieva", 71),
                new student("Tomas", 88)
        };

        // Sort by name
        Arrays.sort(students, (s1, s2) ->
                s1.getName().compareTo(s2.getName())
        );

        System.out.println("By name: " + Arrays.toString(students));

        // Sort by grade (highest to lowest)
        Arrays.sort(students, (s1, s2) ->
                Integer.compare(s2.getGrade(), s1.getGrade())
        );

        System.out.println("By grade: " + Arrays.toString(students));
    }
}