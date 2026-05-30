package co.edu.udec.sistemafifa.domain.exceptions;
@SuppressWarnings("unused")
public class InvalidMatchException extends RuntimeException {
    public InvalidMatchException(String message) {
        super(message);
    }

    public InvalidMatchException(String message, Throwable cause) {
        super(message, cause);
    }
}