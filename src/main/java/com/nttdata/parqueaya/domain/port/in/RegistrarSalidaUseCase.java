package com.nttdata.parqueaya.domain.port.in;

import com.nttdata.parqueaya.domain.model.Salida;

public interface RegistrarSalidaUseCase {

    Salida registrar(String placa);
}
