# Sistema de Gestión de Contenido Audiovisual

## Información del Estudiante
* **Nombre:** Adriel Ochoa
* **Universidad:** Universidad Politécnica Salesiana (Sede Cuenca)
* **Carrera:** Computación / Ingeniería de Sistemas
* **Asignatura:** Programación Orientada a Objetos
* **Unidad:** 4 - Programación Limpia y Refactorización

## Descripción del Proyecto
Este proyecto consiste en la refactorización y ampliación de un sistema de gestión de contenidos audiovisuales. El objetivo principal fue transformar un código básico en una aplicación profesional aplicando **Persistencia de Datos**, **Arquitectura MVC**, **Principios SOLID** y **Pruebas Unitarias**.

---

## 1. Informe de Cambios Realizados

Siguiendo estrictamente la rúbrica de la Tarea #1, se implementaron las siguientes etapas:

### Etapa 1: Manejo de Archivos
* Se creó el paquete `ec.edu.ups.poo.datos`.
* Se implementó la clase `GestionArchivos.java` para manejar la lectura y escritura de datos en formato CSV (`contenidos.csv`).
* **Capacidad de Lectura:** El sistema ahora es capaz de identificar e inicializar objetos de tipo **Película, Serie de TV, Documental**, y reconocer registros de **Actores** e **Investigadores** dentro del archivo.

### Etapa 2 y 3: Código Limpio y SOLID
* **Refactorización:** Se eliminó código muerto y se aplicaron nombres descriptivos a variables y métodos.
* **Single Responsibility Principle (SRP):** Se eliminó la lógica de impresión (`System.out.println`) de las clases del Modelo (`Pelicula`, `Serie`, etc.). Ahora estas clases solo gestionan datos.
* **Open/Closed Principle (OCP):** Uso de la clase abstracta `ContenidoAudiovisual` para permitir la extensión sin modificar la base.

### Etapa 4: Implementación del Patrón MVC
El código fue reestructurado en tres capas para separar responsabilidades:
* **Modelo (`.modelo`):** Lógica de negocio y entidades.
* **Vista (`.vista`):** Interfaz de usuario en consola (`MenuVista`).
* **Controlador (`.controlador`):** Gestiona la comunicación entre el usuario y los datos (`ContenidoControlador`).

### Etapa 5: Pruebas Unitarias
* Se creó la carpeta `test` y el paquete `ec.edu.ups.poo.test`.
* Se implementaron pruebas con **JUnit 5** (clase `PeliculaTest`) para verificar la correcta creación de objetos y la generación del formato CSV, asegurando la calidad del código.

---

## 2. Estructura del Código

El proyecto se encuentra organizado bajo la siguiente estructura de paquetes:

```text
src/
└── ec.edu.ups.poo
    ├── controlador
    │   └── ContenidoControlador.java  (Cerebro: Conecta Vista y Modelo)
    │
    ├── datos
    │   └── GestionArchivos.java       (Persistencia: Lee/Escribe CSV)
    │
    ├── modelo
    │   ├── ContenidoAudiovisual.java  (Clase Padre Abstracta)
    │   ├── Pelicula.java
    │   ├── SerieDeTV.java
    │   ├── Documental.java
    │   ├── Actor.java
    │   ├── Investigador.java
    │   └── Temporada.java
    │
    ├── test
    │   └── PeliculaTest.java          (Pruebas Unitarias con JUnit)
    │
    ├── vista
    │   └── MenuVista.java             (Interfaz: Scanner y System.out)
    │
    └── Main.java                      (Punto de entrada - Ejecutable)