package com.nicoletfear.lib.unit;

import static com.nicoletfear.lib.unit.TestUnit.Tests1;
import static com.nicoletfear.lib.unit.TestUnit.Tests2;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nicoletfear.lib.ToleranceConstants;
import org.junit.jupiter.api.Test;

class QuantityTest {
    @Test
    void comparison() {
        assertTrue(Tests2.of(1.0).greaterThan(Tests1.of(1.0)));
        assertFalse(Tests2.of(1.0).lessThan(Tests1.of(1.0)));
        assertTrue(Tests1.of(1.0).lessThan(Tests2.of(1.0)));
        assertFalse(Tests1.of(1.0).greaterThan(Tests2.of(1.0)));
        assertFalse(Tests1.of(1.0).greaterThan(Tests1.of(1.0)));
        assertFalse(Tests1.of(1.0).lessThan(Tests1.of(1.0)));
        assertTrue(Tests1.of(5.0).equal(Tests1.of(5.0), Tests1.of(ToleranceConstants.EPSILON)));
        assertFalse(Tests1.of(5.0).notEqual(Tests1.of(5.0), Tests1.of(ToleranceConstants.EPSILON)));
        assertTrue(Tests1.of(1.0).equal(Tests1.of(1.4), Tests1.of(0.5)));
        assertFalse(Tests1.of(1.0).notEqual(Tests1.of(1.4), Tests1.of(0.5)));
        assertTrue(Tests1.of(5.0).notEqual(Tests1.of(5.1), Tests1.of(ToleranceConstants.EPSILON)));
        assertFalse(Tests1.of(5.0).equal(Tests1.of(5.1), Tests1.of(ToleranceConstants.EPSILON)));
        assertTrue(Tests1.of(1.0).notEqual(Tests1.of(1.6), Tests1.of(0.5)));
        assertFalse(Tests1.of(1.0).equal(Tests1.of(1.6), Tests1.of(0.5)));
        assertTrue(Tests1.of(5.0).equal(Tests1.of(5.5), Tests1.of(0.5)));
        assertFalse(Tests1.of(5.0).notEqual(Tests1.of(5.5), Tests1.of(0.5)));
    }

    @Test
    void in() {
        assertEquals(5.0, Tests2.of(1.0).in(Tests1), ToleranceConstants.EPSILON);
        assertEquals(0.1, Tests1.of(0.5).in(Tests2), ToleranceConstants.EPSILON);
    }
}
