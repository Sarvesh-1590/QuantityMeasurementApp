package com.quantitymeasurement;

public class QuantityMeasurementAppUC4 {

    public enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.393701 / 12.0);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    public static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Quantity quantity = (Quantity) obj;
            double thisBaseValue = this.value * this.unit.getConversionFactor();
            double otherBaseValue = quantity.value * quantity.unit.getConversionFactor();
            
            // Using precision scaling to avoid double comparison inaccuracies
            return Double.compare(Math.round(thisBaseValue * 1000000.0) / 1000000.0, 
                                  Math.round(otherBaseValue * 1000000.0) / 1000000.0) == 0;
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit.name() + ")";
        }
    }

    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, LengthUnit.YARD);
        Quantity q2 = new Quantity(3.0, LengthUnit.FEET);
        System.out.println("Input: " + q1 + " and " + q2);
        System.out.println("Output: Equal (" + q1.equals(q2) + ")");

        Quantity q3 = new Quantity(1.0, LengthUnit.YARD);
        Quantity q4 = new Quantity(36.0, LengthUnit.INCH);
        System.out.println("Input: " + q3 + " and " + q4);
        System.out.println("Output: Equal (" + q3.equals(q4) + ")");

        Quantity q5 = new Quantity(2.0, LengthUnit.YARD);
        Quantity q6 = new Quantity(2.0, LengthUnit.YARD);
        System.out.println("Input: " + q5 + " and " + q6);
        System.out.println("Output: Equal (" + q5.equals(q6) + ")");

        Quantity q7 = new Quantity(2.0, LengthUnit.CENTIMETER);
        Quantity q8 = new Quantity(2.0, LengthUnit.CENTIMETER);
        System.out.println("Input: " + q7 + " and " + q8);
        System.out.println("Output: Equal (" + q7.equals(q8) + ")");

        Quantity q9 = new Quantity(1.0, LengthUnit.CENTIMETER);
        Quantity q10 = new Quantity(0.393701, LengthUnit.INCH);
        System.out.println("Input: " + q9 + " and " + q10);
        System.out.println("Output: Equal (" + q9.equals(q10) + ")");
    }
}
