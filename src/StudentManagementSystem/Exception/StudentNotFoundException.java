package StudentManagementSystem.Exception;

public class StudentNotFoundException extends Exception{
    public StudentNotFoundException(int id) {
        super("No Student Found with ID: " + id);
    }

}
