package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppUC9Test {

    @Test
    public void testEquality_KilogramToKilogram_SameValue() {
        QuantityWeight w1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        assertTrue(w1.equals(w2));
    }

    @Test
    public void testEquality_KilogramToKilogram_DifferentValue() {
        QuantityWeight w1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(2.0, WeightUnit.KILOGRAM);
        assertFalse(w1.equals(w2));
    }

    @Test
    public void testEquality_KilogramToGram_EquivalentValue() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight gram = new QuantityWeight(1000.0, WeightUnit.GRAM);
        assertTrue(kg.equals(gram));
    }

    @Test
    public void testEquality_GramToKilogram_EquivalentValue() {
        QuantityWeight gram = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        assertTrue(gram.equals(kg));
    }

    @Test
    public void testEquality_KilogramToPound_EquivalentValue() {
        // 1 kg = 2.20462 lbs approx
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight pound = new QuantityWeight(1.0 / 0.453592, WeightUnit.POUND);
        assertTrue(kg.equals(pound));
    }

    @Test
    public void testEquality_WeightVsLength_Incompatible() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityLength length = new QuantityLength(1.0, LengthUnit.FEET);
        assertFalse(weight.equals(length));
    }

    @Test
    public void testEquality_NullComparison() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        assertFalse(weight.equals(null));
    }

    @Test
    public void testEquality_NullUnit() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(1.0, null));
    }

    @Test
    public void testConversion_PoundToKilogram() {
        QuantityWeight pound = new QuantityWeight(2.20462, WeightUnit.POUND);
        QuantityWeight result = pound.convertTo(WeightUnit.KILOGRAM);
        assertEquals(2.20462 * 0.453592, result.getValue(), 1e-6);
    }

    @Test
    public void testConversion_RoundTrip() {
        QuantityWeight kg = new QuantityWeight(1.5, WeightUnit.KILOGRAM);
        QuantityWeight roundTrip = kg.convertTo(WeightUnit.GRAM).convertTo(WeightUnit.KILOGRAM);
        assertEquals(1.5, roundTrip.getValue(), 1e-6);
    }

    @Test
    public void testAddition_CrossUnit_KilogramPlusGram() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight gram = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight result = kg.add(gram);
        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Gram() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight gram = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight result = kg.add(gram, WeightUnit.GRAM);
        assertEquals(2000.0, result.getValue(), 1e-6);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    @Test
    public void testAddition_Commutativity() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight gram = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight r1 = kg.add(gram, WeightUnit.POUND);
        QuantityWeight r2 = gram.add(kg, WeightUnit.POUND);
        assertEquals(r1, r2);
    }
}
