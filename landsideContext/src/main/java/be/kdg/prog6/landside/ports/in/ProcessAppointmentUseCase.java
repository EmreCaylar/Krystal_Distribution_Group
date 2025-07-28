package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.events.WarehouseStorageEvent;

public interface ProcessAppointmentUseCase {
   void processWarehouseEvent(WarehouseStorageEvent command);
}
