package az.project.bookreservation.exception;

public class NotAvailableBook extends RuntimeException{
    public NotAvailableBook(String message) {
        super(message);
    }
}
