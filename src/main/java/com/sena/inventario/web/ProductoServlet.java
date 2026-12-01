package com.sena.inventario.web;

import com.sena.inventario.dao.ProductoDAO;
import com.sena.inventario.database.ConexionBD;
import com.sena.inventario.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.Optional;

/** Controlador web: recibe peticiones GET/POST y coordina las vistas JSP con el DAO. */
@WebServlet(name = "ProductoServlet", urlPatterns = "/productos")
public class ProductoServlet extends HttpServlet {

    private final ProductoDAO productoDAO = new ProductoDAO();

    @Override
    public void init() throws ServletException {
        try {
            ConexionBD.inicializarBaseDatos();
        } catch (SQLException excepcion) {
            throw new ServletException("No fue posible inicializar la base de datos del inventario.", excepcion);
        }
    }

    /** GET se utiliza para listar, consultar, mostrar el formulario y preparar la edición. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = valor(request.getParameter("accion"), "listar");

        try {
            switch (accion) {
                case "nuevo" -> mostrarFormulario(request, response, new Producto(), "crear");
                case "editar" -> mostrarEdicion(request, response);
                case "ver" -> consultarProducto(request, response);
                default -> listarProductos(request, response);
            }
        } catch (SQLException excepcion) {
            throw new ServletException("Ocurrió un error al consultar los productos.", excepcion);
        }
    }

    /** POST procesa las operaciones que modifican los datos. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = valor(request.getParameter("accion"), "");

        try {
            if ("guardar".equals(accion)) {
                guardarProducto(request, response);
            } else if ("eliminar".equals(accion)) {
                eliminarProducto(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida.");
            }
        } catch (SQLException excepcion) {
            throw new ServletException("Ocurrió un error al guardar los datos del producto.", excepcion);
        }
    }

    private void listarProductos(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        request.setAttribute("productos", productoDAO.listarTodos());
        request.setAttribute("mensaje", request.getParameter("mensaje"));
        request.getRequestDispatcher("/WEB-INF/vistas/productos.jsp").forward(request, response);
    }

    private void mostrarEdicion(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        Optional<Producto> producto = buscarId(request);
        if (producto.isEmpty()) {
            redirigirConMensaje(request, response, "No se encontró el producto solicitado.");
            return;
        }
        mostrarFormulario(request, response, producto.get(), "editar");
    }

    private void consultarProducto(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        Optional<Producto> producto = buscarId(request);
        if (producto.isEmpty()) {
            redirigirConMensaje(request, response, "No se encontró el producto solicitado.");
            return;
        }
        request.setAttribute("producto", producto.get());
        request.getRequestDispatcher("/WEB-INF/vistas/detalle.jsp").forward(request, response);
    }

    private Optional<Producto> buscarId(HttpServletRequest request) throws SQLException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            if (id <= 0) return Optional.empty();
            return productoDAO.buscarPorId(id);
        } catch (NumberFormatException excepcion) {
            return Optional.empty();
        }
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response,
                                   Producto producto, String modo)
            throws ServletException, IOException {
        request.setAttribute("producto", producto);
        request.setAttribute("modo", modo);
        request.getRequestDispatcher("/WEB-INF/vistas/formulario.jsp").forward(request, response);
    }

    private void guardarProducto(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        String idTexto = valor(request.getParameter("id"), "").trim();
        String nombre = valor(request.getParameter("nombre"), "").trim();
        String descripcion = valor(request.getParameter("descripcion"), "").trim();
        String cantidadTexto = valor(request.getParameter("cantidad"), "").trim();
        String precioTexto = valor(request.getParameter("precio"), "").trim().replace(',', '.');

        String error = validar(nombre, cantidadTexto, precioTexto);
        int id = 0;
        if (error == null && !idTexto.isBlank()) {
            try { id = Integer.parseInt(idTexto); }
            catch (NumberFormatException excepcion) { error = "El identificador del producto no es válido."; }
        }

        int cantidad = 0;
        double precio = 0;
        if (error == null) {
            cantidad = Integer.parseInt(cantidadTexto);
            precio = Double.parseDouble(precioTexto);
        }

        Producto producto = new Producto(id, nombre, descripcion, cantidad, precio);
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("producto", producto);
            request.setAttribute("modo", id > 0 ? "editar" : "crear");
            request.getRequestDispatcher("/WEB-INF/vistas/formulario.jsp").forward(request, response);
            return;
        }

        if (id > 0) {
            if (productoDAO.actualizar(producto)) {
                redirigirConMensaje(request, response, "Producto actualizado correctamente.");
            } else {
                redirigirConMensaje(request, response, "No existe un producto con ese identificador.");
            }
        } else {
            int nuevoId = productoDAO.crear(producto);
            redirigirConMensaje(request, response, "Producto registrado correctamente. ID: " + nuevoId);
        }
    }

    private String validar(String nombre, String cantidad, String precio) {
        if (nombre.isBlank()) return "El nombre del producto es obligatorio.";
        if (nombre.length() > 100) return "El nombre no puede superar 100 caracteres.";
        try {
            if (Integer.parseInt(cantidad) < 0) return "La cantidad no puede ser negativa.";
        } catch (NumberFormatException excepcion) {
            return "La cantidad debe ser un número entero válido.";
        }
        try {
            double valor = Double.parseDouble(precio);
            if (!Double.isFinite(valor) || valor < 0) return "El precio debe ser un número válido igual o mayor que cero.";
        } catch (NumberFormatException excepcion) {
            return "El precio debe ser numérico. Puede utilizar punto o coma decimal.";
        }
        return null;
    }

    private void eliminarProducto(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        Optional<Producto> producto = buscarId(request);
        if (producto.isEmpty()) {
            redirigirConMensaje(request, response, "No se encontró el producto que se desea eliminar.");
            return;
        }
        boolean eliminado = productoDAO.eliminar(producto.get().getId());
        redirigirConMensaje(request, response, eliminado
                ? "Producto eliminado correctamente." : "No fue posible eliminar el producto.");
    }

    private void redirigirConMensaje(HttpServletRequest request, HttpServletResponse response, String mensaje)
            throws IOException {
        String texto = URLEncoder.encode(mensaje, StandardCharsets.UTF_8);
        response.sendRedirect(request.getContextPath() + "/productos?mensaje=" + texto);
    }

    private String valor(String valor, String predeterminado) {
        return valor == null ? predeterminado : valor;
    }
}
