package co.edu.udec.sistemafifa.domain.exceptions;
@SuppressWarnings("unused")
public class InvalidPlayerException extends RuntimeException {
    public InvalidPlayerException(String message) {
        super(message);
    }

    public InvalidPlayerException(String message, Throwable cause) {
        super(message, cause);
    }
}