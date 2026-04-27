package com.quantitymeasurement;

/**
 * UC8: Refactoring Unit Enum to Standalone with Conversion Responsibility
 * 
 * Demonstration class for UC8 architecture.
 */
public class QuantityMeasurementAppUC8 {
    public static void main(String[] args) {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("1.0 FEET equals 12.0 INCHES: " + q1.equals(q2));
        System.out.println("1.0 FEET converted to INCHES: " + q1.convertTo(LengthUnit.INCHES));
        System.out.println("1.0 FEET + 12.0 INCHES (Target FEET): " + q1.add(q2, LengthUnit.FEET));
    }
}
