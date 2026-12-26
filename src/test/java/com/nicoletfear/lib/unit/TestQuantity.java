package com.nicoletfear.lib.unit;

public class TestQuantity extends Quantity<TestQuantity, TestUnit> {
    TestQuantity(double value) {
        super(value, "test");
    }
}
