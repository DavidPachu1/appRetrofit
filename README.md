# Catálogo de Productos - Android Retrofit API 

Proyecto desarrollado para poner en práctica el consumo de APIs REST en Android utilizando un stack tecnológico moderno.
La aplicación realiza una petición única a una API de productos y muestra los resultados en una interfaz reactiva.

## Objetivos del Proyecto
* **Consumo de API:** Implementación de un cliente HTTP con **Retrofit**.
* **Arquitectura:** Estructura limpia siguiendo el patrón **MVVM** (Model-View-ViewModel) y patrón Repository.
* **UI Moderna:** Diseño de interfaz declarativa con **Jetpack Compose**.
* **Asincronía:** Manejo de hilos y llamadas de red mediante **Kotlin Coroutines**.

## Stack Tecnológico
* **Lenguaje:** Kotlin
* **Network:** Retrofit 
* **JSON Parsing:** GSON 
* **Arquitectura:** MVVM + Repository
* **UI:** Jetpack Compose
* **Gestión de Imágenes:** Coil

## Estructura del Proyecto
La aplicación se divide en las siguientes capas lógicas:
1. **Data:** Definición de los modelos de datos (DTOs) y la interfaz de la API.
2. **Repository:** Gestión de la fuente de datos (abstracción de la API).
3. **ViewModel:** Manejo del estado de la UI y ejecución de corrutinas para obtener los productos.
4. **UI:** Pantalla principal construida íntegramente con Compose.

## API 
Se utiliza el endpoint público de productos:
`https://peticiones.online/api/products`