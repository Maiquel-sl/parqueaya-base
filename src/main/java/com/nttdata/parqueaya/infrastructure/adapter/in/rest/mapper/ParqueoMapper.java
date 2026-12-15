package com.nttdata.parqueaya.infrastructure.adapter.in.rest.mapper;

import com.nttdata.parqueaya.domain.model.Disponibilidad;
import com.nttdata.parqueaya.domain.model.Salida;
import com.nttdata.parqueaya.domain.model.Sede;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto.DisponibilidadResponse;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto.SalidaResponse;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto.SedeResponse;

public final class ParqueoMapper {

    private ParqueoMapper() {
    }

    public static SedeResponse toResponse(Sede s) {
        return new SedeResponse(s.codigo(), s.nombre(), s.capacidad());
    }

    public static DisponibilidadResponse toResponse(Disponibilidad d) {
        return new DisponibilidadResponse(d.sede(), d.capacidad(), d.ocupados(), d.libres());
    }

    public static SalidaResponse toResponse(Salida s) {
        return new SalidaResponse(s.placa(), s.sede(), s.ingreso(), s.salida(), s.minutos(), s.monto());
    }
}
