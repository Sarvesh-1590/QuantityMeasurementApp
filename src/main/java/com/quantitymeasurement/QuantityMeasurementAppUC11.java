package com.quantitymeasurement;

/**
 * UC11: Volume Measurement Equality, Conversion, and Addition
 * 
 * Demonstration class showing volume category integration.
 */
public class QuantityMeasurementAppUC11 {
    public static void main(String[] args) {
        Quantity<VolumeUnit> l1 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> ml1000 = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> gal1 = new Quantity<>(1.0, VolumeUnit.GALLON);

        System.out.println("1 Litre equals 1000 Millilitres: " + l1.equals(ml1000));
        System.out.println("1 Gallon in Litres: " + gal1.convertTo(VolumeUnit.LITRE));
        System.out.println("1 Litre + 1 Gallon (Target MILLILITRE): " + l1.add(gal1, VolumeUnit.MILLILITRE));
        
        System.out.println("1 Litre equals 1 kg (Weight): " + l1.equals(new Quantity<>(1.0, WeightUnit.KILOGRAM)));
    }
}
