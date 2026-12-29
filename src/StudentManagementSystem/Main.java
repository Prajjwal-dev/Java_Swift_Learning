package StudentManagementSystem;
import StudentManagementSystem.Repository.InMemoryStudentRepository;
import StudentManagementSystem.Repository.StudentRepository;
import StudentManagementSystem.Service.StudentService;
import StudentManagementSystem.Service.StudentServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //creating menu for accessing features of crud operations
        int ch;
        try(Scanner sc = new Scanner(System.in)) { //Using try with resources here to close scanner automatically after its use
            StudentRepository repository = new InMemoryStudentRepository();
            StudentService studentService = new StudentServiceImpl(repository, sc);

            do {
                System.out.println("\n--Student Management System--");
                System.out.println("1. Add Student");
                System.out.println("2. View All Student");
                System.out.println("3. Search student using ID");
                System.out.println("4. Update Student Details");
                System.out.println("5. Delete Student");
                System.out.println("6. View All Courses");
                System.out.println("7. Exit");
                System.out.println("Enter your choice: ");
                //invalid menu input like strings use like abc
                try {
                    ch = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter valid menu choice!");
                    ch = 0;
                }
                switch (ch) {
                    case 1:
                        //Add student
                        studentService.addStudent();
                        break;

                    case 2:
                        //view all students
                        studentService.viewAllStudents();
                        break;

                    case 3:
                        //Search Student using ID
                        studentService.searchStudentById();
                        break;

                    case 4:
                        //Update Student
                        studentService.updateStudent();
                        break;

                    case 5:
                        //Delete Student
                        studentService.deleteStudent();
                        break;

                    case 6:
                        //View all courses
                        //This feature is used to find out about all courses that are unique taken from the students
                        studentService.viewAllCourses();
                        break;

                    case 7:
                        //Exiting
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Wrong input!");
                }
            }while (ch != 7);
        }
    }
}
