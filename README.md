# Inventario TIC — SENA ADSO 3186667
Carlos Eliecer Ramírez Romero | GA7-220501096-AA3-EV01

Módulo web de gestión de equipos. Implementación propuesta para el proyecto formativo, con Spring Boot, JPA, H2 y HTML/CSS/JavaScript. Requiere Java 17+ y Maven 3.9+.

## Ejecutar
Desde esta carpeta: `mvn spring-boot:run`. Abrir http://localhost:8080. H2 crea automáticamente la base de datos persistente. Para detener: Ctrl+C. Primera ejecución requiere Internet para descargar dependencias.

## Diseño propuesto
Actor: encargado de inventario. Casos de uso: registrar, consultar, buscar, actualizar y eliminar equipos. Entidad Equipo (id, placa única, nombre, dependencia, estado). Flujo: interfaz → EquipoController → EquipoRepository → H2. Contrastar con los artefactos originales del proyecto antes de entregar.

## Pruebas manuales pendientes de ejecutar
Registrar placa TIC-001; buscar TIC; editar estado; intentar duplicar placa (debe rechazar); eliminar; reiniciar y comprobar persistencia con otro registro.

## GitHub
El repositorio Git local está incluido. Crear repositorio vacío en GitHub, ejecutar `git remote add origin URL_REAL`, `git push -u origin main` y actualizar Enlace_GitHub.txt fuera de esta carpeta. No se ha publicado ni ejecutado la aplicación en el entorno de creación.

Uso académico local: no incluye autenticación ni autorización; no desplegar públicamente sin añadirlas.
