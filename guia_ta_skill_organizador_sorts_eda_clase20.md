# Guia de Practica y Trabajo Autonomo (TA) — Sesion 20: EDA

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Fecha:** Miercoles `16/12/2026` (`17:00 – 19:00` • 2 horas) | **Carga SGA:** `1.0h TA` (`ELABORACION DE ORGANIZADORES GRAFICOS`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

---

## Objetivo
Implementar **Selection Sort** (`TODO 1` y `TODO 2`) sobre la base funcional heredada de la Sesion 19 y construir paso a paso una **Skill de agente** que genere un **organizador grafico HTML** para explicar el codigo y los tres algoritmos elementales vistos (`Bubble Sort optimizado`, `Insertion Sort` y `Selection Sort`).

---

## Parte A: Completar los 2 TODO en Java (`src/`)

El proyecto base ya incluye **resuelto todo el codigo de la Sesion 19** (`BubbleSortOptimizado`, `InsertionSort`, `ComparadorEscenarios`, `VerificadorEstabilidad`, `MetricasOrdenamiento` y `RegistroNota`). Debes completar unicamente:

1. **`TODO 1` en `src/SelectionSort.java`:**
   - Buscar el indice del elemento minimo (`indiceMin`) en cada pasada `i`.
   - Contar comparaciones e incrementar `intercambios` solo cuando `indiceMin != i`.
2. **`TODO 2` en `src/OrdenadorObjetosSelection.java`:**
   - Ordenar una copia de `ProductoTienda[]` de menor a mayor `precio` aplicando Selection Sort.

Prueba ambos ejecutando:
```bash
javac -d out src/*.java
java -cp out Main
```

---

## Parte B: Construccion Paso a Paso de la Skill (Organizador Grafico HTML)

1. **Crear la carpeta estandar dentro de la raiz de este proyecto:**
   ```text
   .agents/skills/organizador-sorts-html/SKILL.md
   ```
2. **Escribir el encabezado YAML al inicio de `SKILL.md`:**
   ```yaml
   ---
   name: organizador-sorts-html
   description: >-
     Construye un organizador grafico HTML autocontenido que explica el codigo
     y los algoritmos Bubble Sort optimizado, Insertion Sort y Selection Sort en src/.
   ---
   ```
3. **Agregar las instrucciones numeradas de la Skill:**
   - Indicar al agente que lea `BubbleSortOptimizado.java`, `InsertionSort.java`, `SelectionSort.java` y `OrdenadorObjetosSelection.java`.
   - Indicar que genere `organizador_sorts.html` en la raiz del proyecto incluyendo:
     1. **Mapa conceptual y cuadro comparativo** de los 3 algoritmos (comparaciones, intercambios/desplazamientos, mejor/peor caso y estabilidad).
     2. **Diagrama visual de pasadas** destacando por que Selection Sort hace como maximo `n - 1` intercambios.
     3. **Explicacion guiada del codigo fuente** del proyecto Java.
4. **Ejecutar la Skill en tu IDE:** pide en el chat del agente:
   > `Usa la skill organizador-sorts-html para analizar src/ y generar organizador_sorts.html`
5. **Validar en el navegador:** abre `organizador_sorts.html` y toma capturas nitidas para tu informe PDF.

---

## Entregables en Moodle (Plazo: Domingo 20/12/2026 — 23:59)
- Subir directamente el codigo Java completado (`TODO 1` y `TODO 2`), la Skill `.agents/skills/organizador-sorts-html/SKILL.md` y el archivo `organizador_sorts.html` a tu **repositorio publico de GitHub** (sesion de 2 horas: subida directa sin pasos adicionales).
- Subir un **informe PDF** (`Apellido_Nombre_Taller_S20_EDA.pdf`) en Moodle con caratula ESPAM MFL, capturas de consola Java y del organizador HTML abierto en navegador, junto con el enlace publico de GitHub.
