package com.quantitymeasurement;

/**
 * UC9: Weight Measurement Equality, Conversion, and Addition
 * 
 * Demonstration class for weight category support.
 */
public class QuantityMeasurementAppUC9 {
    public static void main(String[] args) {
        QuantityWeight kg1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight g1000 = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight lb1 = new QuantityWeight(1.0, WeightUnit.POUND);

        System.out.println("1 kg equals 1000 g: " + kg1.equals(g1000));
        System.out.println("1 kg in lbs: " + kg1.convertTo(WeightUnit.POUND));
        System.out.println("1 kg + 1000 g (Target GRAM): " + kg1.add(g1000, WeightUnit.GRAM));
        
        QuantityLength length = new QuantityLength(1.0, LengthUnit.FEET);
        System.out.println("1 kg equals 1 foot: " + kg1.equals(length));
    }
}
