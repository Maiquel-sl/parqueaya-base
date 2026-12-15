package com.nttdata.parqueaya.domain.port.in;

import com.nttdata.parqueaya.domain.model.Sede;

import java.util.List;

public interface ListarSedesUseCase {

    List<Sede> listar();
}
