package com.nttdata.parqueaya.domain.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculadoraTarifaTest {

    private final CalculadoraTarifa calculadora = new CalculadoraTarifa();

    @Test
    void aplicaCortesiaFraccionYTope() {
        assertThat(calculadora.calcular(15)).isEqualByComparingTo(new BigDecimal("0.00"));
        assertThat(calculadora.calcular(16)).isEqualByComparingTo(new BigDecimal("4.00"));
        assertThat(calculadora.calcular(61)).isEqualByComparingTo(new BigDecimal("8.00"));
        assertThat(calculadora.calcular(130)).isEqualByComparingTo(new BigDecimal("12.00"));
        assertThat(calculadora.calcular(600)).isEqualByComparingTo(new BigDecimal("30.00"));
        assertThat(calculadora.calcular(1440)).isEqualByComparingTo(new BigDecimal("30.00"));
    }

    @Test
    void rechazaMinutosNegativos() {
        assertThatThrownBy(() -> calculadora.calcular(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
