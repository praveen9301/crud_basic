package com.crud.crud_basic.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FuelCalculationServiceTest {

    private final FuelCalculationService service = new FuelCalculationService();

    @Test
    void calculatesTotalsAndWeightedAverageFuelEconomy() {
        FuelCalculation result = service.calculate(List.of(
                new FuelEntry(new BigDecimal("100"), new BigDecimal("10"), new BigDecimal("2")),
                new FuelEntry(new BigDecimal("150"), new BigDecimal("15"), new BigDecimal("3"))
        ));

        assertEquals(0, result.totalFuelConsumed().compareTo(new BigDecimal("25")));
        assertEquals(0, result.totalFuelCost().compareTo(new BigDecimal("65")));
        assertEquals(0, result.averageFuelEconomy().compareTo(new BigDecimal("10")));
    }

    @Test
    void rejectsNegativeValues() {
        assertThrows(IllegalArgumentException.class, () -> service.calculate(List.of(
                new FuelEntry(new BigDecimal("10"), new BigDecimal("-1"), BigDecimal.ONE)
        )));
    }

    @Test
    void rejectsFuelEconomyCalculationWithoutFuelConsumption() {
        assertThrows(IllegalArgumentException.class, () -> service.calculate(List.of(
                new FuelEntry(BigDecimal.ONE, BigDecimal.ZERO, BigDecimal.ONE)
        )));
    }
}
