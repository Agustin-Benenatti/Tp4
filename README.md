# TP4 - Sistema de Gestión de Productos (Android)

Este proyecto es una aplicación nativa para Android desarrollada en **Java** bajo una arquitectura modular por funcionalidades. Permite la administración de un catálogo de productos utilizando componentes modernos de Android Jetpack.

## 🚀 Funcionalidades

* **Registro de Productos**: Interfaz modular para el alta de nuevos artículos a través de `CargarFragment`.
* **Visualización en Lista**: Despliegue de productos en un `RecyclerView` gestionado por `ListarFragment`.
* **Navegación por Pestañas**: Uso de `BottomNavigationView` en la actividad principal para alternar entre las secciones.
* **Confirmación de Salida**: Diálogo interactivo para prevenir el cierre accidental de la aplicación.

## 🏗️ Arquitectura y Organización

El proyecto implementa el patrón **MVVM (Model-View-ViewModel)** con una estructura de paquetes organizada por responsabilidad y características:

* **`MainActivity`**: Punto de entrada y controlador principal de la navegación.
* **`ui/`**: Organizado por módulos funcionales:
    * **`cargar/`**: Contiene la lógica y vista para la inserción de datos (`CargarFragment`, `CargarViewModel`).
    * **`listar/`**: Contiene la lógica y vista para la visualización de datos (`ListarFragment`, `ListarViewModel`).
* **`adapter/`**: `ProductoAdapter` para la vinculación de datos en listas.
* **`model/`**: Entidad `Producto` que define la estructura de los datos.

## 🛠️ Stack Tecnológico

* **Lenguaje**: Java
* **Arquitectura**: MVVM con navegación basada en Fragments.
* **UI Components**: Material Design, ViewBinding, RecyclerView, Bottom Navigation.
* **Manejo de Datos**: `java.math.BigDecimal` para garantizar precisión en los precios de los productos.

## 📦 Modelo de Datos

| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `codigo` | `String` | Identificador único del producto. |
| `descripcion` | `String` | Nombre o detalle del artículo. |
| `precio` | `BigDecimal` | Valor monetario con precisión decimal. |

## ⚙️ Instalación

1. Clona el repositorio.
2. Abre el proyecto en **Android Studio**.
3. Sincroniza los archivos de **Gradle**.
4. Ejecuta en un dispositivo o emulador (API 24+ recomendado).


## Integrantes 👨‍💻​ 

- [Tomas Agustin Suarez](https://github.com/Tomas-Suarez)
- [Carlos Benenatti](https://github.com/CarlosBe-hub)
- [Agustin Benenatti](https://github.com/Agustin-Benenatti)
