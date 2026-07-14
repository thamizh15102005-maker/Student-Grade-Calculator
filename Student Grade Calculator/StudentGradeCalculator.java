import java.util.Scanner;

class Student {

    private String name;
    private int subjects;
    private int[] marks;
    private int total;
    private double average;
    private String grade;
    private String remark;

    Student(String name, int subjects) {
        this.name = name;
        this.subjects = subjects;
        marks = new int[subjects];
    }

    void getMarks() {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < subjects; i++) {
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                int m = sc.nextInt();

                if (m >= 0 && m <= 100) {
                    marks[i] = m;
                    break;
                } else {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }
            }
        }
    }

    void calculateResult() {

        total = 0;

        for (int mark : marks) {
            total += mark;
        }

        average = (double) total / subjects;

        if (average >= 90) {
            grade = "A+";
            remark = "Outstanding";
        } else if (average >= 80) {
            grade = "A";
            remark = "Excellent";
        } else if (average >= 70) {
            grade = "B";
            remark = "Very Good";
        } else if (average >= 60) {
            grade = "C";
            remark = "Good";
        } else if (average >= 50) {
            grade = "D";
            remark = "Needs Improvement";
        } else {
            grade = "F";
            remark = "Fail";
        }
    }

    void displayResult() {

        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Subjects     : " + subjects);
        System.out.println("Total Marks  : " + total + "/" + (subjects * 100));
        System.out.printf("Average      : %.2f%%\n", average);
        System.out.println("Grade        : " + grade);
        System.out.println("Remark       : " + remark);
        System.out.println("====================================");
    }
}

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====== STUDENT GRADE CALCULATOR ======");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Subjects: ");
        int subjects = sc.nextInt();

        Student student = new Student(name, subjects);

        student.getMarks();
        student.calculateResult();
        student.displayResult();
    }
}