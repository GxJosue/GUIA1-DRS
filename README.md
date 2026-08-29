# 📚 Actividad Evaluada 1 — POO en Java

> **Desarrollo y Reutilización de Software — Ciclo II/2026**

Repositorio correspondiente a la **Actividad Evaluada 1** de la asignatura **Desarrollo y Reutilización de Software**, de la carrera de **Ingeniería en Desarrollo de Software** de la **Universidad de El Salvador**.

El proyecto contiene los ejercicios asignados desarrollados en **Java**, aplicando conceptos fundamentales de **Programación Orientada a Objetos (POO)** y reutilización de software.

---

## 🎯 Objetivo

Aplicar conceptos fundamentales de POO mediante ejercicios prácticos relacionados con:

* 🔹 Abstracción de datos
* 🔹 Encapsulación
* 🔹 Control de acceso
* 🔹 Herencia
* 🔹 Polimorfismo
* 🔹 Sobrescritura de métodos
* 🔹 Herencia multinivel
* 🔹 Reutilización de código

---

## 🛠️ Tecnologías utilizadas

| Tecnología                | Uso                                 |
| ------------------------- | ----------------------------------- |
| ☕ **Java**                | Lenguaje de programación           |
| 🧩 **POO**                | Paradigma de programación utilizado |
| 🔧 **Git**                | Control de versiones                |
| 🐙 **GitHub**             | Repositorio del proyecto            |

> **Nota:** La guía propone C# como lenguaje sugerido, pero permite utilizar otro lenguaje previa consulta con el tutor. Este proyecto utiliza **Java** para implementar los ejercicios.

---

# 📂 Ejercicios

## 1️⃣ Implementación de Abstracción de Datos

Implementación de una clase `CuentaBancaria` que representa una cuenta bancaria y oculta los detalles internos del saldo, permitiendo realizar operaciones mediante métodos públicos.

### Conceptos aplicados

* Abstracción de datos
* Ocultamiento de información
* Métodos públicos
* Validación de operaciones

### Estructura

```text
ejercicio-1-abstraccion/
├── CuentaBancaria.java
└── Main.java
```

---

## 2️⃣ Encapsulación y Control de Acceso

Implementación de una clase `Empleado` con atributos privados para el nombre y la edad, utilizando mecanismos de acceso controlado y validación de la edad.

### Conceptos aplicados

* Encapsulación
* Modificadores de acceso
* Control de acceso
* Validación de datos

### Estructura

```text
ejercicio-2-encapsulacion/
├── Empleado.java
└── Main.java
```

---

## 3️⃣ Herencia Simple

Implementación de una clase base `Vehiculo` y una clase derivada `Coche`.

La clase `Vehiculo` contiene los métodos `Arrancar()` y `Detener()`, mientras que `Coche` hereda dichos métodos y añade el método `Conducir()`.

### Conceptos aplicados

* Herencia simple
* Clase base
* Clase derivada
* Reutilización de código
* Métodos heredados

### Estructura

```text
ejercicio-3-herencia-simple/
├── Vehiculo.java
├── Coche.java
└── Main.java
```

---

## 4️⃣ Polimorfismo

Implementación de una clase base `Animal` y dos clases derivadas: `Perro` y `Gato`.

Las clases derivadas sobrescriben el método `HacerSonido()` de la clase base para demostrar el comportamiento polimórfico.

### Conceptos aplicados

* Polimorfismo
* Herencia
* Sobrescritura de métodos
* Clases derivadas
* Referencias de la clase base

### Estructura

```text
ejercicio-4-polimorfismo/
├── Animal.java
├── Perro.java
├── Gato.java
└── Main.java
```

---

## 5️⃣ Herencia Multinivel y Sobrescritura de Métodos

Implementación de una jerarquía de clases formada por `Animal`, `Mamifero` y `Perro`.

`Mamifero` hereda de `Animal` y añade el método `Alimentar()`. Posteriormente, `Perro` hereda de `Mamifero` y sobrescribe el método `HacerSonido()`.

### Conceptos aplicados

* Herencia multinivel
* Herencia
* Sobrescritura de métodos
* Reutilización de código

### Estructura

```text
ejercicio-5-herencia-multinivel/
├── Animal.java
├── Mamifero.java
├── Perro.java
└── Main.java
```

---

# 📁 Estructura completa del proyecto

```text
GUIA1-DRS/
│
├── ejercicio_1_abstraccion/
│   ├── CuentaBancaria.java
│   └── Main.java
│
├── ejercicio_2_encapsulacion/
│   ├── Empleado.java
│   └── Main.java
│
├── ejercicio_3_herencia_simple/
│   ├── Vehiculo.java
│   ├── Coche.java
│   └── Main.java
│
├── ejercicio_4_polimorfismo/
│   ├── Animal.java
│   ├── Perro.java
│   ├── Gato.java
│   └── Main.java
│
├── ejercicio_5_herencia_multinivel/
│   ├── Animal.java
│   ├── Mamifero.java
│   ├── Perro.java
│   └── Main.java
│
└── README.md
```

> **Nota:** Cada ejercicio se encuentra separado en su propia carpeta para mantener una organización clara y facilitar la comprensión de los conceptos de POO aplicados.

---

# 👥 Alumnos

|                   Integrante                |    Carnet   |
| --------------------------------------------| ----------- |
| **Josué Edenilson Martínez Flores**         | **MF22036** |
| **José Arnoldo Landaverde Gómez**           | **LG22018** |

---

# 🎓 Información académica

**Universidad de El Salvador**
**Facultad Multidisciplinaria de Occidente**
**Departamento de Ingeniería y Arquitectura**
**Ingeniería en Desarrollo de Software**

**Asignatura:** Desarrollo y Reutilización de Software
**Actividad:** Actividad Evaluada 1
**Ciclo:** II/2026

---

⭐ **Actividad Evaluada 1 — Desarrollo y Reutilización de Software**
