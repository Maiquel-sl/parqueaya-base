package com.nttdata.parqueaya.infrastructure.adapter.in.rest;

import com.nttdata.parqueaya.domain.port.in.ConsultarDisponibilidadUseCase;
import com.nttdata.parqueaya.domain.port.in.ListarSedesUseCase;
import com.nttdata.parqueaya.domain.port.in.RegistrarSalidaUseCase;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto.DisponibilidadResponse;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto.SalidaResponse;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.dto.SedeResponse;
import com.nttdata.parqueaya.infrastructure.adapter.in.rest.mapper.ParqueoMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ParqueoController {

    private final ListarSedesUseCase listarSedes;
    private final ConsultarDisponibilidadUseCase consultarDisponibilidad;
    private final RegistrarSalidaUseCase registrarSalida;

    public ParqueoController(ListarSedesUseCase listarSedes, ConsultarDisponibilidadUseCase consultarDisponibilidad,
                             RegistrarSalidaUseCase registrarSalida) {
        this.listarSedes = listarSedes;
        this.consultarDisponibilidad = consultarDisponibilidad;
        this.registrarSalida = registrarSalida;
    }

    @GetMapping("/sedes")
    public List<SedeResponse> sedes() {
        return listarSedes.listar().stream().map(ParqueoMapper::toResponse).toList();
    }

    @GetMapping("/sedes/{codigo}/disponibilidad")
    public DisponibilidadResponse disponibilidad(@PathVariable("codigo") String codigo) {
        return ParqueoMapper.toResponse(consultarDisponibilidad.consultar(codigo));
    }

    @PostMapping("/tickets/{placa}/salida")
    public SalidaResponse salida(@PathVariable("placa") String placa) {
        return ParqueoMapper.toResponse(registrarSalida.registrar(placa));
    }
}
