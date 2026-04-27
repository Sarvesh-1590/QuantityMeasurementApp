package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppUC10Test {

    @Test
    public void testIMeasurableInterface_LengthUnitImplementation() {
        LengthUnit unit = LengthUnit.FEET;
        assertTrue(unit instanceof IMeasurable);
        assertEquals(1.0, unit.getConversionFactor());
    }

    @Test
    public void testIMeasurableInterface_WeightUnitImplementation() {
        WeightUnit unit = WeightUnit.KILOGRAM;
        assertTrue(unit instanceof IMeasurable);
        assertEquals(1.0, unit.getConversionFactor());
    }

    @Test
    public void testGenericQuantity_LengthOperations_Equality() {
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertTrue(l1.equals(l2));
    }

    @Test
    public void testGenericQuantity_WeightOperations_Equality() {
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertTrue(w1.equals(w2));
    }

    @Test
    public void testCrossCategoryPrevention_LengthVsWeight() {
        Quantity<LengthUnit> length = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        // Note: Generic types will prevent this at compile-time for typed variables,
        // but equals(Object) should handle it at runtime.
        assertFalse(length.equals(weight));
    }

    @Test
    public void testGenericQuantity_Conversion() {
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.YARDS);
        Quantity<LengthUnit> result = l1.convertTo(LengthUnit.FEET);
        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    public void testGenericQuantity_Addition() {
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(500.0, WeightUnit.GRAM);
        Quantity<WeightUnit> result = w1.add(w2, WeightUnit.KILOGRAM);
        assertEquals(1.5, result.getValue(), 1e-6);
    }

    @Test
    public void testScalability_NewUnitEnumIntegration() {
        // Creating a local anonymous or inner enum to simulate a new category
        // In real use, this would be a top-level VolumeUnit enum
        enum VolumeUnit implements IMeasurable {
            LITER(1.0), MILLILITER(0.001);
            private final double factor;
            VolumeUnit(double f) { this.factor = f; }
            @Override public double getConversionFactor() { return factor; }
            @Override public double convertToBaseUnit(double v) { return v * factor; }
            @Override public double convertFromBaseUnit(double b) { return b / factor; }
            @Override public String getUnitName() { return name(); }
        }

        Quantity<VolumeUnit> v1 = new Quantity<>(1.0, VolumeUnit.LITER);
        Quantity<VolumeUnit> v2 = new Quantity<>(1000.0, VolumeUnit.MILLILITER);
        assertTrue(v1.equals(v2));
    }
}
