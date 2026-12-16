package com.nttdata.parqueaya.infrastructure.adapter.in.mcp.tools;

import com.fasterxml.jackson.databind.JsonNode;
import com.nttdata.parqueaya.domain.model.Disponibilidad;
import com.nttdata.parqueaya.domain.port.in.ConsultarDisponibilidadUseCase;
import com.nttdata.parqueaya.infrastructure.adapter.in.mcp.McpJson;
import com.nttdata.parqueaya.infrastructure.adapter.in.mcp.McpTool;
import org.springframework.stereotype.Component;

import java.util.Map;

/** Tool que consulta la disponibilidad de una sede de ParqueaYa. */
@Component
public class ConsultarDisponibilidadTool implements McpTool {

    private final ConsultarDisponibilidadUseCase consultarDisponibilidad;

    public ConsultarDisponibilidadTool(ConsultarDisponibilidadUseCase consultarDisponibilidad) {
        this.consultarDisponibilidad = consultarDisponibilidad;
    }

    @Override
    public String nombre() {
        return "consultar_disponibilidad";
    }

    @Override
    public String descripcion() {
        return "Consulta la disponibilidad de una sede de ParqueaYa (LIMA-CENTRO o MIRAFLORES). "
                + "Devuelve sede, capacidad, ocupados y libres. Solo lectura.";
    }

    @Override
    public Map<String, Object> esquemaEntrada() {
        return McpJson.objeto(
                Map.of("sede", McpJson.texto("Codigo de sede, por ejemplo LIMA-CENTRO o MIRAFLORES")),
                "sede");
    }

    @Override
    public boolean soloLectura() {
        return true;
    }

    @Override
    public Object ejecutar(JsonNode argumentos) {
        String codigoSede = McpJson.argTexto(argumentos, "sede");
        Disponibilidad disponibilidad = consultarDisponibilidad.consultar(codigoSede);
        return McpJson.mapa(
                "sede", disponibilidad.sede(),
                "capacidad", disponibilidad.capacidad(),
                "ocupados", disponibilidad.ocupados(),
                "libres", disponibilidad.libres());
    }
}
