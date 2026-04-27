package com.quantitymeasurement;

/**
 * UC6: Addition of Two Length Units (Same Category)
 *
 * This class extends the functionality of {@link QuantityMeasurementAppUC5} by
 * providing addition operations for {@link Quantity} objects. The addition respects
 * unit conversion, immutability, and returns the result in the unit of the first
 * operand.
 */
public class QuantityMeasurementAppUC6 {

    /** Length units – identical to UC5 for consistency. */
    public enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.393701 / 12.0);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) { this.conversionFactor = conversionFactor; }
        public double getConversionFactor() { return conversionFactor; }
    }

    /** Immutable quantity representing a value and its unit. */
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
        public double getValue() { return value; }
        public LengthUnit getUnit() { return unit; }

        /** Equality based on conversion to base unit (feet) with tolerance. */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Quantity other = (Quantity) obj;
            double base1 = this.value * this.unit.getConversionFactor();
            double base2 = other.value * other.unit.getConversionFactor();
            double epsilon = 1e-6;
            return Math.abs(base1 - base2) < epsilon;
        }
        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit.name() + ")";
        }
        /**
         * Adds another {@code Quantity} to this one and returns a new {@code Quantity}
         * expressed in the unit of {@code this} (the first operand).
         */
        public Quantity add(Quantity other) {
            if (other == null) {
                throw new IllegalArgumentException("Operand cannot be null");
            }
            // Convert both to base unit (feet).
            double baseThis = this.value * this.unit.getConversionFactor();
            double baseOther = other.value * other.unit.getConversionFactor();
            double sumBase = baseThis + baseOther;
            // Convert back to this.unit.
            double resultValue = sumBase / this.unit.getConversionFactor();
            return new Quantity(resultValue, this.unit);
        }
    }

    /**
     * Static conversion utility – identical to UC5 for reuse.
     */
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units must be non‑null");
        }
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        double base = value * source.getConversionFactor();
        return base / target.getConversionFactor();
    }

    /**
     * Overloaded addition that works on raw values.
     * The result is returned as a {@link Quantity} in the unit of the first operand.
     */
    public static Quantity add(double v1, LengthUnit u1, double v2, LengthUnit u2) {
        if (u1 == null || u2 == null) {
            throw new IllegalArgumentException("Units must be non‑null");
        }
        if (Double.isNaN(v1) || Double.isInfinite(v1) || Double.isNaN(v2) || Double.isInfinite(v2)) {
            throw new IllegalArgumentException("Values must be finite numbers");
        }
        double base1 = v1 * u1.getConversionFactor();
        double base2 = v2 * u2.getConversionFactor();
        double sumBase = base1 + base2;
        double resultValue = sumBase / u1.getConversionFactor();
        return new Quantity(resultValue, u1);
    }

    /** Demonstration entry point. */
    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);
        System.out.println("Add feet + inches => " + q1.add(q2)); // Expected 2.0 FEET
        System.out.println("Add 1 yard + 3 feet => " + new Quantity(1.0, LengthUnit.YARD).add(new Quantity(3.0, LengthUnit.FEET)));
    }
}
