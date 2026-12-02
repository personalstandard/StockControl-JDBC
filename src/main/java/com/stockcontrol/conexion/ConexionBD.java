package com.stockcontrol.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConexionBD {

    public static Connection conectar() throws SQLException {

        Properties propiedades = new Properties();

        try (InputStream archivo = ConexionBD.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (archivo == null) {
                throw new SQLException(
                    "No se encontró el archivo db.properties"
                );
            }

            propiedades.load(archivo);

        } catch (IOException e) {
            throw new SQLException(
                "Error al leer la configuración de la base de datos", e
            );
        }

        String url = propiedades.getProperty("db.url");
        String usuario = propiedades.getProperty("db.username");
        String contrasena = propiedades.getProperty("db.password");

        return DriverManager.getConnection(url, usuario, contrasena);
    }
}

