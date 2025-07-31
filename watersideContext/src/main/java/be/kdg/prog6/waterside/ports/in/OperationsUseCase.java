package be.kdg.prog6.waterside.ports.in;

import be.kdg.prog6.waterside.events.OperationRequestCommand;

public interface OperationsUseCase {
    boolean startBunkeringAndInspection(OperationRequestCommand command);

    boolean signOffInspection(OperationRequestCommand command);
}
