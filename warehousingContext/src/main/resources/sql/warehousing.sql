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

INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('E48D5A0E1B294F5A99CC3BD8F5B4A921'), 500, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('E7F55B3A1C8A4C3A88F1D7F7C90791E1'));

-- Warehouse for Cement
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('2F5A8D2B3F2646A49A1D2E8C5D3B421B'), 500, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('B29E8FAF294A4C8E9B5F827F2B675E31'));

-- Warehouse for Iron Ore
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('3D8A9E9D3F5648C49B7A2E7D4F1C2B3A'), 500, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('93BAEF651A8F4E7FAD1B1D7A8C1245D8'));

-- Warehouse for Petcoke
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('A1B5D3F62E4F4A1A8A7D2F3B9C1D5A1E'), 500, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('A3D58F4B5E8D4A7F9D2B9F8C4D812C3A'));

-- Warehouse for Slag
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('4F7C2A5B8D9F4B7F8A6D1F9E2C3B5D1A'), 500, uuid_to_bin('B239F3D41C244A788DD33BB21F78E203'), uuid_to_bin('D58B4A3C1F7A48399A2B7F1D3C1254E7'));

insert into warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
values (50, '2025-08-12 16:44:53.896000', 'b11d9986-345e-409a-9e64-c7dd9fc4a614', '2f5a8d2b-3f26-46a4-9a1d-2e8c5d3b421b', 'SAVED');

insert into warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
values (50, '2025-08-12 16:44:53.896000', 'b11d9986-345e-409a-9e64-c7dd9fc4a624', 'e48d5a0e-1b29-4f5a-99cc-3bd8f5b4a921', 'SAVED');

-- Insert second seller (Company 2)
INSERT INTO warehousing.seller (selleruuid, company_name)
VALUES (uuid_to_bin('5fd233aa-0419-497b-a945-c1b6a311cfd6'), 'Company 2');

-- Insert warehouses for Company 2, same raw materials but almost full (e.g., 90% capacity)
-- Warehouse for Gypsum
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('54465dd3-5648-479b-bfca-9e34bac13ce9'), 500, uuid_to_bin('5fd233aa-0419-497b-a945-c1b6a311cfd6'), uuid_to_bin('E7F55B3A1C8A4C3A88F1D7F7C90791E1'));

-- Warehouse for Cement
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('029f3177-6e35-4e83-a4db-c9182c610105'), 500, uuid_to_bin('5fd233aa-0419-497b-a945-c1b6a311cfd6'), uuid_to_bin('B29E8FAF294A4C8E9B5F827F2B675E31'));

-- Warehouse for Iron Ore
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('30c1aed6-51ae-4bf0-916e-30adbee4f395'), 500, uuid_to_bin('5fd233aa-0419-497b-a945-c1b6a311cfd6'), uuid_to_bin('93BAEF651A8F4E7FAD1B1D7A8C1245D8'));

-- Warehouse for Petcoke
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('40f10c86-4c3b-40aa-8eaf-37e8e11da646'), 500, uuid_to_bin('5fd233aa-0419-497b-a945-c1b6a311cfd6'), uuid_to_bin('A3D58F4B5E8D4A7F9D2B9F8C4D812C3A'));

-- Warehouse for Slag
INSERT INTO warehousing.warehouse (warehouseuuid, capacity_inkt, selleruuid, raw_material)
VALUES (uuid_to_bin('938b0b18-ebbf-42a7-aa9e-21ca9a8f2c89'), 500, uuid_to_bin('5fd233aa-0419-497b-a945-c1b6a311cfd6'), uuid_to_bin('D58B4A3C1F7A48399A2B7F1D3C1254E7'));

-- Insert warehouse activity to simulate almost full (e.g., 450/500 KT)
INSERT INTO warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
VALUES (450, '2025-08-20 12:00:00', 'a1111111-2222-3333-4444-555555555555', '54465dd3-5648-479b-bfca-9e34bac13ce9', 'SAVED');

INSERT INTO warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
VALUES (450, '2025-08-20 12:00:00', 'b1111111-2222-3333-4444-555555555555', '029f3177-6e35-4e83-a4db-c9182c610105', 'SAVED');

INSERT INTO warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
VALUES (450, '2025-08-20 12:00:00', 'c1111111-2222-3333-4444-555555555555', '30c1aed6-51ae-4bf0-916e-30adbee4f395', 'SAVED');

INSERT INTO warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
VALUES (450, '2025-08-20 12:00:00', 'd1111111-2222-3333-4444-555555555555', '40f10c86-4c3b-40aa-8eaf-37e8e11da646', 'SAVED');

INSERT INTO warehousing.warehouse_activity (amount, pit, uuid, warehouse, warehouse_action)
VALUES (505, '2025-08-20 12:00:00', 'e1111111-2222-3333-4444-555555555555', '938b0b18-ebbf-42a7-aa9e-21ca9a8f2c89', 'SAVED');
