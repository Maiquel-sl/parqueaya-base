package com.nttdata.parqueaya.infrastructure.adapter.in.mcp.tools;

import com.fasterxml.jackson.databind.JsonNode;
import com.nttdata.parqueaya.domain.model.Salida;
import com.nttdata.parqueaya.domain.port.in.RegistrarSalidaUseCase;
import com.nttdata.parqueaya.infrastructure.adapter.in.mcp.McpJson;
import com.nttdata.parqueaya.infrastructure.adapter.in.mcp.McpTool;
import org.springframework.stereotype.Component;

import java.util.Map;

/** Tool que registra la salida de un vehiculo en ParqueaYa. */
@Component
public class RegistrarSalidaTool implements McpTool {

    private final RegistrarSalidaUseCase registrarSalida;

    public RegistrarSalidaTool(RegistrarSalidaUseCase registrarSalida) {
        this.registrarSalida = registrarSalida;
    }

    @Override
    public String nombre() {
        return "registrar_salida";
    }

    @Override
    public String descripcion() {
        return "Registra la salida de un vehiculo por su placa en formato AAA-000 y devuelve "
                + "placa, sede, minutos y monto. Modifica datos; cierra el ticket abierto.";
    }

    @Override
    public Map<String, Object> esquemaEntrada() {
        return McpJson.objeto(
                Map.of("placa", McpJson.texto("Placa del vehiculo en formato AAA-000")),
                "placa");
    }

    @Override
    public boolean soloLectura() {
        return false;
    }

    @Override
    public Object ejecutar(JsonNode argumentos) {
        String placa = McpJson.argTexto(argumentos, "placa");
        Salida salida = registrarSalida.registrar(placa);
        return McpJson.mapa(
                "placa", salida.placa(),
                "sede", salida.sede(),
                "minutos", salida.minutos(),
                "monto", salida.monto());
    }
}
