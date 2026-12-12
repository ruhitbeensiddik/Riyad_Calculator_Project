package com.ruhit.calculator;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Local JVM unit tests for calculator result formatting.
 */
public class CalculatorFormatTest {

    @Test
    public void formatResult_removesTrailingDotZeroForWholeNumbers() {
        assertEquals("15", MainActivity.formatResult(10.0 + 5.0));
        assertEquals("20", MainActivity.formatResult(12.5 + 7.5));
        assertEquals("-10", MainActivity.formatResult(-15.0 + 5.0));
        assertEquals("0", MainActivity.formatResult(-0.0));
    }

    @Test
    public void formatResult_preservesCleanDecimals() {
        assertEquals("15.75", MainActivity.formatResult(12.5 + 3.25));
        assertEquals("-15.5", MainActivity.formatResult(10.0 - 25.5));
        assertEquals("0.3", MainActivity.formatResult(0.1 + 0.2));
    }
}
