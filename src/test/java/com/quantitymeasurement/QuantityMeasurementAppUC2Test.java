package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppUC2Test {

    // Feet Tests (Carried over from UC1)
    @Test
    public void testFeetEquality_SameValue() {
        QuantityMeasurementAppUC2.Feet feet1 = new QuantityMeasurementAppUC2.Feet(1.0);
        QuantityMeasurementAppUC2.Feet feet2 = new QuantityMeasurementAppUC2.Feet(1.0);
        assertTrue(feet1.equals(feet2), "1.0 ft should be equal to 1.0 ft");
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        QuantityMeasurementAppUC2.Feet feet1 = new QuantityMeasurementAppUC2.Feet(1.0);
        QuantityMeasurementAppUC2.Feet feet2 = new QuantityMeasurementAppUC2.Feet(2.0);
        assertFalse(feet1.equals(feet2), "1.0 ft should not be equal to 2.0 ft");
    }

    @Test
    public void testFeetEquality_NullComparison() {
        QuantityMeasurementAppUC2.Feet feet = new QuantityMeasurementAppUC2.Feet(1.0);
        assertFalse(feet.equals(null), "Feet should not be equal to null");
    }

    @Test
    public void testFeetEquality_NonNumericInput() {
        QuantityMeasurementAppUC2.Feet feet = new QuantityMeasurementAppUC2.Feet(1.0);
        assertFalse(feet.equals("1.0"), "Feet should not be equal to a String");
    }

    @Test
    public void testFeetEquality_SameReference() {
        QuantityMeasurementAppUC2.Feet feet = new QuantityMeasurementAppUC2.Feet(1.0);
        assertTrue(feet.equals(feet), "Feet should be equal to itself");
    }

    // Inches Tests
    @Test
    public void testInchesEquality_SameValue() {
        QuantityMeasurementAppUC2.Inches inches1 = new QuantityMeasurementAppUC2.Inches(1.0);
        QuantityMeasurementAppUC2.Inches inches2 = new QuantityMeasurementAppUC2.Inches(1.0);
        assertTrue(inches1.equals(inches2), "1.0 inch should be equal to 1.0 inch");
    }

    @Test
    public void testInchesEquality_DifferentValue() {
        QuantityMeasurementAppUC2.Inches inches1 = new QuantityMeasurementAppUC2.Inches(1.0);
        QuantityMeasurementAppUC2.Inches inches2 = new QuantityMeasurementAppUC2.Inches(2.0);
        assertFalse(inches1.equals(inches2), "1.0 inch should not be equal to 2.0 inch");
    }

    @Test
    public void testInchesEquality_NullComparison() {
        QuantityMeasurementAppUC2.Inches inches = new QuantityMeasurementAppUC2.Inches(1.0);
        assertFalse(inches.equals(null), "Inches should not be equal to null");
    }

    @Test
    public void testInchesEquality_NonNumericInput() {
        QuantityMeasurementAppUC2.Inches inches = new QuantityMeasurementAppUC2.Inches(1.0);
        assertFalse(inches.equals("1.0"), "Inches should not be equal to a String");
    }

    @Test
    public void testInchesEquality_SameReference() {
        QuantityMeasurementAppUC2.Inches inches = new QuantityMeasurementAppUC2.Inches(1.0);
        assertTrue(inches.equals(inches), "Inches should be equal to itself");
    }
}
