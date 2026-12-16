---
name: reporte-ocupacion
description: 'Usar cuando pidan ocupacion o espacios libres'
metadata:
  version: '1.0.0'
---

# Reporte de ocupacion de ParqueaYa

## Procedimiento

1. Consulta `parqueaya/listar_sedes` para obtener las sedes disponibles.
2. Si el usuario pide una sede concreta, consulta solo esa sede; de lo contrario, consulta cada sede devuelta por `listar_sedes`.
3. Para cada sede, llama a `parqueaya/consultar_disponibilidad` con su codigo.
4. Calcula `ocupacion = ocupados * 100 / capacidad`. Presenta el porcentaje con dos decimales. Si la capacidad es cero, indica que no se puede calcular el porcentaje.
5. Marca `ALERTA` si quedan menos de 5 espacios libres. Con 5 o mas, marca `OK`.
6. Completa la plantilla `plantilla-reporte.md` con los datos consultados y guarda el reporte en `reportes/ocupacion.md`. Crea la carpeta `reportes/` si no existe.

## Limites

- Solo lectura: consulta disponibilidad y sedes; no modifiques datos.
- Nunca llames a `parqueaya/registrar_salida`.
- No inventes datos. Si una consulta falla, indica la sede afectada y el error en el reporte.
