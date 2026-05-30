package co.edu.udec.sistemafifa.domain.exceptions;
@SuppressWarnings("unused")
public class InvalidChampionshipException extends RuntimeException {
    public InvalidChampionshipException(String message) {
        super(message);
    }

    public InvalidChampionshipException(String message, Throwable cause) {
        super(message, cause);
    }
}