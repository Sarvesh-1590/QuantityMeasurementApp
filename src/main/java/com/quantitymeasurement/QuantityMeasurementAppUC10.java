package com.quantitymeasurement;

/**
 * UC10: Generic Quantity Class with Unit Interface for Multi-Category Support
 * 
 * Demonstration class showing unified handling of different measurement categories.
 */
public class QuantityMeasurementAppUC10 {

    /**
     * Generic demonstration method for equality.
     */
    public static <U extends IMeasurable> void demonstrateEquality(Quantity<U> q1, Quantity<U> q2) {
        System.out.printf("Comparing %s and %s: %b%n", q1, q2, q1.equals(q2));
    }

    /**
     * Generic demonstration method for conversion.
     */
    public static <U extends IMeasurable> void demonstrateConversion(Quantity<U> q, U targetUnit) {
        System.out.printf("Converting %s to %s: %s%n", q, targetUnit.getUnitName(), q.convertTo(targetUnit));
    }

    /**
     * Generic demonstration method for addition.
     */
    public static <U extends IMeasurable> void demonstrateAddition(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        System.out.printf("Adding %s + %s (Target %s): %s%n", q1, q2, targetUnit.getUnitName(), q1.add(q2, targetUnit));
    }

    public static void main(String[] args) {
        // Length Demonstrations
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12.0, LengthUnit.INCHES);
        demonstrateEquality(l1, l2);
        demonstrateConversion(l1, LengthUnit.YARDS);
        demonstrateAddition(l1, l2, LengthUnit.FEET);

        System.out.println("---");

        // Weight Demonstrations
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        demonstrateEquality(w1, w2);
        demonstrateConversion(w1, WeightUnit.POUND);
        demonstrateAddition(w1, w2, WeightUnit.KILOGRAM);
    }
}
