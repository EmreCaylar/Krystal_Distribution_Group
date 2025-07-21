package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.common.events.WarehouseEvent;
import be.kdg.prog6.landside.adapters.out.messaging.commands.WarehouseCommand;

public interface ProcessAppointmentUseCase {
   boolean processWarehouseCommand(WarehouseEvent command);
}
