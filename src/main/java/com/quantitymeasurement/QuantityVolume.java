package com.quantitymeasurement;

/**
 * QuantityVolume class extending the generic Quantity class.
 */
public class QuantityVolume extends Quantity<VolumeUnit> {
    public QuantityVolume(double value, VolumeUnit unit) {
        super(value, unit);
    }

    @Override
    public QuantityVolume convertTo(VolumeUnit targetUnit) {
        Quantity<VolumeUnit> result = super.convertTo(targetUnit);
        return new QuantityVolume(result.getValue(), result.getUnit());
    }

    @Override
    public QuantityVolume add(Quantity<VolumeUnit> other) {
        Quantity<VolumeUnit> result = super.add(other);
        return new QuantityVolume(result.getValue(), result.getUnit());
    }

    @Override
    public QuantityVolume add(Quantity<VolumeUnit> other, VolumeUnit targetUnit) {
        Quantity<VolumeUnit> result = super.add(other, targetUnit);
        return new QuantityVolume(result.getValue(), result.getUnit());
    }
}
