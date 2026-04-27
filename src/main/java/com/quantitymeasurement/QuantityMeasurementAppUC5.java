package com.quantitymeasurement;

/**
 * UC5: Unit-to-Unit Conversion (Same Measurement Type)
 *
 * This class builds upon the generic Quantity implementation from previous use cases and
 * provides a static conversion API to convert a numeric value from one {@link LengthUnit}
 * to another. All conversion logic is centralized via the {@link LengthUnit#getConversionFactor()}
 * which expresses each unit relative to a common base unit (feet).
 */
public class QuantityMeasurementAppUC5 {

    /**
     * Length units with conversion factors relative to a base unit (feet).
     */
    public enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.393701 / 12.0);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        /** Returns the factor that converts a value expressed in this unit to the base unit (feet). */
        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    /**
     * Immutable value object representing a quantity with a specific unit.
     */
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

        /** Equality is based on conversion to the common base unit. */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Quantity other = (Quantity) obj;
            double thisBase = this.value * this.unit.getConversionFactor();
            double otherBase = other.value * other.unit.getConversionFactor();
            // Use a tolerance to avoid floating‑point artefacts.
            double epsilon = 1e-6;
            return Math.abs(thisBase - otherBase) < epsilon;
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit.name() + ")";
        }
    }

    /**
     * Convert a numeric value from {@code source} unit to {@code target} unit.
     *
     * @param value       the magnitude expressed in {@code source}
     * @param source       the unit of {@code value}
     * @param target       the unit to convert to
     * @return the converted value expressed in {@code target}
     * @throws IllegalArgumentException if {@code source} or {@code target} is {@code null}
     *                                  or if {@code value} is NaN or infinite
     */
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units must be non‑null");
        }
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        // Normalize to base unit (feet) then to target.
        double base = value * source.getConversionFactor();
        return base / target.getConversionFactor();
    }

    /** Demonstration entry point – prints a handful of conversion examples. */
    public static void main(String[] args) {
        System.out.println("1 ft -> inches = " + convert(1.0, LengthUnit.FEET, LengthUnit.INCH));
        System.out.println("3 yards -> feet = " + convert(3.0, LengthUnit.YARD, LengthUnit.FEET));
        System.out.println("36 inches -> yards = " + convert(36.0, LengthUnit.INCH, LengthUnit.YARD));
        System.out.println("1 cm -> inches = " + convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH));
    }
}
