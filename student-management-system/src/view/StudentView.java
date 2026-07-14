package view;

import java.util.List;
import model.Student;

public class StudentView {

    // Display Main Menu
    public void displayMenu() {

        System.out.println("\n==================================");
        System.out.println(" STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student By ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");

        System.out.println("==================================");
    }

    // Display Message
    public void displayMessage(String message) {

        System.out.println(message);

    }

    // Display One Student
    public void displayStudent(Student student) {

        if (student == null) {

            System.out.println("Student Not Found.");

        } else {

            System.out.println(student);

        }

    }

    // Display All Students
    public void displayStudentList(List<Student> studentList) {

        if (studentList.isEmpty()) {

            System.out.println("No Students Found.");

        } else {

            for (Student student : studentList) {

                System.out.println(student);
                System.out.println("--------------------------------");

            }

        }

    }

}
