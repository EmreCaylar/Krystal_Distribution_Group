package be.kdg.prog6.warehousing.domain.exceptions;

public class NoWarehouseExistsException extends RuntimeException {
    public NoWarehouseExistsException() {
        super("No warehouse exists.");
    }

    public NoWarehouseExistsException(String message) {
        super(message);
    }
}
