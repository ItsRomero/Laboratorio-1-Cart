# Carrito de Compras API  
Sistema Backend con Spring Boot

---

## Descripción general

Este proyecto es una API REST desarrollada en Spring Boot que implementa un sistema de carrito de compras. Permite la gestión de productos, creación de carritos y administración de los artículos dentro de cada carrito.

La arquitectura es monolítica estructurada en capas, siguiendo buenas prácticas de desarrollo backend, separación de responsabilidades y uso de DTOs para la transferencia de datos.

---

## Tecnologías utilizadas

- Java 26  
- Spring Boot 4.0.6  
- Spring Data JPA  
- MySQL  
- Gradle (Groovy)
- Arquitectura monolítica  
- API REST  

---

## Arquitectura del sistema

### Controladores (Controller Layer)

Responsables de exponer los endpoints REST.

- CartController  
- ProductController  

Su función es recibir solicitudes HTTP y delegarlas a la capa de servicio.

---

### Servicios (Service Layer)

Contienen toda la lógica de negocio del sistema.

Funciones principales:
- Creación de carritos  
- Agregado de productos  
- Validación de stock  
- Manejo de cantidades  
- Control de reglas del negocio  

---

### Repositorios (Repository Layer)

Encargados del acceso a la base de datos mediante Spring Data JPA.

- CartRepository  
- ProductRepository  
- CartItemRepository  

---

### DTOs (Data Transfer Objects)

Se utilizan para comunicar datos entre cliente y servidor sin exponer entidades directamente.

**AddProductRequestDTO**
- productId  
- quantity  

**CartDTO**
- cartId  
- status  
- items  

**CartItemDTO**
- productId  
- productName  
- quantity  
- subtotal  

---

## Flujo del sistema

### Creación del carrito
Se genera un carrito vacío que servirá como contenedor de productos.

---

### Agregar productos al carrito

El cliente envía:
- ID del producto  
- Cantidad  

El sistema:
- Valida existencia del producto  
- Verifica stock disponible  
- Si el producto ya existe, actualiza cantidad  
- Si no existe, lo agrega al carrito  

---

### Consulta del carrito

Se devuelve:
- Productos agregados  
- Cantidades  
- Subtotales  
- Estado del carrito  

---

## Base de datos

Se utiliza MySQL.

Tablas:
- cart  
- product  
- cart_item  

Relaciones:
- Un carrito tiene múltiples items  
- Cada item pertenece a un producto  

---

## Endpoints

### Carrito

- POST /api/cart → Crear carrito  
- GET /api/cart/{id} → Obtener carrito  
- POST /api/cart/{id}/add → Agregar producto  

---

### Productos

- POST /api/products → Crear producto  
- GET /api/products → Listar productos  
- GET /api/products/{id} → Obtener producto  

---

## Ejemplo request

```json
{
  "productId": 1,
  "quantity": 2
}

### Estructura del proyecto

```text
src/main/java
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 └── config

## Configuración

### application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cartdb
spring.datasource.username=root
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
