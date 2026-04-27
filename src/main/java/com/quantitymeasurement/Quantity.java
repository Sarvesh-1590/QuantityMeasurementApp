package com.quantitymeasurement;

import java.util.Objects;

/**
 * Generic Quantity class that handles any measurement category through IMeasurable units.
 * 
 * @param <U> The type of measurement unit (LengthUnit, WeightUnit, etc.)
 */
public class Quantity<U extends IMeasurable> {
    protected final double value;
    protected final U unit;

    public Quantity(double value, U unit) {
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

    public U getUnit() {
        return unit;
    }

    public Quantity<U> convertTo(U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double baseValue = unit.convertToBaseUnit(value);
        double convertedValue = targetUnit.convertFromBaseUnit(baseValue);
        return new Quantity<>(convertedValue, targetUnit);
    }

    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double sumInBase = unit.convertToBaseUnit(this.value) + 
                           other.unit.convertToBaseUnit(other.value);
        double resultValue = targetUnit.convertFromBaseUnit(sumInBase);
        return new Quantity<>(resultValue, targetUnit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Quantity<?> that = (Quantity<?>) o;
        
        // Category check: Ensure units belong to the same category (enum class)
        if (this.unit.getClass() != that.unit.getClass()) {
            return false;
        }

        double baseThis = unit.convertToBaseUnit(this.value);
        double baseThat = ((IMeasurable)that.unit).convertToBaseUnit(that.value);
        return Math.abs(baseThis - baseThat) < 1e-6;
    }

    @Override
    public int hashCode() {
        return Objects.hash(unit.getClass(), unit.convertToBaseUnit(value));
    }

    @Override
    public String toString() {
        return String.format("Quantity(%.3f, %s)", value, unit.getUnitName());
    }
}
