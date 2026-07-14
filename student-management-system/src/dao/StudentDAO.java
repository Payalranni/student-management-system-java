package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Student;

public class StudentDAO {

        // Paste the complete addStudent() code here
        public boolean addStudent(Student student) {

    String query = "INSERT INTO students(name, age, gender, course, email, phone, address) VALUES (?, ?, ?, ?, ?, ?, ?)";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setString(1, student.getName());
        preparedStatement.setInt(2, student.getAge());
        preparedStatement.setString(3, student.getGender());
        preparedStatement.setString(4, student.getCourse());
        preparedStatement.setString(5, student.getEmail());
        preparedStatement.setString(6, student.getPhone());
        preparedStatement.setString(7, student.getAddress());

        int rowsAffected = preparedStatement.executeUpdate();

        preparedStatement.close();
        connection.close();

        return rowsAffected > 0;

    } catch (SQLException e) {

        System.out.println("Error while adding student.");
        e.printStackTrace();
    }

    return false;
}
        // Paste the complete getAllStudents() code here
    public List<Student> getAllStudents() {

    List<Student> studentList = new ArrayList<>();

    String query = "SELECT * FROM students";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {

            Student student = new Student();

            student.setId(resultSet.getInt("id"));
            student.setName(resultSet.getString("name"));
            student.setAge(resultSet.getInt("age"));
            student.setGender(resultSet.getString("gender"));
            student.setCourse(resultSet.getString("course"));
            student.setEmail(resultSet.getString("email"));
            student.setPhone(resultSet.getString("phone"));
            student.setAddress(resultSet.getString("address"));

            studentList.add(student);
        }

        resultSet.close();
        preparedStatement.close();
        connection.close();

    } catch (SQLException e) {

        System.out.println("Error while fetching students.");
        e.printStackTrace();
    }

    return studentList;
}
        public Student getStudentById(int id) {

    String query = "SELECT * FROM students WHERE id = ?";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {

            Student student = new Student();

            student.setId(resultSet.getInt("id"));
            student.setName(resultSet.getString("name"));
            student.setAge(resultSet.getInt("age"));
            student.setGender(resultSet.getString("gender"));
            student.setCourse(resultSet.getString("course"));
            student.setEmail(resultSet.getString("email"));
            student.setPhone(resultSet.getString("phone"));
            student.setAddress(resultSet.getString("address"));

            resultSet.close();
            preparedStatement.close();
            connection.close();

            return student;
        }

        resultSet.close();
        preparedStatement.close();
        connection.close();

    } catch (SQLException e) {

        System.out.println("Error while searching student.");
        e.printStackTrace();
    }

    return null;
}
    

    public boolean updateStudent(Student student) {

    String query = "UPDATE students SET name=?, age=?, gender=?, course=?, email=?, phone=?, address=? WHERE id=?";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setString(1, student.getName());
        preparedStatement.setInt(2, student.getAge());
        preparedStatement.setString(3, student.getGender());
        preparedStatement.setString(4, student.getCourse());
        preparedStatement.setString(5, student.getEmail());
        preparedStatement.setString(6, student.getPhone());
        preparedStatement.setString(7, student.getAddress());
        preparedStatement.setInt(8, student.getId());

        int rowsAffected = preparedStatement.executeUpdate();

        preparedStatement.close();
        connection.close();

        return rowsAffected > 0;

    } catch (SQLException e) {

        System.out.println("Error while updating student.");
        e.printStackTrace();
    }

    return false;
}

   public boolean deleteStudent(int id) {

    String query = "DELETE FROM students WHERE id = ?";

    try {

        Connection connection = DBConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, id);

        int rowsAffected = preparedStatement.executeUpdate();

        preparedStatement.close();
        connection.close();

        return rowsAffected > 0;

    } catch (SQLException e) {

        System.out.println("Error while deleting student.");
        e.printStackTrace();
    }

    return false;
}
}