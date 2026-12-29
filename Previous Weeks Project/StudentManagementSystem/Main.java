package StudentManagementSystem;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    //ID Counter
    private static int studentId = 1;
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        //creating menu for accessing features of crud operations
        int ch;

        do {
            System.out.println("\n--Student Management System--");
            System.out.println("1. Add Student");
            System.out.println("2. View All Student");
            System.out.println("3. Search student using ID");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("Enter your choice: ");
            Scanner sc = new Scanner(System.in);
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    //Add student
                    addStudent();
                    break;

                case 2:
                    //view all students
                    viewAllStudents();
                    break;

                case 3:
                    //Search Student using ID
                    searchStudentById();
                    break;

                case 4:
                    //Update Student
                    updateStudent();
                    break;

                case 5:
                    //Delete Student
                    deleteStudent();
                    break;

                case 6:
                    //Exiting
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Wrong input!");
            }
        }while (ch != 6);
    }

    static void addStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        //clearing input buffer
        sc.nextLine();
        System.out.println("Enter your course: ");
        String course = sc.nextLine();

        students.add(new Student(studentId, name, age, course));
        System.out.println("Your Student id is: " + studentId);
        studentId++;
        System.out.println("Student Created Successfully!");
    }

    static void viewAllStudents() {
        if(students.isEmpty()) {
            System.out.println("No Student Details Found!");
            return;
        }

        //As i used tostring in student class it will dispaly the detaisl in that format
        System.out.println("\nStudent Details:");
        for (Student student: students) {
            System.out.println(student);
        }
    }

    static void searchStudentById() {
        //if student is empty
        if(students.isEmpty()) {
            System.out.println("No Student Details Found!");
            return;
        }

        //take input for id
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your id: ");
        int id = sc.nextInt();
        //Ill now traverse the students list to check if id is found or not
        for (Student student: students) {
            if(student.getId() == id) {
                System.out.println("Student id found!");
                System.out.println(student);
                return;
            } else {
                System.out.println("Student id not found!");
            }
        }
    }

    static void updateStudent() {
        //if student is empty
        if(students.isEmpty()) {
            System.out.println("No Student Details Found!");
            return;
        }

        System.out.println("--Update Student--");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your student id: ");
        int id = sc.nextInt();
        for (Student student: students) {
            if(student.getId() == id) {
                System.out.println("Student id found!");
                int cho;
                do {
                    System.out.println("1. Name");
                    System.out.println("2. Age");
                    System.out.println("3. Course");
                    System.out.println("4. Exit Update");
                    System.out.println("Enter your choice: ");
                    cho = sc.nextInt();
                    sc.nextLine();

                    switch (cho) {
                        case 1:
                            System.out.println("Enter your new name: ");
                            String name = sc.nextLine();
                            student.setName(name);
                            break;

                        case 2:
                            System.out.println("Enter your new age: ");
                            int age = sc.nextInt();
                            student.setAge(age);
                            break;

                        case 3:
                            System.out.println("Enter your new course: ");
                            String course = sc.nextLine();
                            student.setCourse(course);
                            break;

                        case 4:
                            //exiting the update operation
                            break;

                        default:
                            System.out.println("Wrong input!");
                    }
                } while(cho != 4);
            } else {
                System.out.println("Student id cannot be found!");
                return;
            }
        }
    }

    static void deleteStudent() {
        //if student is empty
        if(students.isEmpty()) {
            System.out.println("No Student Details Found!");
            return;
        }

        System.out.println("Enter your student id: ");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();

        boolean removed = students.removeIf(student -> student.getId() == id);

        if(removed) {
            System.out.println("Student id " + id + " deleted successfully!");
        } else {
            System.out.println("Student id not found!");
        }
    }
}
