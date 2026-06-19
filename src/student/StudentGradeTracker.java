package student;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Student {

    String name;
    String enrollment;
    int maths, dsa, dbms, os, cn;

    Student(String name, String enrollment,
            int maths, int dsa, int dbms,
            int os, int cn) {

        this.name = name;
        this.enrollment = enrollment;
        this.maths = maths;
        this.dsa = dsa;
        this.dbms = dbms;
        this.os = os;
        this.cn = cn;
    }

    int getTotal() {
        return maths + dsa + dbms + os + cn;
    }

    double getAverage() {
        return getTotal() / 5.0;
    }

    double getPercentage() {
        return (getTotal() / 500.0) * 100;
    }

    int getHighest() {
        return Math.max(maths,
                Math.max(dsa,
                Math.max(dbms,
                Math.max(os, cn))));
    }

    int getLowest() {
        return Math.min(maths,
                Math.min(dsa,
                Math.min(dbms,
                Math.min(os, cn))));
    }

    String getGrade() {

        double avg = getAverage();

        if (avg >= 90)
            return "A+";
        else if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else if (avg >= 40)
            return "D";
        else
            return "F";
    }

    String getStatus() {

        if (maths >= 40 &&
            dsa >= 40 &&
            dbms >= 40 &&
            os >= 40 &&
            cn >= 40)
            return "PASS";

        return "FAIL";
    }
}

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Total Students");
            System.out.println("7. Display Topper");
            System.out.println("8. Student Ranking");
            System.out.println("9. Class Statistics");
            System.out.println("10. Generate Marksheet");
            System.out.println("11. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("\nTotal Students = " + students.size());
                    break;

                case 7:
                    displayTopper();
                    break;

                case 8:
                    displayRanking();
                    break;

                case 9:
                    classStatistics();
                    break;

                case 10:
                    generateMarksheet();
                    break;

                case 11:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);
    }

    static void addStudent() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        String enrollment;

        while (true) {

            System.out.print("Enter Enrollment Number (13 Characters): ");
            enrollment = sc.nextLine();

            if (enrollment.length() == 13)
                break;

            System.out.println("Invalid Enrollment Number!");
        }

        int maths = getValidMarks("Maths");
        int dsa = getValidMarks("DSA");
        int dbms = getValidMarks("DBMS");
        int os = getValidMarks("OS");
        int cn = getValidMarks("CN");

        students.add(new Student(
                name, enrollment,
                maths, dsa, dbms, os, cn));

        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Records Found!");
            return;
        }

        for (Student s : students) {

            System.out.println("\n---------------------------");
            System.out.println("Name : " + s.name);
            System.out.println("Enrollment : " + s.enrollment);
            System.out.println("Total : " + s.getTotal());
            System.out.printf("Average : %.2f\n", s.getAverage());
            System.out.printf("Percentage : %.2f%%\n",
                    s.getPercentage());
            System.out.println("Grade : " + s.getGrade());
            System.out.println("Status : " + s.getStatus());
        }
    }

    static void searchStudent() {

        System.out.print("Enter Enrollment Number: ");
        String enroll = sc.nextLine();

        for (Student s : students) {

            if (s.enrollment.equals(enroll)) {

                System.out.println("Student Found!");
                System.out.println("Name : " + s.name);
                System.out.println("Grade : " + s.getGrade());
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    static void updateStudent() {

        System.out.print("Enter Enrollment Number: ");
        String enroll = sc.nextLine();

        for (Student s : students) {

            if (s.enrollment.equals(enroll)) {

                System.out.println("Enter New Marks");

                s.maths = getValidMarks("Maths");
                s.dsa = getValidMarks("DSA");
                s.dbms = getValidMarks("DBMS");
                s.os = getValidMarks("OS");
                s.cn = getValidMarks("CN");

                System.out.println("Record Updated!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    static void deleteStudent() {

        System.out.print("Enter Enrollment Number: ");
        String enroll = sc.nextLine();

        for (Student s : students) {

            if (s.enrollment.equals(enroll)) {

                students.remove(s);
                System.out.println("Record Deleted!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    static void displayTopper() {

        if (students.isEmpty()) {
            System.out.println("No Records!");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {

            if (s.getAverage() >
                    topper.getAverage()) {

                topper = s;
            }
        }

        System.out.println("\n===== TOPPER =====");
        System.out.println("Name : " + topper.name);
        System.out.printf("Average : %.2f\n",
                topper.getAverage());
    }

    static void displayRanking() {

        if (students.isEmpty()) {
            System.out.println("No Records!");
            return;
        }

        ArrayList<Student> rankList =
                new ArrayList<>(students);

        Collections.sort(rankList,
                Comparator.comparingDouble(
                        Student::getAverage).reversed());

        System.out.println("\n===== RANKING =====");

        int rank = 1;

        for (Student s : rankList) {

            System.out.println(rank + ". "
                    + s.name
                    + " - "
                    + String.format("%.2f",
                    s.getAverage()));

            rank++;
        }
    }

    static void classStatistics() {

        if (students.isEmpty()) {
            System.out.println("No Records!");
            return;
        }

        double highest =
                students.get(0).getAverage();

        double lowest =
                students.get(0).getAverage();

        double sum = 0;

        for (Student s : students) {

            double avg = s.getAverage();

            if (avg > highest)
                highest = avg;

            if (avg < lowest)
                lowest = avg;

            sum += avg;
        }

        System.out.printf("Class Average : %.2f\n",
                sum / students.size());

        System.out.printf("Highest Average : %.2f\n",
                highest);

        System.out.printf("Lowest Average : %.2f\n",
                lowest);
    }

    static void generateMarksheet() {

        System.out.print(
                "Enter Enrollment Number: ");

        String enroll = sc.nextLine();

        for (Student s : students) {

            if (s.enrollment.equals(enroll)) {

                System.out.println(
                        "\n==========================");

                System.out.println("MARKSHEET");

                System.out.println(
                        "==========================");

                System.out.println(
                        "Name : " + s.name);

                System.out.println(
                        "Enrollment : "
                                + s.enrollment);

                System.out.println(
                        "Maths : " + s.maths);

                System.out.println(
                        "DSA : " + s.dsa);

                System.out.println(
                        "DBMS : " + s.dbms);

                System.out.println(
                        "OS : " + s.os);

                System.out.println(
                        "CN : " + s.cn);

                System.out.println(
                        "Total : " + s.getTotal());

                System.out.printf(
                        "Percentage : %.2f%%\n",
                        s.getPercentage());

                System.out.println(
                        "Grade : " + s.getGrade());

                System.out.println(
                        "Status : "
                                + s.getStatus());

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    static int getValidMarks(String subject) {

        int marks;

        while (true) {

            System.out.print(subject + " : ");

            marks = sc.nextInt();

            if (marks >= 0 &&
                    marks <= 100)
                return marks;

            System.out.println(
                    "Enter Marks Between 0 and 100");
        }
    }
}