-- Insert raw materials first
INSERT INTO warehousing.raw_material (raw_material, name, description, storage_price_per_day, price_per_ton) VALUES
                                                                                                                 (uuid_to_bin('E7F55B3A1C8A4C3A88F1D7F7C90791E1'), 'GYPSIUM', 'Gypsum is a soft sulfate mineral composed of calcium sulfate dihydrate. It is commonly used in the construction industry for producing plaster, plasterboard, and cement. Gypsum is also used in agriculture as a soil conditioner and fertilizer.', 1, 13),
                                                                                                                 (uuid_to_bin('B29E8FAF294A4C8E9B5F827F2B675E31'), 'CEMENT', 'Cement is a binder substance used in construction that sets, hardens, and adheres to other materials to bind them together. It is a key ingredient in concrete, mortar, and stucco. Portland cement, made from limestone and clay, is the most common type.', 3, 95),
                                                                                                                 (uuid_to_bin('93BAEF651A8F4E7FAD1B1D7A8C1245D8'), 'IRONORE', 'Iron ore is a naturally occurring mineral from which iron is extracted. It is a crucial raw material in the production of steel, which is used extensively in construction, manufacturing, and transportation industries. Common types of iron ore include hematite and magnetite.', 5, 110),
                                                                                                                 (uuid_to_bin('A3D58F4B5E8D4A7F9D2B9F8C4D812C3A'), 'PETCOKE', 'Petcoke is a carbon-rich solid material derived from oil refining. It is used as a fuel in power generation, cement kilns, and other industrial processes due to its high calorific value. Petcoke is also used in the production of electrodes for the aluminium and steel industries.', 10, 210),

                                                                                                                 (uuid_to_bin('D58B4A3C1F7A48399A2B7F1D3C1254E7'), 'SLAG', 'Slag is a byproduct of the smelting process used to produce metals from their ores. It is used in construction as an aggregate in concrete, road construction, and as a raw material in cement production. Slag helps improve the durability and strength of concrete.', 7, 160);

-- Insert seller (Company 1)
INSERT INTO warehousing.seller (selleruuid, company_name)
VALUES (uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), 'Company 1');

-- Insert warehouses for each raw material (after raw_material records exist)
-- Warehouse for Gypsum
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, current_stock, selleruuid, raw_material)
VALUES (uuid_to_bin('E48D5A0E1B294F5A99CC3BD8F5B4A921'), 200, 0, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('E7F55B3A1C8A4C3A88F1D7F7C90791E1'));

-- Warehouse for Cement
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, current_stock, selleruuid, raw_material)
VALUES (uuid_to_bin('2F5A8D2B3F2646A49A1D2E8C5D3B421B'), 200, 0, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('B29E8FAF294A4C8E9B5F827F2B675E31'));

-- Warehouse for Iron Ore
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, current_stock, selleruuid, raw_material)
VALUES (uuid_to_bin('3D8A9E9D3F5648C49B7A2E7D4F1C2B3A'), 200, 0, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('93BAEF651A8F4E7FAD1B1D7A8C1245D8'));

-- Warehouse for Petcoke
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, current_stock, selleruuid, raw_material)
VALUES (uuid_to_bin('A1B5D3F62E4F4A1A8A7D2F3B9C1D5A1E'), 200, 0, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('A3D58F4B5E8D4A7F9D2B9F8C4D812C3A'));

-- Warehouse for Slag
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, current_stock, selleruuid, raw_material)
VALUES (uuid_to_bin('4F7C2A5B8D9F4B7F8A6D1F9E2C3B5D1A'), 200, 0, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('D58B4A3C1F7A48399A2B7F1D3C1254E7'));

INSERT INTO warehousing.warehouse_activity (uuid, warehouse_action, amount, warehouse, pit)
VALUES (
           'b239f3d4-1c24-4a78-8dd3-3bb21f78e203',  -- UUID for seller
           'SAVED',                                  -- Warehouse action
           20,                                       -- Amount
           'b239f3d4-1c24-4a78-8dd3-3bb21f78e203',  -- Warehouse UUID (same as seller)
           NOW()                                     -- Current timestamp
       );
