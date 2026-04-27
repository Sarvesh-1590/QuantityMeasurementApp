package com.quantitymeasurement;

/**
 * Standardized interface for all measurement units.
 * Provides methods for unit-specific conversion logic.
 */
public interface IMeasurable {
    double getConversionFactor();
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
    String getUnitName();
}
