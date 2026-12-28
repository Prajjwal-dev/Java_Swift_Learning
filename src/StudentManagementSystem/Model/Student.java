package StudentManagementSystem.Model;//StudentManagementSystem.StudentManagementSystem.Model.Student Management System

public class Student {
    //Instance Variable
    //using 4 details for now
    private String name;
    private int age;
    private final int id;
    private String course;

    //Constructor
    public Student(int id, String name, int age, String course) {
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
    public void setName(String name) {
        //If name is blank
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name shouldn't be blank!");
        }

        this.name = name.strip();
    }
    public void setAge(int age) {
        //if age is less than 0
        if(age <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0");
        }
        this.age = age;
    }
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


    //overriding class methods toString as it can be used to display the details directly through object
    @Override
    public String toString() {
        return "Student id: " + id
                + "\nName: " + name
                + "\nAge: " + age
                + "\nCourse: " + course;
    }

}
