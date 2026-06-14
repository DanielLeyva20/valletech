# ValleTech – Sistema de Gestión de Productos

Aplicación Desktop Java (Swing + MySQL + JasperReports)

---

## Pasos para ejecutar en IntelliJ IDEA

### 1. Ejecutar el SQL en MySQL
Abre MySQL Workbench (o cualquier cliente) y ejecuta el archivo:
```
database.sql
```
Esto crea la base de datos `valletech_db`, las tablas y el usuario `admin/1234`.

### 2. Abrir el proyecto en IntelliJ
- File → Open → selecciona la carpeta `valletech`
- IntelliJ detectará el `pom.xml` automáticamente
- Espera a que descargue las dependencias Maven (barra inferior)

### 3. Configurar la contraseña MySQL
Si tu MySQL tiene contraseña, edita:
```
src/main/java/com/valletech/util/ConexionDB.java
```
Cambia la línea:
```java
private static final String PASSWORD = "";   // ← pon tu contraseña aquí
```

### 4. Ejecutar
- Abre `src/main/java/com/valletech/Main.java`
- Clic derecho → **Run 'Main'**
- Usuario: `admin`  |  Contraseña: `1234`

---

## Estructura del proyecto

```
valletech/
├── pom.xml                          ← dependencias Maven
├── database.sql                     ← script de base de datos
├── README.md
└── src/main/
    ├── java/com/valletech/
    │   ├── Main.java                ← punto de entrada
    │   ├── util/ConexionDB.java     ← conexión MySQL
    │   ├── model/Producto.java      ← entidad Producto
    │   ├── dao/ProductoDAO.java     ← CRUD + login
    │   └── ui/
    │       ├── LoginFrame.java      ← pantalla de login
    │       ├── DashboardFrame.java  ← menú principal
    │       ├── ProductosFrame.java  ← CRUD con JTable
    │       └── ReporteFrame.java    ← JasperReports + PDF
    └── resources/
        └── reportes/
            └── productos.jrxml     ← plantilla del reporte
```

---

## Credenciales por defecto
| Campo    | Valor          |
|----------|----------------|
| Usuario  | admin          |
| Password | 1234           |
| BD       | valletech_db   |
| Host     | localhost:3306 |

---

## Funcionalidades implementadas
- **Login** → valida contra tabla `usuarios` en MySQL
- **Dashboard** → 3 opciones: Gestión de Productos / Reportes / Cerrar Sesión
- **CRUD Productos** → Nuevo, Guardar, Modificar, Eliminar, Buscar, Mostrar todos
- **JTable** → lista todos los productos con columnas ID/Nombre/Categoría/Precio/Stock
- **Reporte JasperReports** → se compila en tiempo de ejecución desde el `.jrxml`
- **Exportar PDF** → guarda el reporte como `.pdf` en la ruta que elijas
