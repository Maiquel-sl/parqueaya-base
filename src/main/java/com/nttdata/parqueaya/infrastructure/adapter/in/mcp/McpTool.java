package com.nttdata.parqueaya.infrastructure.adapter.in.mcp;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.Map;

/** Una herramienta que el servidor MCP publica en tools/list y ejecuta en tools/call. */
public interface McpTool {

    String nombre();

    String descripcion();

    Map<String, Object> esquemaEntrada();

    boolean soloLectura();

    Object ejecutar(JsonNode argumentos);
}
