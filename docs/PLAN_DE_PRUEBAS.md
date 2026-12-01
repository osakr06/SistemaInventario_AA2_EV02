# Plan de pruebas — GA7-220501096-AA2-EV02

## Objetivo
Comprobar las operaciones del módulo web de inventario y sus validaciones usando el navegador.

## Casos de prueba

| ID | Función | Procedimiento | Resultado esperado |
|---|---|---|---|
| CP-01 | Inicio/listado | Abrir `/sistema-inventario-web/`. | Se presenta el listado de productos o el estado vacío. |
| CP-02 | Inserción | Abrir Registrar, diligenciar nombre, descripción, cantidad y precio; enviar. | Se guarda el producto y aparece un mensaje de confirmación. |
| CP-03 | Consulta individual | Seleccionar Ver en un producto. | Se muestran sus datos almacenados. |
| CP-04 | Actualización | Seleccionar Editar, cambiar descripción/cantidad/precio y guardar. | Se muestran los datos actualizados en el listado. |
| CP-05 | Eliminación | Seleccionar Eliminar y confirmar. | El producto deja de aparecer en el listado. |
| CP-06 | Nombre vacío | Enviar el formulario sin nombre. | El formulario informa que el nombre es obligatorio. |
| CP-07 | Cantidad negativa | Intentar enviar una cantidad inferior a cero. | El navegador o servidor impide el registro. |
| CP-08 | Precio inválido | Enviar precio no numérico o negativo. | El sistema informa el error y no guarda el dato. |
| CP-09 | ID inexistente | Abrir una consulta/edición con ID que no exista. | Se informa que no se encontró el producto. |

## Registro de ejecución

Completar esta tabla después de ejecutar cada caso en el computador del aprendiz. No marcar como aprobado un caso que no se haya ejecutado.

| ID | Resultado real | Estado | Captura |
|---|---|---|---|
| CP-01 | Pendiente de ejecución local | Pendiente | — |
| CP-02 | Pendiente de ejecución local | Pendiente | — |
| CP-03 | Pendiente de ejecución local | Pendiente | — |
| CP-04 | Pendiente de ejecución local | Pendiente | — |
| CP-05 | Pendiente de ejecución local | Pendiente | — |
| CP-06 | Pendiente de ejecución local | Pendiente | — |
| CP-07 | Pendiente de ejecución local | Pendiente | — |
| CP-08 | Pendiente de ejecución local | Pendiente | — |
| CP-09 | Pendiente de ejecución local | Pendiente | — |
