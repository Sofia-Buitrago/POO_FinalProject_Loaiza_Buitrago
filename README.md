# Video Game Store

Sistema de gestión interna para una tienda de videojuegos, escrito en Java 25 (OpenJDK 25 LTS) como proyecto final del curso de Programación Orientada a Objetos.

## Integrantes

| Nombre | Código estudiantil | Cuenta de GitHub |
|---|---|---|
| Sofía Buitrago | 74644 | Sofia-Buitrago |
| Santiago Loaiza | 58068 | santiagoloaiza58068-boop |

## Descripción general

El sistema es una **herramienta de uso interno para el personal de la tienda** (empleados y administradores). No es una aplicación de autoservicio para los clientes.

Con él, un empleado puede:

- Administrar las **categorías**, los **videojuegos** (físicos y digitales), los **clientes** y los **empleados**.
- Registrar **ventas** y cancelarlas cuando sea necesario.
- Consultar reportes: ingresos totales, juegos con poco stock y juegos más vendidos.
- Obtener **recomendaciones de reposición** (apoyo a decisiones).
- **Guardar y cargar** todo el estado del programa, y **exportar** reportes a archivos CSV.

Los juegos físicos se controlan por su **stock**. Los juegos digitales se controlan por sus **claves de licencia**.

## Estructura del proyecto

```
src/
├── ui/       Menú de consola (solo interacción con el usuario)
│   ├── Main.java
│   └── ConsoleMenu.java
├── domain/   Modelo y reglas del negocio
│   ├── Store.java
│   ├── Game.java (abstracta)
│   ├── PhysicalGame.java
│   ├── DigitalGame.java
│   ├── Category.java
│   ├── Customer.java
│   ├── Employee.java
│   ├── Sale.java
│   ├── SaleItem.java
│   └── RestockSuggestion.java
└── data/     Persistencia y exportación a CSV
    └── DataManager.java
```

- No se usan bases de datos, frameworks ni librerías externas.
- Los objetos se manejan en memoria únicamente con `ArrayList`.

## Instrucciones para ejecutar

Necesitas tener Java 25 instalado. Desde la carpeta raíz del repositorio:

```bash
mkdir out
javac -d out -sourcepath src src/ui/Main.java
java -cp out ui.Main
```

También funciona desde Visual Studio Code: abre la carpeta del repositorio y ejecuta `Main.java`.

El programa crea estos archivos en la carpeta desde donde se ejecuta:

| Archivo | Contenido |
|---|---|
| `store.dat` | Estado guardado de la tienda (objeto serializado) |
| `games.csv` | Reporte de juegos (se exporta desde el menú) |
| `sales.csv` | Reporte de ventas (se exporta desde el menú) |

## Ejemplo de entrada y salida

La siguiente sesión agrega una categoría, un juego físico, un cliente y un empleado, registra una venta y pide las recomendaciones de reposición. Los menús se acortan con `...`. El programa muestra sus mensajes en inglés, igual que el código.

```
=== Game Store ===
...
Choose an option: 1                      <- Categorías
Choose an option: 1                      <- Agregar categoría
Name: Action
Description: Fast-paced games
Category added with id 1.
...
Choose an option: 2                      <- Juegos
Choose an option: 1                      <- Agregar juego físico
Code: G1
Title: Zelda
Platform: Switch
Base price: 60
Category id: 1
Initial stock: 3
Minimum stock: 2
Physical game added.
...
Choose an option: 3                      <- Clientes
Choose an option: 1
Full name: Ana Lopez
Email: ana@mail.com
Phone: 3000
Customer added with id 1.
...
Choose an option: 4                      <- Empleados
Choose an option: 1
Full name: Luis Perez
Role: Seller
Employee added with id 1.
...
Choose an option: 5                      <- Ventas
Choose an option: 1                      <- Registrar venta
Customer id: 1
Employee id: 1
Game code (Enter to finish): G1
Quantity: 2
Added: Zelda x2
Game code (Enter to finish):
Sale 1 registered. Total: $120.00
...
Choose an option: 6                      <- Reportes y apoyo a decisiones
Choose an option: 4                      <- Recomendaciones de reposición
[HIGH] Zelda (G1) - stock: 1, minimum: 2, sold: 2, suggested order: 5
```

Ejemplo del archivo `games.csv` exportado:

```
code,title,platform,type,category,basePrice,active,units
G1,Zelda,Switch,Physical,Action,60.0,true,1
```

## Diagrama de clases

```mermaid
classDiagram
    class Store {
        -String name
        -List~Game~ games
        -List~Category~ categories
        -List~Employee~ employees
        -List~Customer~ customers
        -List~Sale~ sales
        +Store(String name)
        +getName() String
        +setName(String name) void
        +getGames() List~Game~
        +getCategories() List~Category~
        +getEmployees() List~Employee~
        +getCustomers() List~Customer~
        +getSales() List~Sale~
        +addCategory(Category category) void
        +findCategoryById(int id) Category
        +removeCategory(int id) void
        +addGame(Game game) void
        +findGameByCode(String code) Game
        +searchGamesByTitle(String text) List~Game~
        +deactivateGame(String code) void
        +removeGame(String code) void
        +addEmployee(Employee employee) void
        +findEmployeeById(int id) Employee
        +deactivateEmployee(int id) void
        +getNextEmployeeId() int
        +addCustomer(Customer customer) void
        +findCustomerById(int id) Customer
        +deactivateCustomer(int id) void
        +getNextCustomerId() int
        +getNextSaleId() int
        +registerSale(Sale sale) void
        +findSaleById(int saleId) Sale
        +cancelSale(int saleId) void
        +calculateTotalIncome() double
        +getLowStockGames() List~Game~
        +getTopSellingGames(int limit) List~Game~
        +getRestockSuggestions() List~RestockSuggestion~
    }

    class Game {
        <<abstract>>
        -String code
        -String title
        -String platform
        -double basePrice
        -Category category
        -boolean active
        +Game(String code, String title, String platform, double basePrice, Category category)
        +getCode() String
        +getTitle() String
        +setTitle(String title) void
        +getPlatform() String
        +setPlatform(String platform) void
        +getBasePrice() double
        +setBasePrice(double basePrice) void
        +getCategory() Category
        +setCategory(Category category) void
        +isActive() boolean
        +deactivate() void
        +activate() void
        +isAvailable(int quantity) boolean
        +deliver(int quantity) void
        +getType() String
    }

    class PhysicalGame {
        -int stock
        -int minStock
        +PhysicalGame(String code, String title, String platform, double basePrice, Category category, int stock, int minStock)
        +getStock() int
        +getMinStock() int
        +setMinStock(int minStock) void
        +addStock(int quantity) void
        +isLowStock() boolean
        +isAvailable(int quantity) boolean
        +deliver(int quantity) void
        +getType() String
    }

    class DigitalGame {
        -double downloadSizeGb
        -List~String~ licenseKeys
        +DigitalGame(String code, String title, String platform, double basePrice, Category category, double downloadSizeGb)
        +getDownloadSizeGb() double
        +setDownloadSizeGb(double downloadSizeGb) void
        +getLicenseKeys() List~String~
        +addLicenseKey(String key) void
        +getAvailableKeys() int
        +isAvailable(int quantity) boolean
        +deliver(int quantity) void
        +getType() String
    }

    class Category {
        -int id
        -String name
        -String description
        +Category(int id, String name, String description)
        +getId() int
        +getName() String
        +setName(String name) void
        +getDescription() String
        +setDescription(String description) void
    }

    class Employee {
        -int id
        -String fullName
        -String role
        -boolean active
        +Employee(int id, String fullName, String role)
        +getId() int
        +getFullName() String
        +setFullName(String fullName) void
        +getRole() String
        +setRole(String role) void
        +isActive() boolean
        +deactivate() void
        +activate() void
    }

    class Customer {
        -int id
        -String fullName
        -String email
        -String phone
        -boolean active
        +Customer(int id, String fullName, String email, String phone)
        +getId() int
        +getFullName() String
        +setFullName(String fullName) void
        +getEmail() String
        +setEmail(String email) void
        +getPhone() String
        +setPhone(String phone) void
        +isActive() boolean
        +deactivate() void
        +activate() void
    }

    class Sale {
        -int saleId
        -LocalDate date
        -Customer customer
        -Employee employee
        -List~SaleItem~ items
        -boolean cancelled
        -boolean registered
        +Sale(int saleId, LocalDate date, Customer customer, Employee employee)
        +getSaleId() int
        +getDate() LocalDate
        +getCustomer() Customer
        +getEmployee() Employee
        +getItems() List~SaleItem~
        +isCancelled() boolean
        +isRegistered() boolean
        +markAsRegistered() void
        +addItem(SaleItem item) void
        +calculateTotal() double
        +cancel() void
    }

    class SaleItem {
        -Game game
        -int quantity
        -double unitPrice
        +SaleItem(Game game, int quantity, double unitPrice)
        +getGame() Game
        +getQuantity() int
        +getUnitPrice() double
        +calculateSubtotal() double
    }

    class RestockSuggestion {
        -PhysicalGame game
        -int unitsSold
        -int suggestedQuantity
        -String priority
        +RestockSuggestion(PhysicalGame game, int unitsSold, int suggestedQuantity, String priority)
        +getGame() PhysicalGame
        +getUnitsSold() int
        +getSuggestedQuantity() int
        +getPriority() String
    }

    Game <|-- PhysicalGame
    Game <|-- DigitalGame

    Store "1" --> "0..*" Category : tiene
    Store "1" --> "0..*" Game : vende
    Store "1" --> "0..*" Employee : emplea
    Store "1" --> "0..*" Customer : atiende
    Store "1" --> "0..*" Sale : registra
    Store "1" --> "0..*" RestockSuggestion : recomienda

    Game "0..*" --> "1" Category : pertenece a
    Sale "0..*" --> "1" Customer : comprada por
    Sale "0..*" --> "1" Employee : hecha por
    Sale "1" --> "1..*" SaleItem : contiene
    SaleItem "0..*" --> "1" Game : se refiere a
    RestockSuggestion "0..*" --> "1" PhysicalGame : sobre
```

`Game` es abstracta: un juego siempre es físico o digital.

## Entidades, CRUD y restricciones

| Entidad | Crear | Consultar | Modificar | Eliminar |
|---|---|---|---|---|
| **Category** | Sí | Listar y buscar por id | Nombre y descripción | Solo si **ningún juego la usa** (si no, la tienda lo rechaza) |
| **Game** (físico / digital) | Sí | Listar, buscar por código y buscar por título | Título, plataforma, precio base, categoría, stock mínimo o tamaño de descarga. Agregar stock o claves de licencia | Solo si **nunca se vendió**. Si tiene ventas, se **desactiva** (y se puede activar de nuevo) |
| **Customer** | Sí | Listar y buscar por id | Nombre, correo y teléfono | Nunca se elimina: **desactivar / activar** |
| **Employee** | Sí | Listar y buscar por id | Nombre y cargo | Nunca se elimina: **desactivar / activar** |
| **Sale** | Registrar | Listar y buscar por id | **No se permite** (es un registro histórico) | **No se permite**: la venta se **cancela** y se conserva en el historial |

Las demás clases del dominio no tienen CRUD propio:

- Store: es la clase central que administra a las demás entidades. No es un dato que se cree, modifique o elimine desde el menú.
- SaleItem: es una línea de la venta. Se crea junto con la Sale y no se modifica ni se elimina por separado.
- RestockSuggestion: la tienda la calcula cada vez que se solicita, no se guarda ni se administra.
- PhysicalGame y DigitalGame: se administran dentro de la entidad Game.


### Reglas del negocio

- Una venta necesita al menos un ítem, un cliente **activo** y un empleado **activo**, y solo se pueden vender juegos **activos**.
- La tienda primero verifica que cada juego tenga unidades suficientes y solo después las entrega. Una venta nunca queda entregada a medias.
- El **precio unitario se guarda en cada ítem de la venta**, así el historial no cambia si luego cambia el precio del juego.
- Cuando una venta está registrada, sus ítems no se pueden cambiar. La única corrección permitida es **cancelarla**.
- Al cancelar una venta, las copias de los juegos **físicos** vuelven al stock. Las claves de licencia de los juegos **digitales** **no** se devuelven, porque el cliente ya las recibió.
- Las ventas canceladas no cuentan en los ingresos totales, en los juegos más vendidos ni en las recomendaciones de reposición.
- Los juegos, clientes y empleados que tienen historial nunca se eliminan, así ninguna venta queda apuntando a un objeto borrado.
- Los ids de categorías, clientes, empleados y ventas los asigna el sistema. Los códigos de los juegos deben ser únicos.

## Apoyo a decisiones: recomendaciones de reposición

La opción **Reports and decision support → Restock recommendations** usa reglas sencillas sobre los datos de la tienda (sin librerías externas):

1. Solo se consideran los **juegos físicos activos** con stock **igual o menor al mínimo**.
2. La prioridad es **HIGH** si no hay stock o si el juego se vende rápido (las unidades vendidas son al menos el stock mínimo). En otro caso es **MEDIUM**.
3. La cantidad sugerida lleva el stock hasta **el doble del mínimo**. Para prioridad HIGH se suman las **unidades ya vendidas** para cubrir la demanda.
4. Las recomendaciones HIGH se muestran primero.

## Persistencia y CSV

- **Serialización (persistencia principal):** `DataManager` guarda todo el objeto `Store` en `store.dat` con `ObjectOutputStream` y lo carga con `ObjectInputStream`. Los datos se cargan al iniciar el programa, y el menú pregunta si se quiere guardar antes de salir.
- **Exportación a CSV:** desde el menú *Data (save, load, export CSV)* se pueden exportar los juegos y las ventas a `games.csv` y `sales.csv`, con encabezados de columnas. La importación desde CSV no se implementó (es opcional).
