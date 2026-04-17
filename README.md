# Sistema de Inventario con CQRS

## Descripción

Este proyecto implementa el patrón arquitectónico **CQRS (Command Query Responsibility Segregation)** con Spring Boot para la gestión de inventario.

CQRS separa las operaciones de:

- **Escritura (Commands)** → crean o modifican datos
- **Lectura (Queries)** → consultan información

El objetivo es demostrar una arquitectura con responsabilidades separadas, bajo acoplamiento y mejor organización del sistema.

---

## Arquitectura

El proyecto está dividido en dos lados principales:

### Command Side
Encargado de modificar el estado del sistema.

Incluye:

- `AgregarProductoCommand`
- `ActualizarStockCommand`
- `AgregarProductoHandler`
- `ActualizarStockHandler`
- `ProductoWriteRepository`

Función:
- Crear productos
- Aumentar o reducir stock

---

### Query Side
Encargado de consultar información.

Incluye:

- `BuscarProductoQuery`
- `ListarProductosQuery`
- `BuscarProductoQueryHandler`
- `ListarProductosQueryHandler`
- `ProductoReadRepository`
- `ProductoView`

Función:
- Buscar producto por id
- Listar todos los productos
- Listar solo productos disponibles

---

## Dominio

Contiene la lógica de negocio principal:

- `Producto`
- `ProductoId`

La entidad `Producto` valida:

- nombre obligatorio
- categoría obligatoria
- precio mayor a cero
- stock inicial no negativo
- stock suficiente al reducir

---

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Maven
- Spring Web
- Validation
- IntelliJ IDEA
- Postman

---

## Estructura del proyecto

```text
com.example.cqrsinventario
├── command
│   ├── handler
│   └── repository
├── query
│   ├── handler
│   └── repository
├── domain
│   ├── entity
│   └── valueobject
├── controller
├── dto
└── config
Ejecución
En IntelliJ
Ejecutar la clase:

CqrsinventarioApplication
Con Maven
mvn spring-boot:run
Servidor:

http://localhost:8080
Endpoints
1. Crear producto
POST

/api/inventario/productos
Body:

{
  "nombre": "Mouse",
  "categoria": "Tecnologia",
  "precioUnitario": 50,
  "stockInicial": 10
}
Respuesta:

{
  "productoId": "uuid-generado"
}
2. Buscar producto por id
GET

/api/inventario/productos/{id}
3. Listar productos
GET

/api/inventario/productos
4. Listar solo disponibles
GET

/api/inventario/productos?soloDisponibles=true
5. Actualizar stock
PATCH

/api/inventario/productos/{id}/stock
Body:

{
  "delta": -2,
  "motivo": "venta"
}
o

{
  "delta": 5,
  "motivo": "ajuste"
}
Respuesta:

{
  "mensaje": "Stock actualizado correctamente"
}
Pruebas realizadas en Postman
Se verificó correctamente:

creación de productos

búsqueda por id

listado de productos

filtrado de disponibles

actualización de stock

validaciones de errores

Evidencias
Se incluyen capturas de:

proyecto ejecutándose en IntelliJ

POST exitoso

GET por id funcionando

GET listar funcionando

PATCH de stock funcionando

respuestas JSON en Postman

Principios aplicados
CQRS

separación de responsabilidades

command side separado de query side

dominio rico

validaciones de negocio

bajo acoplamiento

Conclusión
Se implementó correctamente una solución basada en CQRS para un sistema de inventario, separando lectura y escritura en componentes distintos, lo que mejora la claridad, mantenibilidad y escalabilidad del backend.

Autor
Moises