package com.nicoletfear.lib.unit;

public class TestUnit extends Unit<TestUnit> {
    public TestUnit(double inBaseUnits) {
        super(inBaseUnits);
    }

    public TestQuantity of(double quantity) {
        return new TestQuantity(quantity * inBaseUnits);
    }

    public static final TestUnit Tests1 = new TestUnit(1.0);
    public static final TestUnit Tests2 = new TestUnit(5.0);
}
