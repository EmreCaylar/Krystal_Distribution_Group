package be.kdg.prog6.warehousing.domain.exceptions;

public class NotEnoughMaterialsInWarehouseException extends RuntimeException {
    public NotEnoughMaterialsInWarehouseException() {
        super("Not enough materials in the warehouse.");
    }

    public NotEnoughMaterialsInWarehouseException(String message) {
        super(message);
    }
}
