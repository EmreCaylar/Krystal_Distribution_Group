package be.kdg.prog6.warehousing.domain;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.util.UUID;

public class WarehouseUUIDDeserializer extends JsonDeserializer<Warehouse.WarehouseUUID> {

    @Override
    public Warehouse.WarehouseUUID deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String uuidStr = p.getText();
        UUID uuid = UUID.fromString(uuidStr);
        return new Warehouse.WarehouseUUID(uuid);
    }
}
