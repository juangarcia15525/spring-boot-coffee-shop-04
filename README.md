# Coffee Shop Spring Boot

Este proyecto es una aplicación básica creada con Spring Boot para simular una cafetería y practicar la inyección de dependencias, la inversión de control y la organización por paquetes.

## Descripción

La aplicación expone un endpoint web que permite pedir un café desde el navegador.

## Objetivos de aprendizaje

Con este proyecto se practica:

- creación de una aplicación básica con Spring Boot
- uso de `@Component`
- uso de `@Service`
- uso de `@RestController`
- inyección de dependencias por constructor
- organización del código en paquetes `controller`, `service` y `model`

## Tecnologías utilizadas

- Java
- Spring Boot
- Maven

## Estructura del proyecto

- `CoffeeShopApplication`: clase principal que arranca la aplicación
- `Coffee`: modelo que representa un café
- `CoffeeMachine`: componente que prepara el café
- `CoffeeShop`: servicio que gestiona el pedido
- `CoffeeController`: controlador que expone el endpoint `/coffee`

## Endpoint disponible

### GET /coffee

Devuelve un mensaje con el café preparado.

### Ejemplo

http://localhost:8080/coffee

Respuesta:

Tu café está listo: Espresso - 1.5€

## Cómo ejecutar el proyecto

1. Abrir el proyecto en IntelliJ IDEA
2. Esperar a que Maven cargue las dependencias
3. Ejecutar la clase `CoffeeShopApplication`
4. Abrir el navegador
5. Probar la URL:

http://localhost:8080/coffee

## Qué he aprendido

Con este proyecto he aprendido a organizar un proyecto Spring Boot con una estructura limpia, separar responsabilidades y usar la inyección de dependencias por constructor.
