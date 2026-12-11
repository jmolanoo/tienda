<picture>
  <source media="(prefers-color-scheme: dark)" srcset="./docs/assets/banner-dark.svg">
  <source media="(prefers-color-scheme: light)" srcset="./docs/assets/banner-light.svg">
  <img src="./docs/assets/banner-dark.svg" alt="Tienda La Doña — E-Commerce & Admin Platform" width="100%">
</picture>

<p align="left">
  <img src="https://img.shields.io/badge/Java-21-1E3A8A?style=flat-square" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Spring_Boot-3.5.6-0F766E?style=flat-square" alt="Spring Boot 3.5.6"/>
  <img src="https://img.shields.io/badge/Database-MySQL_8-0EA5E9?style=flat-square" alt="MySQL 8"/>
  <img src="https://img.shields.io/badge/Auth-Spring_Security_%2B_OTP_SMTP-0F172A?style=flat-square" alt="Spring Security + OTP"/>
</p>

> **Plataforma e-commerce full-stack desarrollada desde cero para cliente real**, con catálogo por categorías, selector dinámico de variantes, carrito persistente, flujo de recuperación de cuenta mediante código OTP por correo SMTP y panel administrativo integral.

<p align="center">
  <img src="./docs/assets/showcase-cover.svg" alt="Arquitectura visual de catálogo, OTP SMTP y panel administrativo de Tienda La Doña" width="92%">
</p>

---

## Alcance Funcional y Métricas Verificadas

- **Autoría:** Desarrollo independiente **100% individual desde cero** para cliente real.
- **Superficie de aplicación:** `3` controladores (`StoreController`, `AuthController`, `AdminController`), `5` servicios de dominio (`CartService`, `ProductService`, `UserService`, `LayoutService`, `DataInitializer`), `8` entidades JPA y `8` repositorios Spring Data JPA.
- **Tienda pública:** página inicial con carrusel y categorías, buscador con filtros (`search`), detalle de producto con variantes dinámicas (`ProductVariant`) y carrito persistente por usuario.
- **Seguridad y recuperación OTP:** registro, inicio de sesión protegido con Spring Security y flujo multi-paso de restablecimiento de contraseña vía código temporal enviado por correo (`forgot-password` → `verify-code` → `reset-password` con `Spring Mail`).
- **Panel administrativo:** CRUD de productos y variantes, control de inventario, gestión de órdenes (`orders`, `order-details`) y administración de usuarios (`users`).

---

## Arquitectura del Sistema

```mermaid
flowchart LR
  Browser["Navegador Web (Thymeleaf + Bootstrap 5)"] --> Sec["Spring Security (SecurityConfig)"]
  Sec --> StoreCtrl["StoreController"]
  Sec --> AuthCtrl["AuthController"]
  Sec --> AdminCtrl["AdminController"]
  StoreCtrl --> Svc["Servicios (Cart, Product, Layout)"]
  AuthCtrl --> UserSvc["UserService + Spring Mail (SMTP)"]
  AdminCtrl --> Svc
  Svc --> JPA["Repositorios Spring Data JPA (8)"]
  UserSvc --> JPA
  JPA --> DB[("MySQL 8 (8 Entidades)")]
```

### Flujo de Recuperación de Cuenta con Código OTP (SMTP)

```mermaid
sequenceDiagram
  autonumber
  actor U as Usuario
  participant AC as AuthController
  participant US as UserService
  participant Mail as Spring Mail (SMTP)
  participant DB as MySQL

  U->>AC: POST /forgot-password (email)
  AC->>US: Genera código OTP temporal
  US->>DB: Persiste código y expiración en User
  US->>Mail: Envía correo con código de verificación
  Mail-->>U: Entrega código OTP
  U->>AC: POST /verify-code (email + código)
  AC->>US: Valida código y vigencia
  U->>AC: POST /reset-password (nueva contraseña)
  AC->>US: Cifra contraseña (BCrypt) y actualiza en DB
```

### Modelo de Datos Principal

```mermaid
erDiagram
  CATEGORY ||--o{ PRODUCT : agrupa
  PRODUCT ||--o{ PRODUCT_VARIANT : define
  USER ||--o| CART : posee
  CART ||--o{ CART_ITEM : contiene
  PRODUCT_VARIANT ||--o{ CART_ITEM : referencia
  USER ||--o{ ORDER : realiza
  ORDER ||--o{ ORDER_DETAIL : detalla
  PRODUCT_VARIANT ||--o{ ORDER_DETAIL : factura
```

---

## Decisiones de Ingeniería y Trade-offs

| Decisión Técnica | Alternativa Descartada | Justificación | Trade-off Asumido |
| :--- | :--- | :--- | :--- |
| **Spring Boot + Thymeleaf SSR + Bootstrap 5** | SPA React separada con doble despliegue | Menor costo operativo para el cliente real, sesión server-side unificada con Spring Security y entrega rápida en una sola pieza desplegable | Menor interactividad SPA; migración futura a API REST requeriría desacoplar vistas |
| **Entidad separada `ProductVariant`** | Atributos planos en `Product` | Permite manejar múltiples presentaciones/precios/stock por producto sin duplicar fichas base en catálogo ni en `OrderDetail` | Mayor número de joins en consultas de carrito y órdenes |
| **Credenciales por variables de entorno** | Valores fijos en `application.properties` | Evita exposición de secretos de MySQL y SMTP en el repositorio público | Requiere definir `DB_*` y `MAIL_*` antes del arranque en producción |

---

## Estructura del Código

```text
src/main/
├── java/com/tiendaladona/tienda/
│   ├── config/        # SecurityConfig
│   ├── controllers/   # StoreController, AuthController, AdminController
│   ├── models/        # User, Category, Product, ProductVariant, Cart, CartItem, Order, OrderDetail
│   ├── repositories/  # 8 interfaces Spring Data JPA
│   └── services/      # CartService, ProductService, UserService, LayoutService, DataInitializer
└── resources/
    ├── templates/     # Vistas Thymeleaf (store, auth, admin, components, modals)
    ├── static/        # Bootstrap 5, CSS, JS e imágenes
    └── application.properties
```

---

## Quickstart Local

1. **Requisitos previos:** Java 21+, MySQL 8+ y Maven (o el wrapper `./mvnw`).
2. **Crear base de datos:**
   ```sql
   CREATE DATABASE tienda CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
3. **Configurar variables de entorno:**
   ```bash
   export DB_URL="jdbc:mysql://localhost:3306/tienda"
   export DB_USERNAME="root"
   export DB_PASSWORD="tu_password"
   export MAIL_USERNAME="tu_correo@gmail.com"
   export MAIL_PASSWORD="tu_app_password"
   ```
4. **Ejecutar:**
   ```bash
   ./mvnw spring-boot:run
   ```
   Disponible en `http://localhost:8080`.

---

## Limitaciones Conocidas y Roadmap

- Incorporar suite de pruebas unitarias y de integración (`JUnit 5` + `MockMvc`) sobre `CartService`, órdenes y flujo OTP.
- Migrar `spring.jpa.hibernate.ddl-auto` de `create-drop` a migraciones versionadas con Flyway/Liquibase para despliegues continuos.
- Añadir almacenamiento de imágenes en objeto (S3/Cloudinary) y pasarela de pagos en línea.
