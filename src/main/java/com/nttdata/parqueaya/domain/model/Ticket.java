package com.nttdata.parqueaya.domain.model;

import com.nttdata.parqueaya.domain.exception.ReglaDeNegocioException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Ticket de un vehiculo: abierto mientras no tiene hora de salida. */
public record Ticket(String placa, String sede, LocalDateTime ingreso, LocalDateTime salida, BigDecimal monto) {

    public static Ticket abrir(String placa, String sede, LocalDateTime ingreso) {
        return new Ticket(placa, sede, ingreso, null, null);
    }

    public boolean abierto() {
        return salida == null;
    }

    public Ticket cerrar(LocalDateTime horaSalida, BigDecimal cobro) {
        if (!abierto()) {
            throw new ReglaDeNegocioException("El ticket de " + placa + " ya esta cerrado");
        }
        return new Ticket(placa, sede, ingreso, horaSalida, cobro);
    }
}
