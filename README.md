# Laboratorio JPA – Relación Competitor-Producto

La relación `@OneToMany` en la entidad `Competitor` permite que un competidor tenga varios productos asociados.  

En la base de datos, esto se refleja en la tabla `Producto` con una columna `competitor_id` que actúa como **clave foránea**.  

De esta forma, se establece la relación de **uno a muchos** entre `Competitor` y `Producto`.
