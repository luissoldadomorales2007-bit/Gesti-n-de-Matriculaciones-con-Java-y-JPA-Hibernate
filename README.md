# 🎓 Gestión de Matriculaciones con Java y JPA-Hibernate

![Java](https://img.shields.io/badge/Java-26-orange?logo=openjdk)
![Hibernate](https://img.shields.io/badge/Hibernate-7.4.17.Final-blue)
![MariaDB](https://img.shields.io/badge/MariaDB-11.4-blue?logo=mariadb)
![Maven](https://img.shields.io/badge/Maven-Build-red?logo=apachemaven)
![Docker](https://img.shields.io/badge/Docker-Compose-blue?logo=docker)
![License](https://img.shields.io/badge/License-MIT-green)

## 📖 Descripción

Aplicación de consola desarrollada en **Java** para gestionar alumnos, módulos formativos y matrículas de un centro educativo.

El proyecto utiliza **JPA con Hibernate** para gestionar la persistencia de datos en una base de datos **MariaDB**, permitiendo realizar operaciones de importación, consulta, eliminación y matriculación.

La aplicación incorpora un menú interactivo desde el que se pueden ejecutar las diferentes funcionalidades.

Este desarrollo corresponde a la actividad **UD3 - Actividad 1: Gestión de Matriculaciones con Java y JPA-Hibernate (RA3)**.

Proyecto basado en el repositorio `fperez-ml/jpa-hibernate`.

---

## 📑 Índice

1. [Funcionalidades](#-funcionalidades)
2. [Modificaciones realizadas](#-modificaciones-realizadas)
3. [Tecnologías utilizadas](#-tecnologías-utilizadas)
4. [Estructura del proyecto](#-estructura-del-proyecto)
5. [Modelo de datos](#-modelo-de-datos)
6. [Instalación y ejecución](#-instalación-y-ejecución)
7. [Uso del menú](#-uso-del-menú)
8. [Simulación de matriculación](#-simulación-de-matriculación)
9. [Capturas de pantalla](#-capturas-de-pantalla)
10. [Licencia](#-licencia)

---

## ✨ Funcionalidades

La aplicación permite realizar las siguientes operaciones:

- Importar alumnos desde un archivo CSV.
- Importar módulos formativos desde un archivo CSV.
- Almacenar los datos mediante JPA e Hibernate.
- Consultar los alumnos matriculados.
- Simular matrículas entre alumnos y módulos.
- Limitar la simulación a un máximo de cinco matrículas.
- Evitar que un módulo tenga más de una matrícula.
- Mostrar los resultados mediante tablas en consola.
- Eliminar registros almacenados en la base de datos.
- Eliminar tablas mediante las opciones del menú.
- Gestionar las operaciones mediante transacciones.

---

## 🛠️ Modificaciones realizadas

Durante el desarrollo de la actividad se 
