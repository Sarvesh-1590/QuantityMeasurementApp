package com.quantitymeasurement;

/**
 * Refactored QuantityLength extending the generic Quantity class.
 * Overrides methods to maintain backward compatibility with UC1-UC8.
 */
public class QuantityLength extends Quantity<LengthUnit> {
    public QuantityLength(double value, LengthUnit unit) {
        super(value, unit);
    }

    @Override
    public QuantityLength convertTo(LengthUnit targetUnit) {
        Quantity<LengthUnit> result = super.convertTo(targetUnit);
        return new QuantityLength(result.getValue(), result.getUnit());
    }

    @Override
    public QuantityLength add(Quantity<LengthUnit> other) {
        Quantity<LengthUnit> result = super.add(other);
        return new QuantityLength(result.getValue(), result.getUnit());
    }

    @Override
    public QuantityLength add(Quantity<LengthUnit> other, LengthUnit targetUnit) {
        Quantity<LengthUnit> result = super.add(other, targetUnit);
        return new QuantityLength(result.getValue(), result.getUnit());
    }
}
