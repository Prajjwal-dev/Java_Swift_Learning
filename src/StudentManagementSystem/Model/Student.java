package StudentManagementSystem.Model;//StudentManagementSystem.StudentManagementSystem.Model.Student Management System

public class Student extends Person{
    //Instance Variable
    //using 4 details for now where 2 details is in person abstract class
    private final int id;
    private String course;

    //Constructor
    public Student(int id, String name, int age, String course) {
        super(name, age);
        this.id = id;
        this.course = course;
    }

    //Getter

    public int getId() {
        return id;
    }

    public String getCourse() {
        return course;
    }

    //Setter
    //I used for updating only the necessary details that user wants to update
    public void setCourse(String course) {
        //If course is blank
        if(course == null || course.isBlank()) {
            throw new IllegalArgumentException("Course shouldn't be blank!");
        }

        //Trim the whitespace characters
        course = course.strip();

        if (course.length() > 100) {
            throw new IllegalArgumentException("Course name is too long!");
        }

        this.course = course;
    }

    @Override
    public String role() {
        return "Student";
    }


    //overriding class methods toString as it can be used to display the details directly through object
    @Override
    public String toString() {
        return "Student id: " + id
                + "\n" + super.toString()
                + "\nCourse: " + course;
    }

}
