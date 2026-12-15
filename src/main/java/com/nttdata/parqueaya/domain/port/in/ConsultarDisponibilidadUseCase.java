package com.nttdata.parqueaya.domain.port.in;

import com.nttdata.parqueaya.domain.model.Disponibilidad;

public interface ConsultarDisponibilidadUseCase {

    Disponibilidad consultar(String codigoSede);
}
