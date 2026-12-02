package com.stockcontrol.principal;

import com.stockcontrol.dao.ProductoDAO;
import com.stockcontrol.modelo.Producto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private static final Scanner teclado = new Scanner(System.in);
    private static final ProductoDAO productoDAO = new ProductoDAO();

    public static void main(String[] args) {

        int opcion;

    do {
        System.out.println("\n================================");
        System.out.println("       STOCKCONTROL");
        System.out.println("  GESTIÓN DE INVENTARIO");
        System.out.println("================================");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Actualizar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Salir");
        System.out.println("================================");
        System.out.print("Seleccione una opción: ");

        try {
            opcion = Integer.parseInt(teclado.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada no válida. Debe ingresar un número.");
            opcion = 0;
            continue;
        }

        switch (opcion) {

            case 1:
                registrarProducto();
                break;

            case 2:
                listarProductos();
                break;

            case 3:
                actualizarProducto();
                break;

            case 4:
                eliminarProducto();
                break;

            case 5:
                System.out.println("Cerrando StockControl...");
                break;

            default:
                System.out.println("Opción no válida. Intente nuevamente.");
        }

    } while (opcion != 5);

        }

    //Registrar Producto//
    private static void registrarProducto() {

    System.out.println("\n--- REGISTRAR PRODUCTO ---");

    int idCategoria;

    while (true) {

        try {
            System.out.print("ID de la categoría: ");
            idCategoria = Integer.parseInt(teclado.nextLine());

            if (!productoDAO.existeCategoria(idCategoria)) {
                System.out.println("La categoría ingresada no existe. Intente nuevamente.");
                continue;
            }

            break;

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un identificador numérico válido.");
        }
    }

    int idProveedorIngresado;
Integer idProveedor;

    while (true) {

        try {
            System.out.print("ID del proveedor (0 si no tiene): ");
            idProveedorIngresado = Integer.parseInt(teclado.nextLine());

            if (idProveedorIngresado == 0) {
                idProveedor = null;
                break;
            }

            if (!productoDAO.existeProveedor(idProveedorIngresado)) {
                System.out.println("El proveedor ingresado no existe. Intente nuevamente.");
                continue;
            }

            idProveedor = idProveedorIngresado;
            break;

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un identificador numérico válido.");
        }
    }

    String codigo;

    while (true) {
        System.out.print("Código del producto: ");
        codigo = teclado.nextLine().trim();

        if (codigo.isEmpty()) {
            System.out.println("El código del producto es obligatorio.");
            continue;
        }

        if (productoDAO.existeCodigo(codigo)) {
            System.out.println("Ya existe un producto con ese código. Ingrese otro.");
            continue;
        }

        break;
    }

    String nombre;

    while (true) {
        System.out.print("Nombre del producto: ");
        nombre = teclado.nextLine().trim();

        if (!nombre.isEmpty()) {
         break;
        }

        System.out.println("El nombre del producto es obligatorio.");
    }

    System.out.print("Descripción: ");
    String descripcion = teclado.nextLine();

    BigDecimal precioCompra;
    BigDecimal precioVenta;

    while (true) {
        try {
            System.out.print("Precio de compra: ");
            precioCompra = new BigDecimal(teclado.nextLine());

            if (precioCompra.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("El precio de compra no puede ser negativo.");
                continue;
            }

            break;

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un valor numérico válido.");
        }
    }

    while (true) {
        try {
            System.out.print("Precio de venta: ");
            precioVenta = new BigDecimal(teclado.nextLine());

            if (precioVenta.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("El precio de venta no puede ser negativo.");
                continue;
            }

            break;

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un valor numérico válido.");
        }
    }

    while (precioVenta.compareTo(precioCompra) < 0) {

        System.out.println("El precio de venta no puede ser inferior al precio de compra.");

        try {
            System.out.print("Ingrese nuevamente el precio de venta: ");
            precioVenta = new BigDecimal(teclado.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un valor numérico válido.");
        }
    }

    System.out.print("Unidad de medida: ");
    String unidadMedida = teclado.nextLine();

    LocalDate fechaVencimiento = null;

    while (true) {

        System.out.print("Fecha de vencimiento (AAAA-MM-DD, dejar vacío si no aplica): ");
        String fechaIngresada = teclado.nextLine().trim();

        if (fechaIngresada.isEmpty()) {
            break;
        }

        try {
            fechaVencimiento = LocalDate.parse(fechaIngresada);
            break;

        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Fecha no válida. Utilice el formato AAAA-MM-DD.");
        }
    }

    Producto producto = new Producto(
            0,
            idCategoria,
            idProveedor,
            codigo,
            nombre,
            descripcion,
            precioCompra,
            precioVenta,
            unidadMedida,
            fechaVencimiento,
            1
    );

    boolean registrado = productoDAO.registrar(producto);

    if (registrado) {
        System.out.println("\n¡Producto registrado exitosamente!");
    } else {
        System.out.println("\nNo fue posible registrar el producto.");
    }
}

    private static void listarProductos() {

    System.out.println("\n--- LISTADO DE PRODUCTOS ---");

    List<Producto> productos = productoDAO.listar();

    if (productos.isEmpty()) {
        System.out.println("No hay productos registrados.");
        return;
    }

    for (Producto producto : productos) {

        System.out.println("--------------------------------");
        System.out.println("ID: " + producto.getIdProducto());
        System.out.println("Código: " + producto.getCodigo());
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Descripción: " + producto.getDescripcion());
        System.out.println("Precio de compra: " + producto.getPrecioCompra());
        System.out.println("Precio de venta: " + producto.getPrecioVenta());
        System.out.println("Unidad: " + producto.getUnidadMedida());
        System.out.println("Estado: " + producto.getEstado());
    }

    System.out.println("--------------------------------");
}

// Actualizar producto//
private static void actualizarProducto() {

    System.out.println("\n--- ACTUALIZAR PRODUCTO ---");

    System.out.print("Ingrese el ID del producto que desea actualizar: ");
    int idProducto = Integer.parseInt(teclado.nextLine());

    List<Producto> productos = productoDAO.listar();

    Producto productoEncontrado = null;

    for (Producto producto : productos) {
        if (producto.getIdProducto() == idProducto) {
            productoEncontrado = producto;
            break;
        }
    }

    if (productoEncontrado == null) {
        System.out.println("No se encontró un producto con ese ID.");
        return;
    }

    System.out.println("Producto encontrado: " + productoEncontrado.getNombre());

    String nuevoCodigo;

    while (true) {
        System.out.print("Nuevo código: ");
        nuevoCodigo = teclado.nextLine().trim();

        if (nuevoCodigo.isEmpty()) {
            System.out.println("El código del producto es obligatorio.");
            continue;
        }

        if (!nuevoCodigo.equals(productoEncontrado.getCodigo())
                && productoDAO.existeCodigo(nuevoCodigo)) {
            System.out.println("Ya existe otro producto con ese código. Ingrese otro.");
            continue;
        }

        break;
    }

    productoEncontrado.setCodigo(nuevoCodigo);

    String nuevoNombre;

    while (true) {
        System.out.print("Nuevo nombre: ");
        nuevoNombre = teclado.nextLine().trim();

        if (!nuevoNombre.isEmpty()) {
            break;
        }

        System.out.println("El nombre del producto es obligatorio.");
    }

    productoEncontrado.setNombre(nuevoNombre);

    System.out.print("Nueva descripción: ");
    productoEncontrado.setDescripcion(teclado.nextLine());

    BigDecimal nuevoPrecioCompra;
    BigDecimal nuevoPrecioVenta;

    while (true) {
        try {
            System.out.print("Nuevo precio de compra: ");
            nuevoPrecioCompra = new BigDecimal(teclado.nextLine());

            if (nuevoPrecioCompra.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("El precio de compra no puede ser negativo.");
                continue;
             }

            break;

        } catch (NumberFormatException e) {
        System.out.println("Ingrese un valor numérico válido.");
        }
    }

    while (true) {
        try {
            System.out.print("Nuevo precio de venta: ");
            nuevoPrecioVenta = new BigDecimal(teclado.nextLine());

            if (nuevoPrecioVenta.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("El precio de venta no puede ser negativo.");
                continue;
            }

            break;

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un valor numérico válido.");
        }
    }

    while (nuevoPrecioVenta.compareTo(nuevoPrecioCompra) < 0) {

        System.out.println("El precio de venta no puede ser inferior al precio de compra.");

        try {
            System.out.print("Ingrese nuevamente el precio de venta: ");
            nuevoPrecioVenta = new BigDecimal(teclado.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Ingrese un valor numérico válido.");
        }
    }

    productoEncontrado.setPrecioCompra(nuevoPrecioCompra);
    productoEncontrado.setPrecioVenta(nuevoPrecioVenta);

    LocalDate nuevaFechaVencimiento = null;

    while (true) {

        System.out.print("Nueva fecha de vencimiento (AAAA-MM-DD, dejar vacío si no aplica): ");
        String fechaIngresada = teclado.nextLine().trim();

        if (fechaIngresada.isEmpty()) {
            break;
        }

        try {
            nuevaFechaVencimiento = LocalDate.parse(fechaIngresada);
            break;

        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Fecha no válida. Utilice el formato AAAA-MM-DD.");
        }
    }

    productoEncontrado.setFechaVencimiento(nuevaFechaVencimiento);

    boolean actualizado = productoDAO.actualizar(productoEncontrado);

    if (actualizado) {
        System.out.println("\n¡Producto actualizado exitosamente!");
    } else {
        System.out.println("\nNo fue posible actualizar el producto.");
    }
}

// Eliminar Poducto //
private static void eliminarProducto() {

    System.out.println("\n--- ELIMINAR PRODUCTO ---");

    System.out.print("Ingrese el ID del producto que desea eliminar: ");
    int idProducto = Integer.parseInt(teclado.nextLine());

    boolean eliminado = productoDAO.eliminar(idProducto);

    if (eliminado) {
        System.out.println("\n¡Producto eliminado exitosamente!");
    } else {
        System.out.println("\nNo se encontró el producto o no fue posible eliminarlo.");
    }
}

}


