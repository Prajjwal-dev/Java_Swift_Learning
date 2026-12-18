package StudentManagementSystem;//StudentManagementSystem.StudentManagementSystem.Student Management System

public class Student {
    //Instance Variable
    //using 4 details for now
    private String name;
    private int age;
    private int id;
    private String course;

    //Constructor
    Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    //Getter
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public String getCourse() {
        return course;
    }

    //Setter
    //I used for updating only the necessary details that user wants to update
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }


    //overriding class methods tostring as it can be used to display the details direclty through object
    @Override
    public String toString() {
        return "Student id: " + id
                + "\nName: " + name
                + "\nAge: " + age
                + "\nCourse: " + course;
    }

}
