# Sistema de Inventario Web — GA7-220501096-AA2-EV02

Aplicación web académica para administrar productos de inventario mediante **Java, Jakarta Servlets, JSP, JDBC y SQLite**. El proyecto reutiliza el modelo de producto y las operaciones CRUD desarrolladas en la evidencia AA2-EV01, incorporando una capa web.

## Requisitos

- JDK 17 o superior. El equipo de desarrollo puede usar Java 25.
- Apache Maven 3.9 o superior.
- Apache Tomcat 11.0.x (requiere Java 17 o superior).
- Navegador web moderno.

Tomcat 11 implementa Jakarta Servlet 6.1 y Jakarta Pages 4.0. Por ello, el código importa clases `jakarta.servlet.*` y no `javax.servlet.*`.

## Estructura principal

```text
SistemaInventario_AA2_EV02/
├── pom.xml
├── ENLACE_REPOSITORIO.txt
├── src/main/java/com/sena/inventario/
│   ├── dao/ProductoDAO.java
│   ├── database/ConexionBD.java
│   ├── model/Producto.java
│   └── web/ProductoServlet.java
└── src/main/webapp/
    ├── index.jsp
    ├── css/estilos.css
    └── WEB-INF/vistas/
        ├── productos.jsp
        ├── formulario.jsp
        └── detalle.jsp
```

## Compilar el proyecto

Abre una terminal en la carpeta que contiene `pom.xml` y ejecuta:

```powershell
mvn clean package
```

Si Windows no reconoce `mvn` en una terminal nueva, agrega Maven al `Path` de esa sesión:

```powershell
$env:Path += ";C:/Maven/apache-maven-3.10.2/bin"
```

El archivo desplegable se generará en:

```text
target/sistema-inventario-web.war
```

## Ejecutar en Apache Tomcat 11

1. Descarga y descomprime Apache Tomcat 11 en una carpeta local, por ejemplo `C:/Tomcat11`.
2. Asegúrate de que Tomcat utilice el JDK instalado. Puedes verificarlo con `java -version`.
3. Compila el proyecto con `mvn clean package`.
4. Copia `target/sistema-inventario-web.war` a `C:/Tomcat11/webapps/`.
5. Ejecuta `C:/Tomcat11/bin/startup.bat`.
6. Abre en el navegador `http://localhost:8080/sistema-inventario-web/`.
7. Para detener Tomcat, ejecuta `C:/Tomcat11/bin/shutdown.bat`.

Si el puerto 8080 está ocupado, revisa la configuración del conector en `conf/server.xml` o detén el servicio que lo está utilizando.

## Base de datos

La aplicación crea automáticamente la tabla `productos` al iniciar el Servlet. Por defecto, SQLite almacena la base de datos en:

```text
%USERPROFILE%\.sena-inventario\inventario-web.db
```

La ruta se puede cambiar al iniciar Tomcat configurando la propiedad Java `-Dsena.inventario.db=C:/ruta/inventario.db`. La base de datos local no se incluye en Git para evitar publicar datos de prueba o información personal.

## Funcionalidades

- Registrar productos.
- Listar productos.
- Consultar el detalle de un producto.
- Actualizar productos.
- Eliminar productos con confirmación del navegador.
- Validar nombre obligatorio, cantidad entera no negativa y precio numérico no negativo.

## Uso de métodos HTTP y JSP

| Elemento | Uso en el proyecto |
|---|---|
| GET `/productos` | Lista productos. |
| GET `/productos?accion=nuevo` | Presenta el formulario de registro. |
| GET `/productos?accion=ver&id=1` | Consulta un producto. |
| GET `/productos?accion=editar&id=1` | Presenta el formulario de edición. |
| POST `accion=guardar` | Inserta o actualiza un producto. |
| POST `accion=eliminar` | Elimina un producto. |
| JSP | Renderiza listado, formulario y detalle. |

## Control de versiones

El proyecto debe publicarse en un repositorio GitHub público independiente para la evidencia EV02. El enlace final debe registrarse en `ENLACE_REPOSITORIO.txt` antes de crear el ZIP de entrega.
