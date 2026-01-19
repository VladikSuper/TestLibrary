package library.exception;

public class BookIsMissingException extends RuntimeException {
    public BookIsMissingException(String message) {
        super(message);
    }
}
