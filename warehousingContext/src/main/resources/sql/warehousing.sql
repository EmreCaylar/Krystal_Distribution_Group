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


INSERT INTO waterside.purchase_order (pick_up_date_time, buyer, id, seller_id) VALUES ('2025-08-21 14:30:00.000000', 0x35D3F8EBC5BE4E4F92CDF7C917F9330A, 0x3E4D87CD423A4C15BA5BD1480ED25345, 0xB239F3D41C244A788DD33BB21F78E203);
INSERT INTO waterside.purchase_order (pick_up_date_time, buyer, id, seller_id) VALUES ('2025-08-21 14:30:00.000000', 0x35D3F8EBC5BE4E4F92CDF7C917F9330A, 0x88226DC387C34739B717A802DD787170, 0xB239F3D41C244A788DD33BB21F78E203);
INSERT INTO waterside.purchase_order (pick_up_date_time, buyer, id, seller_id) VALUES ('2025-08-21 14:30:00.000000', 0x35D3F8EBC5BE4E4F92CDF7C917F9330A, 0xD78A8A64FCFE4CA9B57C384F931D3D4F, 0xB239F3D41C244A788DD33BB21F78E203);

INSERT INTO waterside.material_line (amount, price_per_tonn, id, purchase_order_id, material) VALUES (2, 2.5, 0x15D9BD7301954C2A98EC01F787AFAB4C, 0x3E4D87CD423A4C15BA5BD1480ED25345, 'GYPSIUM');
INSERT INTO waterside.material_line (amount, price_per_tonn, id, purchase_order_id, material) VALUES (5, 12.5, 0x61873935A6E74053A2634450CD4B1A9C, 0x88226DC387C34739B717A802DD787170, 'CEMENT');
INSERT INTO waterside.material_line (amount, price_per_tonn, id, purchase_order_id, material) VALUES (2, 2.5, 0x6404C0F2670945D08FA5FB06F070DE1F, 0x88226DC387C34739B717A802DD787170, 'GYPSIUM');
INSERT INTO waterside.material_line (amount, price_per_tonn, id, purchase_order_id, material) VALUES (5, 12.5, 0x6C5B50380D204EA0A03CE48575C9BDAB, 0x3E4D87CD423A4C15BA5BD1480ED25345, 'CEMENT');
INSERT INTO waterside.material_line (amount, price_per_tonn, id, purchase_order_id, material) VALUES (5, 12.5, 0xDD3DEDEBD2B64F3BB096959569B4F374, 0xD78A8A64FCFE4CA9B57C384F931D3D4F, 'CEMENT');
INSERT INTO waterside.material_line (amount, price_per_tonn, id, purchase_order_id, material) VALUES (2, 2.5, 0xDF5538AB5F04470381789D3AEE47EA90, 0xD78A8A64FCFE4CA9B57C384F931D3D4F, 'GYPSIUM');


INSERT INTO waterside.shipping_order (bunkering_operation, inspection_operation, status, actual_time_of_arrival, actual_time_of_departure, expected_time_of_arrival, expected_time_of_departure, signature_date_time, purchase_order_id, shipping_order_id, vessel_id, inspector_signature) VALUES (true, true, 2, '2025-08-21 18:18:20.706464', null, '2025-08-21 14:30:00.000000', '2025-08-21 20:18:20.706464', '2025-08-21 18:19:45.759305', 0x3E4D87CD423A4C15BA5BD1480ED25345, 0x6D97A35404CE4B53AACCB1EF9766EA33, 0xB73A7A6307F64A509BD8718D51E7C415, 'signed');
INSERT INTO waterside.shipping_order (bunkering_operation, inspection_operation, status, actual_time_of_arrival, actual_time_of_departure, expected_time_of_arrival, expected_time_of_departure, signature_date_time, purchase_order_id, shipping_order_id, vessel_id, inspector_signature) VALUES (true, true, 4, '2025-08-21 17:43:16.390457', '2025-08-21 18:10:50.960136', '2025-08-21 14:30:00.000000', '2025-08-21 19:43:16.390457', '2025-08-21 17:43:24.275758', 0x88226DC387C34739B717A802DD787170, 0xB2187FC6A1024FDF9C16D812055E24BB, 0xB73A7A6307F64A509BD8718D51E7C415, 'signed');

INSERT INTO landside.truck (gross_weight, is_completed, net_weight, truck_id, license_plate) VALUES (60, false, 10, 0x63BD8A24D2BE42D197ED908438F31D09, 'ABC12345');
INSERT INTO landside.truck (gross_weight, is_completed, net_weight, truck_id, license_plate) VALUES (60, false, 10, 0x6B18656DEBCB402FB76CFE1F28745C36, 'ABC1234');
INSERT INTO landside.truck (gross_weight, is_completed, net_weight, truck_id, license_plate) VALUES (60, true, 10, 0xB957255CCE3C46F08CDA4E17B2C5ABE0, 'ABC123');

INSERT INTO landside.payload_delivery_ticket (weight, time_of_delivery, pdtid, warehouse_id, material) VALUES (10, '2025-08-21 18:53:53.103846', 0x09FBE1BB92324042BA25D1C65F443E1F, 0x2F5A8D2B3F2646A49A1D2E8C5D3B421B, 'cement');

INSERT INTO landside.appointment (amount_to_be_delivered, is_completed, is_on_site, net_weight_delivered, truck_weight_on_arrival, weight_on_departure, actual_arrival_time, date_time, departure_time, designated_warehouse, pdtid, truck_licenseplate, appointment, material, status) VALUES (50, false, true, 0, 60, 0, '2025-08-21 18:54:16.727562', '2025-08-21 12:00:00.000000', null, 0x2F5A8D2B3F2646A49A1D2E8C5D3B421B, null, 0x6B18656DEBCB402FB76CFE1F28745C36, '9a8e4228-5a97-426e-a08a-17290d46246a', 'cement', 'CONFIRMED');
INSERT INTO landside.appointment (amount_to_be_delivered, is_completed, is_on_site, net_weight_delivered, truck_weight_on_arrival, weight_on_departure, actual_arrival_time, date_time, departure_time, designated_warehouse, pdtid, truck_licenseplate, appointment, material, status) VALUES (50, true, false, 50, 60, 10, '2025-08-21 18:53:45.717814', '2025-08-21 12:00:00.000000', '2025-08-21 18:53:56.236497', 0x2F5A8D2B3F2646A49A1D2E8C5D3B421B, 0x09FBE1BB92324042BA25D1C65F443E1F, 0xB957255CCE3C46F08CDA4E17B2C5ABE0, 'b5056694-1fdf-4f35-bffe-47b563b8417d', 'cement', 'CONFIRMED');
INSERT INTO landside.appointment (amount_to_be_delivered, is_completed, is_on_site, net_weight_delivered, truck_weight_on_arrival, weight_on_departure, actual_arrival_time, date_time, departure_time, designated_warehouse, pdtid, truck_licenseplate, appointment, material, status) VALUES (50, false, false, 0, 0, 0, null, '2025-08-21 12:00:00.000000', null, 0x2F5A8D2B3F2646A49A1D2E8C5D3B421B, null, 0x63BD8A24D2BE42D197ED908438F31D09, 'db602db5-ba3a-49f9-9f41-78f277a52b9c', 'cement', 'CONFIRMED');

