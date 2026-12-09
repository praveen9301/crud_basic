package com.crud.crud_basic.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;
import java.util.Objects;

@Service
public class FuelCalculationService {

    public FuelCalculation calculate(List<FuelEntry> entries) {
        Objects.requireNonNull(entries, "Fuel entries must not be null");

        BigDecimal totalDistance = BigDecimal.ZERO;
        BigDecimal totalFuelConsumed = BigDecimal.ZERO;
        BigDecimal totalFuelCost = BigDecimal.ZERO;

        for (FuelEntry entry : entries) {
            Objects.requireNonNull(entry, "Fuel entry must not be null");
            validateNonNegative(entry.distance(), "distance");
            validateNonNegative(entry.fuelConsumed(), "fuel consumed");
            validateNonNegative(entry.fuelRatePerUnit(), "fuel rate");

            totalDistance = totalDistance.add(entry.distance());
            totalFuelConsumed = totalFuelConsumed.add(entry.fuelConsumed());
            totalFuelCost = totalFuelCost.add(
                    entry.fuelConsumed().multiply(entry.fuelRatePerUnit())
            );
        }

        if (totalFuelConsumed.signum() == 0) {
            throw new IllegalArgumentException(
                    "Average fuel economy cannot be calculated when total fuel consumed is zero"
            );
        }

        BigDecimal averageFuelEconomy = totalDistance.divide(totalFuelConsumed, MathContext.DECIMAL128);
        return new FuelCalculation(totalFuelConsumed, totalFuelCost, averageFuelEconomy);
    }

    private void validateNonNegative(BigDecimal value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " must not be null");
        if (value.signum() < 0) {
            throw new IllegalArgumentException(fieldName + " must not be negative");
        }
    }
}
