package co.edu.udec.sistemafifa.domain.exceptions;
@SuppressWarnings("unused")
public class StadiumNotAvailableException extends RuntimeException {
    public StadiumNotAvailableException(String message) {
        super(message);
    }

    public StadiumNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}