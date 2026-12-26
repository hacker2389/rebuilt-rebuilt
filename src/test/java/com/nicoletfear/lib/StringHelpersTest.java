package com.nicoletfear.lib;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StringHelpersTest {
    @Test
    void camelCaseToWords() {
        assertEquals("Drive Motor", StringHelpers.camelCaseToWords("driveMotor"));
        assertEquals("Already Pascal", StringHelpers.camelCaseToWords("alreadyPascal"));
        assertEquals("Url 2 Path", StringHelpers.camelCaseToWords("url2Path"));
        assertEquals("X", StringHelpers.camelCaseToWords("x"));
        assertEquals("", StringHelpers.camelCaseToWords(""));
    }

    @Test
    void pascalCaseToWords() {
        assertEquals("HTTP Server", StringHelpers.pascalCaseToWords("HTTPServer"));
        assertEquals("CAN Range 2", StringHelpers.pascalCaseToWords("CANRange2"));
        assertEquals("Already Pascal", StringHelpers.pascalCaseToWords("AlreadyPascal"));
        assertEquals("X 1 Y 2", StringHelpers.pascalCaseToWords("X1Y2"));
        assertEquals("ABC", StringHelpers.pascalCaseToWords("ABC"));
        assertEquals("A", StringHelpers.pascalCaseToWords("A"));
        assertEquals("", StringHelpers.pascalCaseToWords(""));
    }

    @Test
    void screamingSnakeCaseToWords() {
        assertEquals("Front Left", StringHelpers.screamingSnakeCaseToWords("FRONT_LEFT"));
        assertEquals("Back Right", StringHelpers.screamingSnakeCaseToWords("BACK_RIGHT"));
        assertEquals("Multi Word Name", StringHelpers.screamingSnakeCaseToWords("MULTI_WORD_NAME"));
        assertEquals("Hello World", StringHelpers.screamingSnakeCaseToWords("hello_world"));
        assertEquals("Front", StringHelpers.screamingSnakeCaseToWords("FRONT"));
        assertEquals("", StringHelpers.screamingSnakeCaseToWords(""));
    }
}
