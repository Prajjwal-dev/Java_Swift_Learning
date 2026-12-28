package StudentManagementSystem.Repository;

import StudentManagementSystem.Exception.StudentNotFoundException;
import StudentManagementSystem.Model.Student;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryStudentRepository implements StudentRepository{

    //using Linked HashMap as it maintains insertion order as we use student id in this for searching the id of student and others
    private final Map<Integer, Student> students = new LinkedHashMap<>();

    @Override
    public void add(Student student)
    {
        students.put(student.getId(), student);
    }

    @Override
    public Student findByID(int id) throws StudentNotFoundException {
        Student student = students.get(id);

        if(student == null) {
            throw new StudentNotFoundException(id);
        }

        return student;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    @Override
    public void update(Student student) throws StudentNotFoundException {
        if(!students.containsKey(student.getId())) {
            throw new StudentNotFoundException(student.getId());
        }

        //the put operation is redundant as we use setter function in implementation but In the future, If we used database then queries can be used through this
        students.put(student.getId(), student);
    }

    @Override
    public void delete(int id) throws StudentNotFoundException{
        if(students.remove(id) == null) {
            throw new StudentNotFoundException(id);
        }
    }
}
