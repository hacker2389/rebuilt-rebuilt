package com.nicoletfear.lib.unit;

import static com.nicoletfear.lib.unit.TimeUnit.Seconds;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nicoletfear.lib.ToleranceConstants;
import org.junit.jupiter.api.Test;

class TimestampTest {
    @Test
    void comparison() {
        assertTrue(Seconds.timestamp(10.0).after(Seconds.timestamp(9.0)));
        assertFalse(Seconds.timestamp(10.0).before(Seconds.timestamp(9.0)));
        assertTrue(Seconds.timestamp(9.0).before(Seconds.timestamp(10.0)));
        assertFalse(Seconds.timestamp(9.0).after(Seconds.timestamp(10.0)));
        assertFalse(Seconds.timestamp(1.0).after(Seconds.timestamp(1.0)));
        assertFalse(Seconds.timestamp(1.0).before(Seconds.timestamp(1.0)));
    }

    @Test
    void since() {
        assertTrue(Seconds.timestamp(10.0)
                .since(Seconds.timestamp(9.0))
                .equal(Seconds.of(1.0), Seconds.of(ToleranceConstants.EPSILON)));
        assertTrue(Seconds.timestamp(999.0)
                .since(Seconds.timestamp(0.0))
                .equal(Seconds.of(999.0), Seconds.of(ToleranceConstants.EPSILON)));
    }
}
