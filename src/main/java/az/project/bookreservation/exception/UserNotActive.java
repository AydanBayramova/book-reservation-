package az.project.bookreservation.exception;

public class UserNotActive extends RuntimeException {
    public UserNotActive(String message) {
        super(message);
    }
}
