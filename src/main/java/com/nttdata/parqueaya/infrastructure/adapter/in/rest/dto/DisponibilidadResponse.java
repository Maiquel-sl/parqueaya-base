package com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto;

public record DisponibilidadResponse(String sede, int capacidad, long ocupados, long libres) {
}
