package com.nicoletfear.lib.unit;

import static com.nicoletfear.lib.unit.TestUnit.Tests1;
import static com.nicoletfear.lib.unit.TestUnit.Tests2;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.nicoletfear.lib.ToleranceConstants;
import org.junit.jupiter.api.Test;

class UnitTest {
    @Test
    void from() {
        assertEquals(1.0, Tests2.from(5.0, Tests1), ToleranceConstants.EPSILON);
        assertEquals(25.0, Tests1.from(5.0, Tests2), ToleranceConstants.EPSILON);
    }

    @Test
    void raw() {
        assertEquals(5.0, Tests1.raw(5.0), ToleranceConstants.EPSILON);
        assertEquals(12.0, Tests2.raw(12.0), ToleranceConstants.EPSILON);
    }
}
