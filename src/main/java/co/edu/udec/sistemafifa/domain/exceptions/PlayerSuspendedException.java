package co.edu.udec.sistemafifa.domain.exceptions;
@SuppressWarnings("unused")
public class PlayerSuspendedException extends RuntimeException {
    public PlayerSuspendedException(String message) {
        super(message);
    }

    public PlayerSuspendedException(String message, Throwable cause) {
        super(message, cause);
    }
}