package be.kdg.prog6.boundedcontextB.domain;

public enum RawMaterialTypes {
    GYPSIUM("Gypsum is a soft sulfate mineral composed of calcium sulfate dihydrate.\n" +
            "It is commonly used in the construction industry for producing plaster, plasterboard,\n" +
            "and cement. Gypsum is also used in agriculture as a soil conditioner and fertilizer.", 1, 13),
    CEMENT("Cement is a binder substance used in construction that sets, hardens,\n" +
            "and adheres to other materials to bind them together. It is a key ingredient in\n" +
            "concrete, mortar, and stucco. Portland cement, made from limestone and clay, is\n" +
            "the most common type", 3, 95),
    IRONORE("Iron ore is a naturally occurring mineral from which iron is extracted. It\n" +
            "is a crucial raw material in the production of steel, which is used extensively in\n" +
            "construction, manufacturing, and transportation industries. Common types of iron\n" +
            "ore include hematite and magnetite.", 5, 110),
    PETCOKE("Petcoke is a carbon-rich solid material derived from oil refining. It is\n" +
            "used as a fuel in power generation, cement kilns, and other industrial processes due\n" +
            "to its high calorific value. Petcoke is also used in the production of electrodes for the\n" +
            "aluminium and steel industries", 10, 210),
    SLAG("Slag is a byproduct of the smelting process used to produce metals\n" +
            "from their ores. It is used in construction as an aggregate in concrete, road\n" +
            "construction, and as a raw material in cement production. Slag helps improve the\n" +
            "durability and strength of concrete.", 7, 160);

    RawMaterialTypes(String description, int storagePricePerDay, int pricePerTon) {
    }
}
