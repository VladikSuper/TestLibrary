package library.exception;

public class ReaderNotFoundException extends Exception {

    public ReaderNotFoundException(String message) {
        super(message);
    }

    public ReaderNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}


