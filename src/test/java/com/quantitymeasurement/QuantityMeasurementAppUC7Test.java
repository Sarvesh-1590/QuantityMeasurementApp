package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.quantitymeasurement.QuantityMeasurementAppUC7.Quantity;
import com.quantitymeasurement.QuantityMeasurementAppUC7.LengthUnit;

public class QuantityMeasurementAppUC7Test {

    @Test
    public void testAddition_ExplicitTargetUnit_Feet() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        Quantity result = q1.add(q2, LengthUnit.FEET);
        assertEquals(new Quantity(2.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Inches() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        Quantity result = q1.add(q2, LengthUnit.INCH);
        assertEquals(new Quantity(24.0, LengthUnit.INCH), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Yards() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        Quantity result = q1.add(q2, LengthUnit.YARD);
        // 2 feet = 0.6666... yards
        assertTrue(Math.abs(0.667 - result.getValue()) < 0.01);
        assertEquals(LengthUnit.YARD, result.getUnit());
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Centimeters() {
        Quantity q1 = new Quantity(1.0, LengthUnit.INCH);
        Quantity q2 = new Quantity(1.0, LengthUnit.INCH);
        Quantity result = q1.add(q2, LengthUnit.CENTIMETER);
        // 2 inches = 2 / 0.393701 cm = 5.08... cm
        assertTrue(Math.abs(5.08 - result.getValue()) < 0.01);
        assertEquals(LengthUnit.CENTIMETER, result.getUnit());
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {
        Quantity q1 = new Quantity(2.0, LengthUnit.YARD);
        Quantity q2 = new Quantity(3.0, LengthUnit.FEET);
        Quantity result = q1.add(q2, LengthUnit.YARD);
        assertEquals(new Quantity(3.0, LengthUnit.YARD), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {
        Quantity q1 = new Quantity(2.0, LengthUnit.YARD);
        Quantity q2 = new Quantity(3.0, LengthUnit.FEET);
        Quantity result = q1.add(q2, LengthUnit.FEET);
        assertEquals(new Quantity(9.0, LengthUnit.FEET), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Commutativity() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        Quantity r1 = q1.add(q2, LengthUnit.YARD);
        Quantity r2 = q2.add(q1, LengthUnit.YARD);
        assertEquals(r1, r2);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_WithZero() {
        Quantity q1 = new Quantity(5.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(0.0, LengthUnit.INCH);
        Quantity result = q1.add(q2, LengthUnit.YARD);
        assertTrue(Math.abs(1.667 - result.getValue()) < 0.01);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_NegativeValues() {
        Quantity q1 = new Quantity(5.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(-2.0, LengthUnit.FEET);
        Quantity result = q1.add(q2, LengthUnit.INCH);
        assertEquals(new Quantity(36.0, LengthUnit.INCH), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_NullTargetUnit() {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        assertThrows(IllegalArgumentException.class, () -> q1.add(q2, null));
    }

    @Test
    public void testAddition_ExplicitTargetUnit_LargeToSmallScale() {
        Quantity q1 = new Quantity(1000.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(500.0, LengthUnit.FEET);
        Quantity result = q1.add(q2, LengthUnit.INCH);
        assertEquals(new Quantity(18000.0, LengthUnit.INCH), result);
    }
}
