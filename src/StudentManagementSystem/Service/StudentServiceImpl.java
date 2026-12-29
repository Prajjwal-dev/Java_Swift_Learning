package StudentManagementSystem.Service;

import StudentManagementSystem.Exception.StudentNotFoundException;
import StudentManagementSystem.Model.Student;
import StudentManagementSystem.Repository.StudentRepository;

//import java.util.ArrayList;
import java.util.*;

public class StudentServiceImpl implements StudentService{
        //ID Counter
        private static int studentId = 1;

        //As we are using Linked Hash Map from repository we don't need arraylist now
//        static ArrayList<Student> students = new ArrayList<>();

        private final StudentRepository repository;
        private final Scanner sc;

        //Constructor Injection
        public StudentServiceImpl(StudentRepository repository, Scanner sc) {
            this.repository = repository;
            this.sc = sc;
        }


        //Helper Function to find student through id for its reusability
    //now not used as we use the search id function directly form repository
//        private static Student findStudentById(int id) throws StudentNotFoundException {
//            for (Student student: students) {
//                if(student.getId() == id) {
//                    return student;
//                }
//            }
//
//            throw new StudentNotFoundException(id);
//        }

        @Override
        public void addStudent() {
            System.out.println("Enter your name: ");
            String name = sc.nextLine();

            //if name is blank
            if(name == null || name.isBlank()) {
                System.out.println("Name shouldn't be blank!");
                return;
            }

            System.out.println("Enter your age: ");
            int age;
            try {
                age = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("The Age must be in number!");
                return;
            }

            //if age less than or equal to 0
            if(age <= 0) {
                System.out.println("Age must be greater than zero!");
                return;
            }
            System.out.println("Enter your course: ");
            String course = sc.nextLine();

            //if course is blank
            if(course == null || course.isBlank()) {
                System.out.println("Name shouldn't be blank!");
                return;
            }

            try {
                repository.add(new Student(studentId, name, age, course));
                System.out.println("Your Student id is: " + studentId);
                studentId++;
                System.out.println("Student Created Successfully!");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        @Override
        public void viewAllStudents() {
            List<Student> students = repository.findAll();
            if(students.isEmpty()) {
                System.out.println("No Student Details Found!");
                return;
            }

            //As I used toString in student class it will display the details in that format
            System.out.println("\nStudent Details:");
            for (Student student: students) {
                System.out.println(student + "\n");
            }
        }

        public void searchStudentById(){
            List<Student> students = repository.findAll();

            //if student is empty
            if(students.isEmpty()) {
                System.out.println("No Student Details Found!");
                return;
            }

            //take input for id
            System.out.println("Enter your id: ");
            int id;

            try {
                id = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid id!");
                return;
            }

            try {
                Student student = repository.findByID(id);
                System.out.println("Student id found!");
                System.out.println(student);
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        public void updateStudent() {
            List<Student> students = repository.findAll();

            //if student is empty
            if(students.isEmpty()) {
                System.out.println("No Student Details Found!");
                return;
            }

            System.out.println("--Update Student--");
            System.out.println("Enter your student id: ");
            int id;

            try {
                id = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid id!");
                return;
            }

            Student student;
            try {
                student = repository.findByID(id);
                System.out.println("Student id found!");
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
                return;
            }

            int cho;
            do {
                System.out.println("1. Name");
                System.out.println("2. Age");
                System.out.println("3. Course");
                System.out.println("4. Exit Update");
                System.out.println("Enter your choice: ");

                try {
                    cho = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter valid menu choice!");
                    cho = 0;
                }


                switch (cho) {
                    case 1:
                        System.out.println("Enter your new name: ");
                        String name = sc.nextLine();

                        //if name is blank
                        if(name == null || name.isBlank()) {
                            System.out.println("Name shouldn't be blank!");
                            return;
                        }
                        student.setName(name);
                        break;

                    case 2:
                        System.out.println("Enter your new age: ");
                        int age;
                        try {
                            age = Integer.parseInt(sc.nextLine().trim());
                        } catch (InputMismatchException e) {
                            System.out.println("The Age must be in number!");
                            return;
                        }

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

                if(cho >= 1 && cho <= 3) {
                    try {
                        repository.update(student);
                        System.out.println("Updated!");
                    } catch (StudentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
            } while(cho != 4);
        }

        public void deleteStudent() {
            List<Student> students = repository.findAll();

            //if student is empty
            if(students.isEmpty()) {
                System.out.println("No Student Details Found!");
                return;
            }

            System.out.println("Enter your student id: ");
            int id;

            try {
                id = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid id!");
                return;
            }

            try {
                repository.delete(id);
                System.out.println("Student deleted at ID: " + id);
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        @Override
        public void viewAllCourses() {
            // String.CASE_INSENSETIVE_ORDER is used to make the collection of strings in alphabetic order with no validation of uppercase and lowercase
            //Also Using TreeSet for finding the unique courses that has been taken by students
            Set<String> courses = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

            for(Student student: repository.findAll()) {
                courses.add(student.getCourse());
            }

            if(courses.isEmpty()) {
                System.out.println("No course found!");
                return;
            }

            System.out.println("Courses: " + courses);
        }
    }

