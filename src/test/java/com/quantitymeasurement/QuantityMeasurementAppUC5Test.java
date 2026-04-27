package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppUC5Test {

    @Test
    void testFeetToInches() {
        assertEquals(12.0, QuantityMeasurementAppUC5.convert(1.0, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.INCH), 1e-6);
    }

    @Test
    void testInchesToFeet() {
        assertEquals(2.0, QuantityMeasurementAppUC5.convert(24.0, QuantityMeasurementAppUC5.LengthUnit.INCH, QuantityMeasurementAppUC5.LengthUnit.FEET), 1e-6);
    }

    @Test
    void testYardsToInches() {
        assertEquals(36.0, QuantityMeasurementAppUC5.convert(1.0, QuantityMeasurementAppUC5.LengthUnit.YARD, QuantityMeasurementAppUC5.LengthUnit.INCH), 1e-6);
    }

    @Test
    void testInchesToYards() {
        assertEquals(2.0, QuantityMeasurementAppUC5.convert(72.0, QuantityMeasurementAppUC5.LengthUnit.INCH, QuantityMeasurementAppUC5.LengthUnit.YARD), 1e-6);
    }

    @Test
    void testCentimetersToInches() {
        assertEquals(1.0, QuantityMeasurementAppUC5.convert(2.54, QuantityMeasurementAppUC5.LengthUnit.CENTIMETER, QuantityMeasurementAppUC5.LengthUnit.INCH), 1e-6);
    }

    @Test
    void testFeetToYards() {
        assertEquals(2.0, QuantityMeasurementAppUC5.convert(6.0, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.YARD), 1e-6);
    }

    @Test
    void testRoundTripPreservesValue() {
        double original = 5.123456;
        double converted = QuantityMeasurementAppUC5.convert(original, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.INCH);
        double roundTrip = QuantityMeasurementAppUC5.convert(converted, QuantityMeasurementAppUC5.LengthUnit.INCH, QuantityMeasurementAppUC5.LengthUnit.FEET);
        assertEquals(original, roundTrip, 1e-6);
    }

    @Test
    void testZeroValue() {
        assertEquals(0.0, QuantityMeasurementAppUC5.convert(0.0, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.INCH), 1e-6);
    }

    @Test
    void testNegativeValue() {
        assertEquals(-12.0, QuantityMeasurementAppUC5.convert(-1.0, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.INCH), 1e-6);
    }

    @Test
    void testInvalidUnitNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            QuantityMeasurementAppUC5.convert(1.0, null, QuantityMeasurementAppUC5.LengthUnit.FEET);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            QuantityMeasurementAppUC5.convert(1.0, QuantityMeasurementAppUC5.LengthUnit.FEET, null);
        });
    }

    @Test
    void testInvalidValueNaNThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            QuantityMeasurementAppUC5.convert(Double.NaN, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.INCH);
        });
    }

    @Test
    void testInvalidValueInfiniteThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            QuantityMeasurementAppUC5.convert(Double.POSITIVE_INFINITY, QuantityMeasurementAppUC5.LengthUnit.FEET, QuantityMeasurementAppUC5.LengthUnit.INCH);
        });
    }
}
