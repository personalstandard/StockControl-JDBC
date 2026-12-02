package com.stockcontrol.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Producto {

    private int idProducto;
    private int idCategoria;
    private Integer idProveedor;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private String unidadMedida;
    private LocalDate fechaVencimiento;
    private int estado;

public Producto(int idProducto, int idCategoria, Integer idProveedor,
                String codigo, String nombre, String descripcion,
                BigDecimal precioCompra, BigDecimal precioVenta,
                String unidadMedida, LocalDate fechaVencimiento, int estado) {

    this.idProducto = idProducto;
    this.idCategoria = idCategoria;
    this.idProveedor = idProveedor;
    this.codigo = codigo;
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.precioCompra = precioCompra;
    this.precioVenta = precioVenta;
    this.unidadMedida = unidadMedida;
    this.fechaVencimiento = fechaVencimiento;
    this.estado = estado;
}

public int getIdProducto() {
    return idProducto;
}

public void setIdProducto(int idProducto) {
    this.idProducto = idProducto;
}

public int getIdCategoria() {
    return idCategoria;
}

public void setIdCategoria(int idCategoria) {
    this.idCategoria = idCategoria;
}

public Integer getIdProveedor() {
    return idProveedor;
}

public void setIdProveedor(Integer idProveedor) {
    this.idProveedor = idProveedor;
}

public String getCodigo() {
    return codigo;
}

public void setCodigo(String codigo) {
    this.codigo = codigo;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getDescripcion() {
    return descripcion;
}

public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
}

public BigDecimal getPrecioCompra() {
    return precioCompra;
}

public void setPrecioCompra(BigDecimal precioCompra) {
    this.precioCompra = precioCompra;
}

public BigDecimal getPrecioVenta() {
    return precioVenta;
}

public void setPrecioVenta(BigDecimal precioVenta) {
    this.precioVenta = precioVenta;
}

public String getUnidadMedida() {
    return unidadMedida;
}

public void setUnidadMedida(String unidadMedida) {
    this.unidadMedida = unidadMedida;
}

public LocalDate getFechaVencimiento() {
    return fechaVencimiento;
}

public void setFechaVencimiento(LocalDate fechaVencimiento) {
    this.fechaVencimiento = fechaVencimiento;
}

public int getEstado() {
    return estado;
}

public void setEstado(int estado) {
    this.estado = estado;
}

}
