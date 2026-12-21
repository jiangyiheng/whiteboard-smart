/**
 * Custom checked exception for student record validation and management errors.
 */
public class StudentManagementException extends Exception {
    private static final long serialVersionUID = 1L;

    public StudentManagementException(String message) {
        super(message);
    }
}
