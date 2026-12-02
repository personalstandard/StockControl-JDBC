# StockControl-JDBC

## Descripción del proyecto

StockControl-JDBC es un módulo de gestión de productos desarrollado en Java, que permite realizar operaciones de registro, consulta, actualización y eliminación de productos mediante una conexión JDBC a una base de datos MySQL.

El proyecto forma parte del desarrollo del sistema StockControl, orientado a la gestión de inventarios.

## Tecnologías utilizadas

- Java JDK 25.
- Apache Maven 3.10.2.
- MySQL.
- JDBC.
- MySQL Connector/J 9.5.0.
- Visual Studio Code.
- Git y GitHub.

## Funcionalidades implementadas

- Registro de productos en la base de datos.
- Consulta y listado de productos registrados.
- Actualización de la información de los productos.
- Eliminación de productos.
- Validación de códigos únicos.
- Validación de categorías y proveedores existentes durante el registro.
- Validación de precios de compra y venta.
- Validación de fechas de vencimiento.
- Manejo de valores opcionales, como el proveedor y la fecha de vencimiento.
- Conexión a MySQL mediante JDBC.

## Estructura del proyecto

```text
StockControl-JDBC/
├── pom.xml
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── stockcontrol/
        │           ├── conexion/
        │           ├── dao/
        │           ├── modelo/
        │           └── principal/
        └── resources/
            └── (crear aquí db.properties)  
```

La estructura muestra cómo organizamos el código por responsabilidades:

- `conexion`: establece la conexión con MySQL.
- `dao`: contiene las operaciones sobre la base de datos.
- `modelo`: representa los datos del producto.
- `principal`: contiene el menú y el punto de entrada del programa.

## Requisitos previos

Para ejecutar el proyecto se necesita tener instalado:

- Java JDK 25 o superior.
- Apache Maven.
- MySQL Server.
- Un entorno de desarrollo compatible, como Visual Studio Code.

## Configuración de la base de datos

1. Crear una base de datos llamada `gestion_inventario` en MySQL.
2. Verificar que las tablas necesarias para el módulo de productos estén creadas.
3. Crear el archivo `db.properties` dentro de la carpeta `src/main/resources/`.

**Importante:** El archivo `db.properties` debe crearse localmente y no debe publicarse en GitHub, ya que contiene las credenciales de conexión a la base de datos.

El archivo debe contener las siguientes propiedades:

```properties
db.url=jdbc:mysql://localhost:3306/gestion_inventario
db.username=TU_USUARIO
db.password=TU_CONTRASEÑA
```

## Compilación del proyecto

Desde la terminal, ubicada en la carpeta principal del proyecto, ejecutar:

```bash
mvn compile
```

## Ejecución del programa

Para iniciar el menú principal, ejecutar:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=com.stockcontrol.principal.MenuPrincipal"
```

## Control de versiones

El proyecto utiliza Git para el control de versiones y GitHub como plataforma de alojamiento del repositorio remoto.

## Repositorio

[StockControl-JDBC - GitHub](https://github.com/personalstandard/StockControl-JDBC)

## Estado del proyecto

Módulo de gestión de productos desarrollado con Java y conexión a MySQL mediante JDBC.