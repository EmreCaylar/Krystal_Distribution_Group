package be.kdg.prog6.waterside.domain.exceptions;

public class LoadingFailedException extends RuntimeException {
    public LoadingFailedException(String message) {
        super(message);
    }
}

