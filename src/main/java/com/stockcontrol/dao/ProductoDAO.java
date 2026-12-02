package com.stockcontrol.dao;

import com.stockcontrol.conexion.ConexionBD;
import com.stockcontrol.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

public boolean registrar(Producto producto) {

    String sql = "INSERT INTO producto "
            + "(id_categoria, id_proveedor, codigo, nombre, descripcion, "
            + "precio_compra, precio_venta, unidad_medida, fecha_vencimiento, estado) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setInt(1, producto.getIdCategoria());

        if (producto.getIdProveedor() != null) {
            consulta.setInt(2, producto.getIdProveedor());
        } else {
            consulta.setNull(2, java.sql.Types.INTEGER);
        }

        consulta.setString(3, producto.getCodigo());
        consulta.setString(4, producto.getNombre());
        consulta.setString(5, producto.getDescripcion());
        consulta.setBigDecimal(6, producto.getPrecioCompra());
        consulta.setBigDecimal(7, producto.getPrecioVenta());
        consulta.setString(8, producto.getUnidadMedida());

        if (producto.getFechaVencimiento() != null) {
            consulta.setDate(9, Date.valueOf(producto.getFechaVencimiento()));
        } else {
            consulta.setNull(9, java.sql.Types.DATE);
        }

        consulta.setInt(10, producto.getEstado());

        return consulta.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al registrar el producto: " + e.getMessage());
        return false;
    }
}

public List<Producto> listar() {

    List<Producto> productos = new ArrayList<>();

    String sql = "SELECT * FROM producto";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql);
         ResultSet resultado = consulta.executeQuery()) {

        while (resultado.next()) {

            Producto producto = new Producto(
                resultado.getInt("id_producto"),
                resultado.getInt("id_categoria"),
                (Integer) resultado.getObject("id_proveedor"),
                resultado.getString("codigo"),
                resultado.getString("nombre"),
                resultado.getString("descripcion"),
                resultado.getBigDecimal("precio_compra"),
                resultado.getBigDecimal("precio_venta"),
                resultado.getString("unidad_medida"),
                resultado.getDate("fecha_vencimiento") != null
                    ? resultado.getDate("fecha_vencimiento").toLocalDate()
                    : null,
                resultado.getInt("estado")
            );

            productos.add(producto);
        }

    } catch (SQLException e) {
        System.out.println("Error al consultar los productos: " + e.getMessage());
    }

    return productos;
}

public boolean actualizar(Producto producto) {

    String sql = "UPDATE producto SET "
            + "id_categoria = ?, "
            + "id_proveedor = ?, "
            + "codigo = ?, "
            + "nombre = ?, "
            + "descripcion = ?, "
            + "precio_compra = ?, "
            + "precio_venta = ?, "
            + "unidad_medida = ?, "
            + "fecha_vencimiento = ?, "
            + "estado = ? "
            + "WHERE id_producto = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setInt(1, producto.getIdCategoria());

        if (producto.getIdProveedor() != null) {
            consulta.setInt(2, producto.getIdProveedor());
        } else {
            consulta.setNull(2, java.sql.Types.INTEGER);
        }

        consulta.setString(3, producto.getCodigo());
        consulta.setString(4, producto.getNombre());
        consulta.setString(5, producto.getDescripcion());
        consulta.setBigDecimal(6, producto.getPrecioCompra());
        consulta.setBigDecimal(7, producto.getPrecioVenta());
        consulta.setString(8, producto.getUnidadMedida());

        if (producto.getFechaVencimiento() != null) {
            consulta.setDate(9, Date.valueOf(producto.getFechaVencimiento()));
        } else {
            consulta.setNull(9, java.sql.Types.DATE);
        }

        consulta.setInt(10, producto.getEstado());
        consulta.setInt(11, producto.getIdProducto());

        return consulta.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al actualizar el producto: " + e.getMessage());
        return false;
    }
}

public boolean eliminar(int idProducto) {

    String sql = "DELETE FROM producto WHERE id_producto = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setInt(1, idProducto);

        return consulta.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al eliminar el producto: " + e.getMessage());
        return false;
    }
}

public boolean existeCodigo(String codigo) {

    String sql = "SELECT COUNT(*) FROM producto WHERE codigo = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setString(1, codigo);

        try (ResultSet resultado = consulta.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1) > 0;
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al comprobar el código: " + e.getMessage());
    }

    return false;
}

public boolean existeCategoria(int idCategoria) {

    String sql = "SELECT COUNT(*) FROM categoria WHERE id_categoria = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setInt(1, idCategoria);

        try (ResultSet resultado = consulta.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1) > 0;
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al comprobar la categoría: " + e.getMessage());
    }

    return false;
}

public boolean existeProveedor(int idProveedor) {

    String sql = "SELECT COUNT(*) FROM proveedor WHERE id_proveedor = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setInt(1, idProveedor);

        try (ResultSet resultado = consulta.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1) > 0;
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al comprobar el proveedor: " + e.getMessage());
    }

    return false;
}

}

