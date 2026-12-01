# Reporte de Métricas Ágiles de Flujo (Corte 3) — AgroValle Connect

**Institución Universitaria Antonio José Camacho**  
**Facultad de Ingeniería | Programa de Ingeniería de Sistemas**  
**Asignatura:** Ingeniería de Software II | **Período:** 2-2026  
**Docente:** Paola Andrea Bedoya Toro  
**Proyecto Integrador:** AgroValle Connect (Plataforma Agrícola del Valle del Cauca)  
**Ubicación:** `docs/metrics/sprint-metrics-corte3.md`  

---

## 1. Propósito del Documento

Documentar las métricas que pueden verificarse para los **Sprints 1 a 4**, distinguiendo los cierres de Sprint de los datos agregados del tablero y de los datos históricos que aún no están disponibles.

---

## 2. Velocidad del Equipo (Velocity)

Solo se reportan compromisos y cierres respaldados por el Planning, la Review o el tablero de
GitHub Projects. El gráfico del tablero agrupa la suma del campo `Estimate` por la iteración
`Sprint`; los cierres siguen respaldados por las actas de cada Sprint.

| Sprint | Story Points comprometidos | Story Points completados | Cumplimiento | Fuente / observación |
|:---:|:---:|:---:|:---:|---|
| **Sprint 1** | 10 SP | 10 SP | 100 % | La Review registra las tres historias como Done ([review](../sprints/sprint-1/review.md)). |
| **Sprint 2** | 9 SP | 9 SP | 100 % | La vista Done muestra HU-03 (2 SP), HU-06 (2 SP) y HU-07 (5 SP), todas con iteración Sprint 2 ([planning](../sprints/sprint-2/planning.md), [review](../sprints/sprint-2/review.md)). |
| **Sprint 3** | 12 SP | 12 SP | 100 % | Planning y retrospectiva registran cinco historias, 12/12 SP ([planning](../sprints/sprint-3/planning.md), [retrospectiva](../sprints/sprint-3/retrospective.md)). |
| **Sprint 4** | 9 SP | 9 SP | 100 % | Planning y Review registran cuatro historias, 9/9 SP ([planning](../sprints/sprint-4/planning.md), [review](../sprints/sprint-4/review.md)). |

![Velocity chart con los cierres verificables](velocity-sprint-corte3.svg)

El gráfico actualizado de GitHub Projects [Velocidad por Sprint (SP)](https://github.com/users/DilanStiven/projects/2/insights/4)
confirma 10, 9, 12 y 9 SP por iteración. El 30/11/2026 se conciliaron los campos del tablero con
los Planning aprobados: HU-05 (#37) pasó de 2 a 3 SP y HU-13 (#45) de 3 a 2 SP; Sprint 3 quedó
con fechas 13–20/11 y Sprint 4, según confirmación del equipo, 21–23/11, con Planning y reparto
el 20/11. El gráfico no reconstruye por sí solo cuándo se completó cada historia.

El promedio descriptivo de los cuatro cierres verificables (Sprints 1, 2, 3 y 4) es **10,25 SP**.

### Conciliación con las cifras de la guía

La guía presenta como ejemplos Sprint 1 = 10/8 SP, Sprint 2 = 14/12 SP y Sprint 3 = 16/16 SP,
además de un burndown de 16 SP en 14 días, conteos de CFD y promedios de 4,2/1,8 días. Esos valores
no coinciden con las actas del proyecto ni incluyen una fuente histórica verificable; por eso no se
copian como mediciones reales. Los cierres respaldados aquí son Sprint 1 = 10/10, Sprint 2 = 9/9,
Sprint 3 = 12/12 y Sprint 4 = 9/9.

### Lectura de GitHub Projects Insights (29/11/2026)

La vista [Burn up](https://github.com/users/DilanStiven/projects/2/insights) expone esta serie
diaria de elementos abiertos y completados. La unidad es **issues/tareas**, no Story Points; la
vista abarca el proyecto completo y el alcance cambia durante el período, por lo que no se usa como
velocidad ni como burndown de un Sprint.

| Fecha (noviembre) | Abiertos | Completados |
|---:|---:|---:|
| 15 | 9 | 0 |
| 16 | 9 | 0 |
| 17 | 18 | 8 |
| 18 | 6 | 20 |
| 19 | 4 | 22 |
| 20 | 4 | 22 |
| 21 | 19 | 22 |
| 22 | 19 | 22 |
| 23 | 15 | 26 |
| 24 | 4 | 37 |
| 25 | 4 | 37 |
| 26 | 5 | 37 |
| 27 | 5 | 37 |
| 28 | 5 | 37 |
| 29 | 1 | 41 |

En la vista del tablero consultada el 29/11/2026 se mostraban **93 elementos Done** y **1 en Code
Review / Testing**; la estimación acumulada de Done era 40 SP. Ese total agregado no identifica a
qué Sprint pertenece cada punto y no sustituye las actas de cierre.

---

## 3. Gráfico de Trabajo Pendiente (Burndown Chart)

No se presenta una curva de burndown por Sprint: el historial visible de Insights es un Burn up
global de conteos de elementos y no aporta puntos restantes diarios para un alcance fijo por Sprint.
Una línea ideal y una línea real de burndown no se pueden reconstruir de forma válida con esa serie.

| Dato requerido | Estado |
|---|---|
| Línea base | Disponible por acta/tablero: 10 SP (S1), 9 SP (S2), 12 SP (S3) y 9 SP (S4) |
| Puntos restantes diarios por Sprint | No disponibles en la vista consultada |
| Gráfico Burndown diario | Pendiente de una exportación histórica por Sprint con estimaciones y fechas |

La serie de ejemplo de la guía no corresponde a los datos del proyecto y no se reutiliza.
Para futuros Sprints, usar el registro diario descrito en
[`kanban-policies.md`](../kanban-policies.md) y su plantilla; eso no recupera los datos de los
Sprints ya cerrados.

---

## 4. Diagrama de Flujo Acumulado (Cumulative Flow Diagram - CFD)

Los límites definidos son *In Progress* ≤ 3 y *Code Review / Testing* ≤ 2. La vista actual de
[Status chart](https://github.com/users/DilanStiven/projects/2/insights/1) muestra un conteo por
estado en un momento dado, no el historial diario requerido para un CFD.

| Evidencia requerida | Estado |
|---|---|
| Límites WIP acordados | Documentados en [políticas Kanban](../kanban-policies.md) y visibles en la captura del tablero |
| Conteo actual observado (29/11/2026) | 93 Done; 1 Code Review / Testing |
| Conteo diario por estado | No disponible en la vista consultada |
| Gráfico CFD acumulado | Pendiente de historial diario de transiciones de estado |

El registro diario de estados para futuros Sprints queda definido en
[`kanban-policies.md`](../kanban-policies.md); no se completan conteos históricos estimados.

---

## 5. Tiempos de Entrega (Lead Time y Cycle Time)

La API pública de GitHub proporciona `created_at` y `closed_at` para las 15 issues principales
HU-01..HU-15 (issue #31 y #34-#47). Como indicador reproducible de Lead Time se calculó la
diferencia entre esas fechas:

| Muestra | Cantidad | Promedio | Mediana | Mínimo | Máximo |
|---|---:|---:|---:|---:|---:|
| HU-01..HU-15, `created_at` a `closed_at` | 15 | 46,77 días | 49,09 días | 14,94 días | 60 días |

Fuente: issues del [repositorio](https://github.com/DilanStiven/Ingenieria-de-software/issues),
consultadas el 29/11/2026. El cálculo usa días transcurridos y se etiqueta como proxy: la creación
de la issue antecede al inicio de trabajo y no garantiza que coincida con la entrada real al
Product Backlog. No equivale al tiempo de ejecución de las tareas ni a Cycle Time.

**Cycle Time:** no calculable con evidencia disponible. Falta el timestamp de inicio (*In Progress*)
por issue; no se infiere a partir de horas reportadas, duración del Sprint o `updated_at`.
Desde el siguiente Sprint, registrar la primera entrada a *In Progress* y el cierre final a *Done*
en la plantilla de Cycle Time indicada en [`kanban-policies.md`](../kanban-policies.md).

---

## 6. Conclusión y Madurez Ágil del Equipo

Con las actas y el gráfico de Story Points por iteración se verifican los cierres de Sprint 1
(10/10 SP), Sprint 2 (9/9 SP), Sprint 3 (12/12 SP) y Sprint 4 (9/9 SP). También se registra el
Burn up global que ofrece GitHub Projects y un proxy de Lead Time calculado con fechas de issues.
El Burndown diario por Sprint, el CFD histórico y Cycle Time permanecen sin evidencia histórica
suficiente; no se presentan cifras de ejemplo como resultados. El procedimiento y las plantillas
para capturarlos a partir del próximo Sprint están documentados en
[`kanban-policies.md`](../kanban-policies.md).
