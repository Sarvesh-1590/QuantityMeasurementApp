package com.quantitymeasurement;

/**
 * Refactored QuantityWeight extending the generic Quantity class.
 * Overrides methods to maintain backward compatibility with UC9.
 */
public class QuantityWeight extends Quantity<WeightUnit> {
    public QuantityWeight(double value, WeightUnit unit) {
        super(value, unit);
    }

    @Override
    public QuantityWeight convertTo(WeightUnit targetUnit) {
        Quantity<WeightUnit> result = super.convertTo(targetUnit);
        return new QuantityWeight(result.getValue(), result.getUnit());
    }

    @Override
    public QuantityWeight add(Quantity<WeightUnit> other) {
        Quantity<WeightUnit> result = super.add(other);
        return new QuantityWeight(result.getValue(), result.getUnit());
    }

    @Override
    public QuantityWeight add(Quantity<WeightUnit> other, WeightUnit targetUnit) {
        Quantity<WeightUnit> result = super.add(other, targetUnit);
        return new QuantityWeight(result.getValue(), result.getUnit());
    }
}
