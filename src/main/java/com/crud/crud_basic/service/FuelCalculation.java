package com.crud.crud_basic.service;

import java.math.BigDecimal;

public record FuelCalculation(
        BigDecimal totalFuelConsumed,
        BigDecimal totalFuelCost,
        BigDecimal averageFuelEconomy
) {
}
