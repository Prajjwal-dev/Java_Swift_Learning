package StudentManagementSystem.Repository;

import StudentManagementSystem.Exception.StudentNotFoundException;
import StudentManagementSystem.Model.Student;

import java.util.List;

public interface StudentRepository {
    void add(Student student);
    Student findByID(int id) throws StudentNotFoundException;
    List<Student> findAll();
    void delete(int id) throws StudentNotFoundException;
    void update(Student student) throws StudentNotFoundException;
}
