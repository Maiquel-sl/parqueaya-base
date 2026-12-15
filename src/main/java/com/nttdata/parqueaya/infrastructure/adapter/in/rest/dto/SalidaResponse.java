package com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SalidaResponse(String placa, String sede, LocalDateTime ingreso, LocalDateTime salida, long minutos,
                             BigDecimal monto) {
}
