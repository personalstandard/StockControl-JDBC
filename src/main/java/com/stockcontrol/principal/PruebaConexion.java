package com.stockcontrol.principal;

import com.stockcontrol.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.conectar()) {

            System.out.println("¡Conexión exitosa con la base de datos gestion_inventario!");

        } catch (SQLException e) {

            System.out.println("No fue posible conectar con la base de datos.");
            System.out.println("Detalle: " + e.getMessage());

        }
    }
}
