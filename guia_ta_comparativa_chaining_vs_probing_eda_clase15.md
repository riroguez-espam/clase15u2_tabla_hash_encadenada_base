# Guía de Trabajo Autónomo (TA 1.0h): Comparativa entre Encadenamiento Separado y Linear Probing

**Institución:** Escuela Superior Politécnica Agropecuaria de Manabí Manuel Félix López (ESPAM MFL)  
**Carrera:** Desarrollo de Software (Modalidad en Línea)  
**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`) — Sesión 15 (`01/12/2026` • `17:00 – 20:00`)  
**Metodología / Técnica:** `CLASES MAGISTRALES` • `PRESENTACIONES DEL PROFESOR`  
**Herramientas / Escenarios SGA:** Moodle ESPAM, Teams, VS Code / IntelliJ IDEA, JDK 17 • AULA VIRTUAL / PLATAFORMA LMS • ENTORNOS VIRTUALES DE COLABORACIÓN Y VIDEOCONFERENCIA  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

---

## Parte 1: Tabla Comparativa Técnica

Completa y fundamenta con tus propias palabras la comparativa entre **Encadenamiento Separado (*Separate Chaining*)** y **Direccionamiento Abierto (*Linear Probing*)** considerando los 7 criterios:

| Criterio | Encadenamiento Separado (*Separate Chaining*) | Direccionamiento Abierto (*Linear Probing*) |
| :--- | :--- | :--- |
| 1. Dónde se guardan las colisiones | | |
| 2. Valor máximo del factor de carga (`λ = n / m`) | | |
| 3. Fenómeno de agrupamiento (*clustering*) | | |
| 4. Complejidad de `eliminar(clave)` | | |
| 5. Uso de enlaces adicionales (`siguiente`) | | |
| 6. Comportamiento cuando `λ` se acerca a `0.90` | | |
| 7. Ejemplo de lenguaje / estructura real que lo usa | | |

---

## Parte 2: Ejercicio de Trazado (`m = 7`)

Dada la secuencia de claves enteras **`{10, 17, 24, 3, 31}`** con función hash `h(k) = k % 7`:
1. Dibuja el estado final de la tabla aplicando **Encadenamiento Separado** e indica cuántas comparaciones toma buscar `31`.
2. Dibuja el estado final de la tabla aplicando **Linear Probing** `(h(k) + i) % 7` e indica cuántos sondeos ocurrieron al insertar `24`, `3` y `31`.
3. Calcula el factor de carga `λ = n / m` y explica si recomendarías realizar *rehashing* al llegar al 6to elemento (`6 / 7 ≈ 0.86`).
