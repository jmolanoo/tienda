# Tienda La Doña — Plataforma E-commerce y Panel Administrativo

Aplicación web full stack monolítica desarrollada en Java 21 y Spring Boot 3.5 para gestionar una tienda virtual con catálogo por categorías, variantes de producto, carrito de compras, pedidos y panel de administración.

---

## Problema que resuelve

Permite a un negocio publicar su catálogo de productos con múltiples variantes, recibir pedidos de clientes registrados mediante carrito de compras y administrar inventario, categorías, órdenes y usuarios desde un panel centralizado sin depender de plataformas de terceros.

## Funcionalidades principales

- **Catálogo y tienda pública:** página de inicio con carrusel y categorías, búsqueda con filtros (`search`), vista de detalle de producto con selector dinámico de variantes y carrito de compras.
- **Autenticación y recuperación de cuenta:** registro de usuarios, inicio de sesión con Spring Security y flujo de recuperación de contraseña con verificación de código enviado por correo (`forgot-password`, `verify-code`, `reset-password`).
- **Panel administrativo:**
  - Gestión de inventario y creación/edición de productos con variantes.
  - Seguimiento y detalle de pedidos (`orders`, `order-details`).
  - Administración de usuarios (`users`).

## Stack tecnológico

- **Lenguaje:** Java 21
- **Backend:** Spring Boot 3.5.6, Spring Web, Spring Security, Spring Data JPA (Hibernate), Spring Validation, Spring Mail (SMTP), Apache Commons Text, Lombok
- **Vistas / Frontend:** Thymeleaf, Bootstrap 5, CSS personalizado, JavaScript
- **Base de datos:** MySQL
- **Construcción:** Maven (`mvnw` / `pom.xml`)

## Estructura del proyecto

```text
src/main/
├── java/com/tiendaladona/tienda/
│   ├── config/        # Configuración de Spring Security
│   ├── controllers/   # StoreController, AuthController, AdminController
│   ├── models/        # Product, ProductVariant, Category, Cart, CartItem, Order, OrderDetail, User
│   ├── repositories/  # Repositorios Spring Data JPA
│   └── services/      # CartService, ProductService, UserService, LayoutService, DataInitializer
└── resources/
    ├── templates/     # Vistas Thymeleaf (store, auth, admin, components, modals)
    ├── static/        # Bootstrap, CSS, scripts JS e imágenes
    └── application.properties
```

## Instalación y ejecución local

1. **Requisitos previos:** Java 21+, MySQL 8+ y Maven (o el wrapper `./mvnw`).
2. **Base de datos:** crear la base de datos en MySQL:
   ```sql
   CREATE DATABASE tienda CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
3. **Variables de entorno:** `src/main/resources/application.properties` lee las credenciales desde variables de entorno (con valores por defecto locales para DB):
   ```bash
   export DB_URL="jdbc:mysql://localhost:3306/tienda"
   export DB_USERNAME="root"
   export DB_PASSWORD="tu_password"
   export MAIL_USERNAME="tu_correo@gmail.com"
   export MAIL_PASSWORD="tu_app_password"
   ```
4. **Ejecutar la aplicación:**
   ```bash
   ./mvnw spring-boot:run
   ```
   Luego abre `http://localhost:8080` en el navegador.

## Contribución individual

Proyecto independiente desarrollado **100% de forma individual desde cero** para un cliente real, cubriendo análisis funcional, modelado de base de datos, backend en Spring Boot, seguridad, envíos de correo y frontend en Thymeleaf/Bootstrap.

## Capturas / Demo

*(Pendiente agregar capturas de ejecución en vivo del catálogo, carrito y panel de administración.)*

## Limitaciones y mejoras futuras

- Añadir suite de pruebas automatizadas para servicios de carrito, pedidos y autenticación.
- Incorporar pasarela de pagos en línea y almacenamiento externo para imágenes de productos.
- Cambiar `spring.jpa.hibernate.ddl-auto` de `create-drop` a migraciones controladas (Flyway/Liquibase) para entornos productivos.
