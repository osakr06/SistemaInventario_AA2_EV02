package com.sena.inventario.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Administra la conexion JDBC y crea la tabla del inventario. */
public final class ConexionBD {

    private static final String PROPIEDAD_RUTA = "sena.inventario.db";

    private ConexionBD() {
    }

    /** Devuelve una conexion SQLite. */
    public static Connection obtenerConexion() throws SQLException {

        // Cargar explicitamente el controlador JDBC de SQLite.
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException excepcion) {
            throw new SQLException(
                "No se encontro el controlador JDBC de SQLite.",
                excepcion
            );
        }

        Path ruta = obtenerRutaBaseDatos();

        try {
            Files.createDirectories(ruta.getParent());
        } catch (IOException excepcion) {
            throw new SQLException(
                "No fue posible crear la carpeta de la base de datos.",
                excepcion
            );
        }

        return DriverManager.getConnection(
            "jdbc:sqlite:" + ruta.toAbsolutePath()
        );
    }

    /** Crea la tabla necesaria para el modulo de inventario. */
    public static void inicializarBaseDatos() throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS productos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL CHECK (length(trim(nombre)) > 0), "
                + "descripcion TEXT, "
                + "cantidad INTEGER NOT NULL CHECK (cantidad >= 0), "
                + "precio REAL NOT NULL CHECK (precio >= 0))";

        try (Connection conexion = obtenerConexion();
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute("PRAGMA foreign_keys = ON");
            sentencia.execute(sql);
        }
    }

    private static Path obtenerRutaBaseDatos() {

        String configurada = System.getProperty(PROPIEDAD_RUTA);

        if (configurada != null && !configurada.isBlank()) {
            return Path.of(configurada).toAbsolutePath();
        }

        return Path.of(
            System.getProperty("user.home"),
            ".sena-inventario",
            "inventario-web.db"
        );
    }
}