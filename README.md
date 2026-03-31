# 🚀 QA Automation Framework - Selenium + Java

## 📌 Overview

Este proyecto es un framework de automatización de pruebas desarrollado con **Selenium WebDriver + Java + TestNG**, siguiendo el patrón de diseño **Page Object Model (POM)**.

El objetivo es demostrar habilidades en automatización de pruebas end-to-end, buenas prácticas de arquitectura y ejecución de pruebas funcionales.

---

## 🧰 Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* WebDriverManager

---

## 🏗️ Arquitectura del Proyecto

```
src
 ├── main
 │   └── java
 │       ├── pages      # Page Objects (POM)
 │       └── utils      # Driver y utilidades
 │
 └── test
     └── java
         └── tests      # Test cases
```

---

## ✅ Funcionalidades Automatizadas

### 🔹 Login

* Login exitoso
* Login fallido

### 🔹 Flujo de Compra

* Login
* Agregar producto al carrito
* Navegar al carrito
* Validar producto agregado

---

## ▶️ Ejecución de pruebas

1. Clonar el repositorio:

```
git clone https://github.com/TU_USUARIO/qa-automation-selenium-framework.git
```

2. Ejecutar pruebas:

```
mvn clean test
```

---

## 📊 Resultados

Las pruebas validan correctamente:

✔️ Autenticación de usuario
✔️ Flujo de compra end-to-end
✔️ Validación de elementos en UI

---

## 🧠 Buenas prácticas aplicadas

* Page Object Model (POM)
* Separación de responsabilidades
* Reutilización de código
* Manejo centralizado del WebDriver

---

## 🚀 Futuras mejoras

* Implementación de Data Driven Testing
* Integración con CI/CD (GitHub Actions)
* Reportes con ExtentReports
* Manejo de waits explícitos

---

## 👨‍💻 Autor

QA Automation Engineer enfocado en pruebas automatizadas con Selenium + Java.

Abierto a oportunidades remotas.
