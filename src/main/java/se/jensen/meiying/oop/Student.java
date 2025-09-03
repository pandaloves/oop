package se.jensen.meiying.oop;

// Student-klass

public class Student {
    private String name;
    private String studentId;
    private double grade;

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("StudentId: " + studentId);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {
        Student student = new Student("Mary", "888");
        student.setGrade(148.5);

        student.printInfo();
    }
}
