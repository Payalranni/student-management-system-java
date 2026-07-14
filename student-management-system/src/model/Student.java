package model;

public class Student {

    // Private Fields
    private int id;
    private String name;
    private int age;
    private String gender;
    private String course;
    private String email;
    private String phone;
    private String address;

    // Default Constructor
    public Student() {

    }

    // Parameterized Constructor
    public Student(int id, String name, int age, String gender,
                   String course, String email,
                   String phone, String address) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.course = course;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for Age
    public int getAge() {
        return age;
    }

    // Setter for Age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter for Gender
    public String getGender() {
        return gender;
    }

    // Setter for Gender
    public void setGender(String gender) {
        this.gender = gender;
    }

    // Getter for Course
    public String getCourse() {
        return course;
    }

    // Setter for Course
    public void setCourse(String course) {
        this.course = course;
    }

    // Getter for Email
    public String getEmail() {
        return email;
    }

    // Setter for Email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for Phone
    public String getPhone() {
        return phone;
    }

    // Setter for Phone
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getter for Address
    public String getAddress() {
        return address;
    }

    // Setter for Address
    public void setAddress(String address) {
        this.address = address;
    }

    // Display Student Information
    @Override
    public String toString() {
        return "Student {" +
                "\nID = " + id +
                "\nName = " + name +
                "\nAge = " + age +
                "\nGender = " + gender +
                "\nCourse = " + course +
                "\nEmail = " + email +
                "\nPhone = " + phone +
                "\nAddress = " + address +
                "\n}";
    }
}
