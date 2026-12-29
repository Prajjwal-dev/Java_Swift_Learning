package StudentManagementSystem.Repository;


import StudentManagementSystem.Exception.StudentNotFoundException;

import java.util.List;

public interface Repository<T> {
    void add(T item);
    T findByID(int id) throws Exception;
    List<T> findAll();
    void delete(T id) throws Exception;
    void update(T student) throws Exception;
}
