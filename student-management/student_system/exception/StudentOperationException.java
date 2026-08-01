package student_system.exception;

public class StudentOperationException extends RuntimeException{
    public StudentOperationException(String message){
        super(message);
    }
}
