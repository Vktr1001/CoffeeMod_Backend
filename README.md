# CoffeeMod API (1001 Labs)

Backend de la tienda CoffeeMod con **Spring Boot**, **Spring Data JPA** y **MySQL**. Tarea 12: estructura base de la API conectada a la base de datos de la Tarea 11.

## Estructura

```
src/main/java/org/generation/coffeemod/
├── CoffeemodApiApplication.java
├── models/         12 entidades JPA (una por tabla)
└── repositories/   12 repositorios (interfaces que extienden JpaRepository)
```

| Entidad | Tabla | Relaciones |
|---|---|---|
| Rol | roles | |
| EstadoPedido | estados_pedido | |
| Accion | acciones | |
| Categoria | categorias | |
| Marca | marcas | |
| Producto | productos | Categoria, Marca |
| Usuario | usuarios | Rol |
| Direccion | direcciones | Usuario |
| Pedido | pedidos | Usuario, Direccion, EstadoPedido |
| DetallePedido | detalle_pedido | Pedido, Producto |
| BitacoraCambio | bitacora_cambios | Usuario, Producto, Accion |
| MensajeContacto | mensajes_contacto | |

Cada repositorio extiende `JpaRepository<Entidad, Long>`, así que ya trae el CRUD (`findAll`, `findById`, `save`, `deleteById`...). Extras: `ProductoRepository.findBySku`, `ProductoRepository.findByActivoTrue` y `UsuarioRepository.findByCorreo`.

Los controllers y services se agregan en la Tarea 13.

## Cómo correrlo

1. Tener MySQL encendido con la base `coffeemod` creada (scripts de la Tarea 11).
2. Abrir el proyecto en IntelliJ y esperar a que sincronice Gradle.
3. En **Run → Edit Configurations → Environment variables** agregar `DB_PASSWORD=tu_contraseña_de_mysql` (y `DB_USER` si no usas root). La contraseña nunca se sube al repo.
4. Correr `CoffeemodApiApplication`. Si en la consola sale `Started CoffeemodApiApplication` sin errores, la conexión funciona.
