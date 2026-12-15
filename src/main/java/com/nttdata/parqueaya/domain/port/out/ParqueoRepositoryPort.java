package com.nttdata.parqueaya.domain.port.out;

import com.nttdata.parqueaya.domain.model.Sede;
import com.nttdata.parqueaya.domain.model.Ticket;

import java.util.List;
import java.util.Optional;

public interface ParqueoRepositoryPort {

    List<Sede> sedes();

    Optional<Sede> buscarSede(String codigo);

    long contarAbiertos(String codigoSede);

    Optional<Ticket> buscarAbierto(String placa);

    Ticket guardar(Ticket ticket);
}
