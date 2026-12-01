<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Inventario | Productos</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<main class="contenedor">
    <header class="encabezado">
        <div>
            <span class="etiqueta">SENA · GA7-220501096-AA2-EV02</span>
            <h1>Sistema de inventario</h1>
            <p>Administración de productos y existencias</p>
        </div>
        <a class="boton boton-principal" href="${pageContext.request.contextPath}/productos?accion=nuevo">+ Registrar producto</a>
    </header>

    <c:if test="${not empty mensaje}">
        <div class="alerta" role="status"><c:out value="${mensaje}"/></div>
    </c:if>

    <section class="panel">
        <div class="panel-titulo">
            <div>
                <h2>Productos registrados</h2>
                <p>Consulta, edita o elimina los elementos del inventario.</p>
            </div>
            <span class="contador"><c:out value="${productos.size()}"/> productos</span>
        </div>
        <c:choose>
            <c:when test="${empty productos}">
                <div class="vacio">
                    <h3>El inventario está vacío</h3>
                    <p>Registra el primer producto para comenzar.</p>
                    <a class="boton boton-principal" href="${pageContext.request.contextPath}/productos?accion=nuevo">Registrar producto</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="tabla-contenedor">
                    <table>
                        <thead><tr><th>ID</th><th>Producto</th><th>Descripción</th><th>Cantidad</th><th>Precio</th><th>Acciones</th></tr></thead>
                        <tbody>
                        <c:forEach var="producto" items="${productos}">
                            <tr>
                                <td><c:out value="${producto.id}"/></td>
                                <td class="nombre"><c:out value="${producto.nombre}"/></td>
                                <td><c:out value="${producto.descripcion}"/></td>
                                <td><span class="cantidad"><c:out value="${producto.cantidad}"/></span></td>
                                <td><fmt:formatNumber value="${producto.precio}" type="currency" currencySymbol="$" maxFractionDigits="2"/></td>
                                <td class="acciones">
                                    <a class="accion" href="${pageContext.request.contextPath}/productos?accion=ver&id=${producto.id}">Ver</a>
                                    <a class="accion" href="${pageContext.request.contextPath}/productos?accion=editar&id=${producto.id}">Editar</a>
                                    <form method="post" action="${pageContext.request.contextPath}/productos" onsubmit="return confirm('¿Deseas eliminar este producto?');">
                                        <input type="hidden" name="accion" value="eliminar">
                                        <input type="hidden" name="id" value="${producto.id}">
                                        <button class="accion accion-eliminar" type="submit">Eliminar</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </section>
    <footer>Aplicación académica desarrollada con Java, Servlets, JSP, JDBC y SQLite.</footer>
</main>
</body>
</html>
