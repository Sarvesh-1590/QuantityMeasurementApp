package com.quantitymeasurement;

import java.util.Objects;

/**
 * UC7: Addition with Target Unit Specification
 *
 * Extends UC6 by allowing the caller to explicitly specify any supported unit 
 * as the target unit for the addition result.
 */
public class QuantityMeasurementAppUC7 {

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
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be a finite number");
            }
            this.value = value;
            this.unit = unit;
        }

        public double getValue() {
            return value;
        }

        public LengthUnit getUnit() {
            return unit;
        }

        /**
         * UC6 logic: Adds another Quantity and returns result in this unit.
         */
        public Quantity add(Quantity other) {
            return add(other, this.unit);
        }

        /**
         * UC7 logic: Adds another Quantity and returns result in specified target unit.
         */
        public Quantity add(Quantity other, LengthUnit targetUnit) {
            if (other == null) {
                throw new IllegalArgumentException("Operand cannot be null");
            }
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double sumInBase = (this.value * this.unit.getConversionFactor()) + 
                               (other.value * other.unit.getConversionFactor());
            double resultValue = sumInBase / targetUnit.getConversionFactor();
            return new Quantity(resultValue, targetUnit);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Quantity quantity = (Quantity) o;
            double baseThis = this.value * this.unit.getConversionFactor();
            double baseOther = quantity.value * quantity.unit.getConversionFactor();
            return Double.compare(Math.round(baseThis * 1000.0) / 1000.0, 
                                  Math.round(baseOther * 1000.0) / 1000.0) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(Math.round(value * unit.getConversionFactor() * 1000.0) / 1000.0);
        }

        @Override
        public String toString() {
            return String.format("Quantity(%.3f, %s)", value, unit);
        }
    }

    public static void main(String[] args) {
        Quantity f1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity i12 = new Quantity(12.0, LengthUnit.INCH);

        System.out.println("1.0 FEET + 12.0 INCHES (Target: FEET) = " + f1.add(i12, LengthUnit.FEET));
        System.out.println("1.0 FEET + 12.0 INCHES (Target: INCHES) = " + f1.add(i12, LengthUnit.INCH));
        System.out.println("1.0 FEET + 12.0 INCHES (Target: YARDS) = " + f1.add(i12, LengthUnit.YARD));
    }
}
