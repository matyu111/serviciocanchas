# Servicio de Canchas - Integracion con Servicio de Reservas usando OpenFeign

## 1) Descripcion de esta forma de comunicacion

Este proyecto usa comunicacion sincrona entre microservicios mediante Spring Cloud OpenFeign.

- El servicio de Canchas actua como cliente HTTP declarativo.
- El servicio de Reservas actua como proveedor de datos de reservas.
- Canchas consume un endpoint remoto de Reservas para consultar reservas asociadas a una cancha.

Ventajas de esta comunicacion:

- Menos codigo repetitivo para llamadas HTTP (no se arma manualmente RestTemplate/WebClient en cada servicio).
- Contratos claros por interfaz Java.
- Configuracion centralizada de URL por propiedades.
- Facil de mantener cuando crecen los servicios.

Flujo implementado:

1. Cliente invoca GET /api/canchas/{id}/reservas en Servicio Canchas.
2. Servicio Canchas usa OpenFeign para llamar a GET /api/reservas/cancha/{canchaId} en Servicio Reservas.
3. Servicio Canchas retorna la lista al cliente.

## 2) Cambios implementados en el proyecto

### Dependencias y configuracion

- Se agrego Spring Cloud OpenFeign en Maven.
- Se incorporo import BOM de Spring Cloud.
- Se habilito OpenFeign con la anotacion EnableFeignClients.
- Se agrego propiedad de configuracion:
  - reservas-service.url=http://localhost:8082

### Nuevos componentes

- Cliente Feign:
  - com.clubdeportivo.serviciocanchas.client.ReservaClient
- DTO para intercambio con Reservas:
  - com.clubdeportivo.serviciocanchas.dto.ReservaDTO

### Cambios en capas existentes

- Servicio:
  - Se agrego metodo listarReservasPorCancha(Long canchaId)
- Controlador:
  - Nuevo endpoint GET /api/canchas/{id}/reservas

## 3) Preparacion del repositorio para publicar en GitHub (Canchas y Reservas)

### Estructura recomendada

Puede publicarse de cualquiera de estas dos formas:

- Opcion A: Dos repositorios separados
  - servicio-canchas
  - servicio-reservas
- Opcion B: Monorepo
  - carpeta /servicio-canchas
  - carpeta /servicio-reservas

Para evaluacion academica normalmente se usa Opcion A.

### Pasos para publicar

1. Crear repositorio remoto para Canchas en GitHub.
2. Crear repositorio remoto para Reservas en GitHub.
3. Desde cada proyecto, ejecutar:
   - git init
   - git add .
   - git commit -m "feat: implementa comunicacion OpenFeign entre Canchas y Reservas"
   - git branch -M main
   - git remote add origin <URL_REPO>
   - git push -u origin main

## 4) URL de GitHub a entregar

Completar y enviar estas dos URLs:

- URL Servicio Canchas: https://github.com/TU_USUARIO/servicio-canchas
- URL Servicio Reservas: https://github.com/TU_USUARIO/servicio-reservas

## 5) Prueba rapida local

1. Levantar Servicio Reservas en puerto 8082.
2. Levantar Servicio Canchas en puerto 8081.
3. Probar endpoint integrado:
   - GET http://localhost:8081/api/canchas/{id}/reservas
