package co.edu.udec.sistemafifa.domain.exceptions;
@SuppressWarnings("unused")
public class InvalidTeamException extends RuntimeException {
    public InvalidTeamException(String message) {
        super(message);
    }

    public InvalidTeamException(String message, Throwable cause) {
        super(message, cause);
    }
}