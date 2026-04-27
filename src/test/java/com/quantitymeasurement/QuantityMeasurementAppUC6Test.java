package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppUC6Test {

    @Test
    void testAddition_SameUnit_Feet() {
        QuantityMeasurementAppUC6.Quantity q1 = new QuantityMeasurementAppUC6.Quantity(1.0, QuantityMeasurementAppUC6.LengthUnit.FEET);
        QuantityMeasurementAppUC6.Quantity q2 = new QuantityMeasurementAppUC6.Quantity(2.0, QuantityMeasurementAppUC6.LengthUnit.FEET);
        QuantityMeasurementAppUC6.Quantity result = q1.add(q2);
        assertEquals(3.0, result.getValue(), 1e-6);
        assertEquals(QuantityMeasurementAppUC6.LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_FeetAndInches() {
        QuantityMeasurementAppUC6.Quantity q1 = new QuantityMeasurementAppUC6.Quantity(1.0, QuantityMeasurementAppUC6.LengthUnit.FEET);
        QuantityMeasurementAppUC6.Quantity q2 = new QuantityMeasurementAppUC6.Quantity(12.0, QuantityMeasurementAppUC6.LengthUnit.INCH);
        QuantityMeasurementAppUC6.Quantity result = q1.add(q2);
        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals(QuantityMeasurementAppUC6.LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_StaticMethod() {
        QuantityMeasurementAppUC6.Quantity result = QuantityMeasurementAppUC6.add(1.0, QuantityMeasurementAppUC6.LengthUnit.YARD,
                3.0, QuantityMeasurementAppUC6.LengthUnit.FEET);
        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals(QuantityMeasurementAppUC6.LengthUnit.YARD, result.getUnit());
    }

    @Test
    void testAddition_Commutative() {
        QuantityMeasurementAppUC6.Quantity a = new QuantityMeasurementAppUC6.Quantity(1.0, QuantityMeasurementAppUC6.LengthUnit.FEET);
        QuantityMeasurementAppUC6.Quantity b = new QuantityMeasurementAppUC6.Quantity(12.0, QuantityMeasurementAppUC6.LengthUnit.INCH);
        QuantityMeasurementAppUC6.Quantity r1 = a.add(b);
        QuantityMeasurementAppUC6.Quantity r2 = b.add(a);
        // Result unit will be of first operand, so compare values after converting
        double r2Converted = QuantityMeasurementAppUC6.convert(r2.getValue(), r2.getUnit(), r1.getUnit());
        assertEquals(r1.getValue(), r2Converted, 1e-6);
    }

    @Test
    void testAddition_NullOperand() {
        QuantityMeasurementAppUC6.Quantity q = new QuantityMeasurementAppUC6.Quantity(1.0, QuantityMeasurementAppUC6.LengthUnit.FEET);
        assertThrows(IllegalArgumentException.class, () -> q.add(null));
    }
}
