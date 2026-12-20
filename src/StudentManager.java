import java.util.*;

public class StudentManager{

    private List<Student> students = new ArrayList<>();
    private Set<String> studentIds = new HashSet<>();
    
    public StudentManager(){

    }
    
    public boolean add(Student aStudent){
        // TODO
        // detect duplication by studentID
        return false;
    }
    
    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentByID(String aID) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    public boolean getExistenceByID(String aID) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }
    
    public boolean deleteStudentByID(String aID) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    //TODO: findById, update, delete, calculateTuition, etc.
    
}