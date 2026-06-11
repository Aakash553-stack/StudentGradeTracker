public class Student {

    private String name;
    private double grade;

    // Constructor - creates a new student
    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    // This controls how a Student looks when displayed in the list
    @Override
    public String toString() {
        String letterGrade;
        if (grade >= 90) letterGrade = "A";
        else if (grade >= 80) letterGrade = "B";
        else if (grade >= 70) letterGrade = "C";
        else if (grade >= 60) letterGrade = "D";
        else letterGrade = "F";

        return name + " - " + grade + "% (" + letterGrade + ")";
    }
}