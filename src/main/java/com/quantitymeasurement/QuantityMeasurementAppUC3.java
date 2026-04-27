package com.quantitymeasurement;

public class QuantityMeasurementAppUC3 {

    public enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0);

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
            
            // Using a small epsilon or rounding to 4 decimal places for floating-point accuracy
            return Double.compare(Math.round(thisBaseValue * 10000.0) / 10000.0, 
                                  Math.round(otherBaseValue * 10000.0) / 10000.0) == 0;
        }

        @Override
        public String toString() {
            // Converts FEET to "feet", INCH to "inch" just for output matching the example
            String unitStr = unit == LengthUnit.FEET ? "feet" : "inches";
            if (unit == LengthUnit.INCH && value == 1.0) unitStr = "inch";
            return "Quantity(" + value + ", \"" + unitStr + "\")";
        }
    }

    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        System.out.println("Input: " + q1 + " and " + q2);
        System.out.println("Output: Equal (" + q1.equals(q2) + ")");

        Quantity q3 = new Quantity(1.0, LengthUnit.INCH);
        Quantity q4 = new Quantity(1.0, LengthUnit.INCH);
        System.out.println("Input: " + q3 + " and " + q4);
        System.out.println("Output: Equal (" + q3.equals(q4) + ")");
    }
}
