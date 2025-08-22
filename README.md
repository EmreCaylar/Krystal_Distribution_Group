# Krystal Distribution Group - Backend

Short readme on how to run the application

## Landside Domain

The **Landside** module manages deliveries arriving at a facility, focusing on **delivery appointments**, **trucks**, and tracking the materials delivered. It follows **hexagonal architecture principles**, keeping domain logic independent from infrastructure concerns.

### Core Entities

#### DeliveryAppointment
Represents a scheduled delivery of materials to a warehouse. Tracks both planned and actual delivery details.

**Key Attributes:**
- `appointmentId`: Unique identifier for the appointment.
- `truck`: The truck responsible for the delivery.
- `amountToBeDelivered` & `materialToBeDelivered`: Expected quantity and type of material.
- `appointmentTime`: Scheduled delivery time.
- `actualArrivalTime` & `departureTime`: Real arrival and departure times.
- `truckWeightOnArrival` & `truckWeightOnDeparture`: Weight measurements for logistics.
- `netWeightDelivered`: Amount of material successfully delivered.
- `completed` & `isOnSite`: Delivery progress and on-site status.
- `designatedWarehouse`: Target warehouse for delivery.
- `appointmentStatus`: Lifecycle state (`PENDING`, `CONFIRMED`, `REJECTED`).
- `payloadDeliveryTicket`: Links to the corresponding delivery ticket.

#### PayloadDeliveryTicket (PDT)
Generated for every completed delivery as proof of delivery.

**Key Attributes:**
- `PDTId`: Unique identifier.
- `material`: Material delivered.
- `timeOfDelivery`: Timestamp of delivery.
- `warehouseId`: Warehouse receiving the delivery.
- `amount`: Actual quantity delivered.

#### Truck
Represents the truck performing the delivery.

**Key Attributes:**
- `id` & `licensePlate`: Identification details.
- `grossWeight` & `netWeight`: Weight measurements.
- `isCompleted`: Indicates if the truck's delivery process is finished.

#### AppointmentStatus
Enumeration representing the lifecycle of a delivery appointment:
- `PENDING`: Created but not yet confirmed.
- `CONFIRMED`: Approved and scheduled.
- `REJECTED`: Declined or cancelled.

### Relationships
- A `DeliveryAppointment` **always involves a Truck** and optionally a `PayloadDeliveryTicket` once completed.
- `AppointmentStatus` tracks whether a delivery is scheduled, confirmed, or rejected.
- The domain is **self-contained**, enabling delivery management without leaking infrastructure concerns.

## Warehousing Domain

The **Warehousing** module manages raw materials stored in warehouses, tracking inventory, sellers, and warehouse activities. It ensures proper record-keeping for storage, sales, and other operations.

### Core Entities

#### RawMaterials
Represents a type of raw material stored in the warehouse.

**Key Attributes:**
- `id`: Unique identifier.
- `name`: Name of the material.
- `description`: Optional description.
- `storagePricePerDay`: Cost of storing one unit per day.
- `pricePerTon`: Selling price per ton.

#### Seller
Represents a supplier of raw materials.

**Key Attributes:**
- `sellerUUID`: Unique identifier for the seller.
- `name`: Seller's name.

The `SellerUUID` is a **value object** ensuring consistent handling of seller IDs.

#### Warehouse
Represents a physical warehouse storing raw materials.

**Key Attributes:**
- `warehouseId`: Unique identifier for the warehouse.
- `capacityInKT`: Maximum storage capacity in kilotons.
- `activityWindow`: Tracks warehouse operations over time.
- `rawMaterials`: Type of raw materials stored.
- `sellerId`: Associated seller of the materials.

#### WarehouseActivity
Represents an action performed in the warehouse at a specific time.

**Attributes:**
- `action`: Type of action (`SAVED`, `SOLD`, `SNAPSHOT`).
- `amount`: Quantity affected.
- `dateTime`: Timestamp of the activity.

#### ActivityWindow
Keeps a chronological list of all warehouse activities for auditing and reporting purposes.

**Attributes:**
- `activities`: List of `WarehouseActivity` objects.

### Relationships
- Each `Warehouse` stores one type of `RawMaterials` and is associated with a `Seller`.
- All operations on the warehouse (saving, selling, snapshots) are recorded as `WarehouseActivity` in the `ActivityWindow`.
- `WarehouseAction` enum captures the type of operation performed.

## Waterside Domain

The **Waterside** module manages material shipments, purchase orders, and vessel operations at the port. It tracks the lifecycle of shipping orders, inspections, and deliveries to ensure efficient maritime logistics.

### Core Entities

#### EnterpriseNumber
Represents a unique identifier for a buyer or enterprise involved in a purchase order.

**Attributes:**
- `id`: UUID identifying the enterprise.

#### MaterialLine
Represents a single material and its details within a purchase order.

**Attributes:**
- `material`: Name of the material.
- `amountInTons`: Quantity in tons.
- `pricePerTonn`: Price per ton.

#### PurchaseOrder
Represents an order placed by a buyer to a seller for one or more materials.

**Key Attributes:**
- `id`: Unique identifier for the purchase order.
- `buyer`: Enterprise placing the order (`EnterpriseNumber`).
- `materials`: List of `MaterialLine` items.
- `pickUpDateTime`: Scheduled pickup date and time.
- `sellerId`: Seller fulfilling the order.

#### ShippingOrder
Represents the logistics and operational details of a shipment to fulfill a purchase order.

**Key Attributes:**
- `shippingOrderId`: Unique identifier for the shipping order.
- `vessel`: Vessel assigned for the shipment.
- `purchaseOrder`: Associated purchase order.
- `status`: Lifecycle state of the shipping order (`ShippingOrderStatus`).
- `inspectionOperation` & `bunkeringOperation`: Flags indicating whether inspection or bunkering operations are required.
- `expectedTimeOfArrival` & `actualTimeOfArrival`: Estimated and real arrival times.
- `expectedTimeOfDeparture` & `actualTimeOfDeparture`: Estimated and real departure times.
- `inspectorSignature` & `signatureDateTime`: Proof of inspection and approval.

#### ShippingOrderStatus
Enumeration representing the lifecycle of a shipping order:
- `ARRIVED`: Vessel has arrived at port.
- `BUNKERING_AND_INSPECTION`: Vessel undergoing inspection and bunkering.
- `READY_FOR_LOADING`: Vessel ready to load materials.
- `READY_FOR_DEPARTURE`: Loading complete, ready to depart.
- `DEPARTED`: Vessel has departed.
- `ISSUE_DURING_LOADING`: Problems occurred during loading.

### Relationships
- Each `PurchaseOrder` can contain multiple `MaterialLine` items and is associated with a `buyer` and a `seller`.
- A `ShippingOrder` tracks the operational status and timeline of fulfilling a `PurchaseOrder`.
- Operations such as inspection, bunkering, and loading are logged through the `ShippingOrder` status and timestamps.

## Invoicing Domain

The **Invoicing** module handles billing for materials delivered, storage fees, and purchase orders. It ensures accurate calculation of charges, tracks payment status, and maintains detailed records of line items and associated purchase orders.

### Core Entities

#### Invoice
Represents a billing document issued by a seller to a buyer for delivered materials and associated storage.

**Key Attributes:**
- `id`: Unique identifier for the invoice.
- `startDate` & `endDate`: Billing period covered by the invoice.
- `isPaid`: Payment status.
- `lineItems`: Set of `LineItem` objects detailing individual charges.
- `purchaseOrderLines`: Set of `PurchaseOrderLine` objects included in the invoice.
- `sellerId`: Seller issuing the invoice.

#### LineItem
Represents a single charge on an invoice.

**Attributes:**
- `uuid`: Unique identifier for the line item.
- `materialName`: Name of the material being billed.
- `amountInTons`: Quantity delivered.
- `dateOfArrival`: Arrival date of the material.
- `daysOfStorage`: Number of days the material was stored.
- `charge`: Calculated charge for the line item.
- `activeForStorage`: Indicates whether storage fees are active.
- `endDate`: Optional end date for the charge.

#### PurchaseOrderLine
Represents a purchase order included in the invoice.

**Attributes:**
- `id`: Unique identifier.
- `sellerId`: Seller associated with the purchase order.
- `buyer`: Buyer of the materials.
- `totalPrice`: Total price of the order.
- `date`: Date of the order.
- `purchaseId`: Associated purchase order ID.
- `totalCommission`: Any commission applied to the order.

### Relationships
- An `Invoice` aggregates multiple `LineItem`s and `PurchaseOrderLine`s to provide a complete billing record.
- Each `LineItem` corresponds to a specific material delivery and may include storage fees.
- `PurchaseOrderLine` links invoicing to the underlying purchase orders, allowing traceability of charges back to the sales process.


<hr>
*Some documentation content was generated with the help of AI tools.*
