package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.quantitymeasurement.QuantityMeasurementAppUC3.Quantity;
import com.quantitymeasurement.QuantityMeasurementAppUC3.LengthUnit;

public class QuantityMeasurementAppUC3Test {

    @Test
    public void testEquality_FeetToFeet_SameValue() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(1.0, LengthUnit.FEET);
        assertTrue(q1.equals(q2), "1.0 feet should be equal to 1.0 feet");
    }

    @Test
    public void testEquality_InchToInch_SameValue() {
        Quantity q1 = new Quantity(1.0, LengthUnit.INCH);
        Quantity q2 = new Quantity(1.0, LengthUnit.INCH);
        assertTrue(q1.equals(q2), "1.0 inch should be equal to 1.0 inch");
    }

    @Test
    public void testEquality_FeetToInch_EquivalentValue() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        assertTrue(q1.equals(q2), "1.0 feet should be equal to 12.0 inches");
    }

    @Test
    public void testEquality_InchToFeet_EquivalentValue() {
        Quantity q1 = new Quantity(12.0, LengthUnit.INCH);
        Quantity q2 = new Quantity(1.0, LengthUnit.FEET);
        assertTrue(q1.equals(q2), "12.0 inches should be equal to 1.0 feet");
    }

    @Test
    public void testEquality_FeetToFeet_DifferentValue() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(2.0, LengthUnit.FEET);
        assertFalse(q1.equals(q2), "1.0 feet should not be equal to 2.0 feet");
    }

    @Test
    public void testEquality_InchToInch_DifferentValue() {
        Quantity q1 = new Quantity(1.0, LengthUnit.INCH);
        Quantity q2 = new Quantity(2.0, LengthUnit.INCH);
        assertFalse(q1.equals(q2), "1.0 inch should not be equal to 2.0 inch");
    }

    @Test
    public void testEquality_NullUnit() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Quantity(1.0, null);
        }, "Should throw exception when unit is null");
    }

    @Test
    public void testEquality_SameReference() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        assertTrue(q1.equals(q1), "Object should be equal to itself");
    }

    @Test
    public void testEquality_NullComparison() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        assertFalse(q1.equals(null), "Object should not be equal to null");
    }
}
