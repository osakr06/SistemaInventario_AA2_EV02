<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Detalle del producto | Inventario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<main class="contenedor contenedor-formulario">
    <header class="encabezado encabezado-simple">
        <div><span class="etiqueta">CONSULTA INDIVIDUAL</span><h1>Detalle del producto</h1><p>Información almacenada en la base de datos.</p></div>
        <a class="boton boton-secundario" href="${pageContext.request.contextPath}/productos">Volver al listado</a>
    </header>
    <section class="panel detalle">
        <dl>
            <div><dt>Identificador</dt><dd><c:out value="${producto.id}"/></dd></div>
            <div><dt>Nombre</dt><dd><c:out value="${producto.nombre}"/></dd></div>
            <div><dt>Descripción</dt><dd><c:out value="${producto.descripcion}"/></dd></div>
            <div><dt>Cantidad disponible</dt><dd><c:out value="${producto.cantidad}"/></dd></div>
            <div><dt>Precio unitario</dt><dd><fmt:formatNumber value="${producto.precio}" type="currency" currencySymbol="$" maxFractionDigits="2"/></dd></div>
        </dl>
        <a class="boton boton-principal" href="${pageContext.request.contextPath}/productos?accion=editar&id=${producto.id}">Editar producto</a>
    </section>
</main>
</body>
</html>
