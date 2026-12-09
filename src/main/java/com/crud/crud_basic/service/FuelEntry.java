package com.crud.crud_basic.service;

import java.math.BigDecimal;

public record FuelEntry(
        BigDecimal distance,
        BigDecimal fuelConsumed,
        BigDecimal fuelRatePerUnit
) {
}
