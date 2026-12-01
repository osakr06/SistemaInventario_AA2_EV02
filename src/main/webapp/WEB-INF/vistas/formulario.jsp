<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><c:choose><c:when test="${modo eq 'editar'}">Editar producto</c:when><c:otherwise>Registrar producto</c:otherwise></c:choose> | Inventario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<main class="contenedor contenedor-formulario">
    <header class="encabezado encabezado-simple">
        <div>
            <span class="etiqueta">GESTIÓN DE INVENTARIO</span>
            <h1><c:choose><c:when test="${modo eq 'editar'}">Editar producto</c:when><c:otherwise>Registrar producto</c:otherwise></c:choose></h1>
            <p>Completa los datos del producto.</p>
        </div>
        <a class="boton boton-secundario" href="${pageContext.request.contextPath}/productos">Volver al listado</a>
    </header>

    <section class="panel">
        <c:if test="${not empty error}"><div class="alerta alerta-error" role="alert"><c:out value="${error}"/></div></c:if>
        <form method="post" action="${pageContext.request.contextPath}/productos" class="formulario">
            <input type="hidden" name="accion" value="guardar">
            <input type="hidden" name="id" value="${producto.id}">

            <label for="nombre">Nombre del producto <span>*</span></label>
            <input id="nombre" name="nombre" type="text" maxlength="100" required value="${fn:escapeXml(producto.nombre)}" placeholder="Ej. Teclado USB">

            <label for="descripcion">Descripción</label>
            <textarea id="descripcion" name="descripcion" rows="3" maxlength="500" placeholder="Descripción del producto"><c:out value="${producto.descripcion}"/></textarea>

            <div class="campos-dobles">
                <div>
                    <label for="cantidad">Cantidad disponible <span>*</span></label>
                    <input id="cantidad" name="cantidad" type="number" min="0" step="1" required value="${producto.cantidad}">
                </div>
                <div>
                    <label for="precio">Precio unitario (COP) <span>*</span></label>
                    <input id="precio" name="precio" type="number" min="0" step="0.01" required value="${producto.precio}" placeholder="45000">
                </div>
            </div>

            <div class="botones-formulario">
                <button class="boton boton-principal" type="submit"><c:choose><c:when test="${modo eq 'editar'}">Guardar cambios</c:when><c:otherwise>Registrar producto</c:otherwise></c:choose></button>
                <a class="boton boton-secundario" href="${pageContext.request.contextPath}/productos">Cancelar</a>
            </div>
        </form>
    </section>
    <footer>Los campos marcados con * son obligatorios.</footer>
</main>
</body>
</html>
