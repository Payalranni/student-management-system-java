package controller;
import java.util.List;
import dao.StudentDAO;
import model.Student;
import util.InputHelper;
import view.StudentView;

public class StudentController {

    private StudentDAO studentDAO;
    private StudentView studentView;
    private InputHelper inputHelper;

    public StudentController() {

        studentDAO = new StudentDAO();
        studentView = new StudentView();
        inputHelper = new InputHelper();

    }

    public void startApplication() {

        boolean running = true;

       while (running) {

    studentView.displayMenu();

    int choice = inputHelper.readInt("Enter your choice: ");

    if (choice == 1) {

        Student student = new Student();

        student.setName(inputHelper.readString("Enter Name: "));
        student.setAge(inputHelper.readInt("Enter Age: "));
        student.setGender(inputHelper.readString("Enter Gender: "));
        student.setCourse(inputHelper.readString("Enter Course: "));
        student.setEmail(inputHelper.readString("Enter Email: "));
        student.setPhone(inputHelper.readString("Enter Phone: "));
        student.setAddress(inputHelper.readString("Enter Address: "));

        boolean result = studentDAO.addStudent(student);

        if (result) {
            studentView.displayMessage("Student Added Successfully.");
        } else {
            studentView.displayMessage("Failed to Add Student.");
        }
    }

    if (choice == 2) {

        List<Student> studentList = studentDAO.getAllStudents();

        studentView.displayStudentList(studentList);

    }

    if (choice == 3) {

        int id = inputHelper.readInt("Enter Student ID: ");

        Student student = studentDAO.getStudentById(id);

        studentView.displayStudent(student);

    }

    if (choice == 4) {

    int id = inputHelper.readInt("Enter Student ID to Update: ");

    Student student = studentDAO.getStudentById(id);

    if (student != null) {

        student.setName(inputHelper.readString("Enter New Name: "));
        student.setAge(inputHelper.readInt("Enter New Age: "));
        student.setGender(inputHelper.readString("Enter New Gender: "));
        student.setCourse(inputHelper.readString("Enter New Course: "));
        student.setEmail(inputHelper.readString("Enter New Email: "));
        student.setPhone(inputHelper.readString("Enter New Phone: "));
        student.setAddress(inputHelper.readString("Enter New Address: "));

        boolean result = studentDAO.updateStudent(student);

        if (result) {

            studentView.displayMessage("Student Updated Successfully.");

        } else {

            studentView.displayMessage("Failed to Update Student.");

        }

    } else {

        studentView.displayMessage("Student Not Found.");

    }

    }
    if (choice == 5) {

    int id = inputHelper.readInt("Enter Student ID to Delete: ");

    boolean result = studentDAO.deleteStudent(id);

    if (result) {

        studentView.displayMessage("Student Deleted Successfully.");

    } else {

        studentView.displayMessage("Student Not Found.");

    }

}

    if (choice == 6) {

        studentView.displayMessage("Thank You!");

        running = false;
    }

}
    }

}