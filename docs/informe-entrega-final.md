# Informe de Entrega Final — AgroValle Connect

| Dato | Información |
|---|---|
| Institución | Institución Universitaria Antonio José Camacho (UNIAJC) |
| Facultad / Programa | Ingeniería / Ingeniería de Sistemas |
| Asignatura / período | Ingeniería de Software II / 2-2026 |
| Docente | Paola Andrea Bedoya Toro |
| Proyecto / equipo | AgroValle Connect — Plataforma Agrícola del Valle del Cauca / Grupo 5 |
| Fecha del informe | 1 de diciembre de 2026 |
| Repositorio | [DilanStiven/Ingenieria-de-software](https://github.com/DilanStiven/Ingenieria-de-software) |

---

## 1. Propósito y alcance de la entrega

Este informe consolida el producto, la evidencia técnica y los artefactos documentales de la
entrega final de AgroValle Connect. Se basa en el estado del repositorio y en los registros de
pruebas, integración y despliegue enlazados en este documento. Distingue los resultados verificados
de los aspectos para los que no se encontró evidencia suficiente; no sustituye las actas de Sprint
ni afirma que se hayan realizado pruebas que no están registradas.

## 2. Producto entregado

AgroValle Connect es una API REST para apoyar la comercialización y trazabilidad de productos
agrícolas del Valle del Cauca. El alcance funcional implementado incluye:

- Registro y autenticación con JWT; contraseñas almacenadas con BCrypt.
- Publicación, consulta y filtrado de productos agrícolas, además de consulta de precios regionales.
- Registro de intención de compra, gestión de pedidos, pagos y comprobantes.
- Gestión de billetera del agricultor y notificaciones.
- Operaciones logísticas de asignación, seguimiento del viaje, llegada y confirmación de entrega.
- Calificaciones de producto, agricultor y transporte, y consulta de reputación.
- Despublicación manual de productos mediante baja lógica; no se elimina el registro ni se
  despublica automáticamente.

El catálogo de endpoints y sus reglas de acceso está en el
[README del repositorio](../README.md); las historias y criterios BDD están en el
[Product Backlog](requirements/product-backlog-bdd.md).

## 3. Arquitectura y tecnologías

| Aspecto | Implementación |
|---|---|
| Lenguaje y runtime objetivo | Java 17 |
| Framework | Spring Boot 3.5.16 |
| API | Spring MVC / REST, DTOs y Bean Validation |
| Persistencia | Spring Data JPA y PostgreSQL |
| Migraciones | Flyway, scripts versionados V1–V22 |
| Seguridad | Spring Security, JWT y BCrypt |
| Calidad | JUnit 5, Mockito, MockMvc, JaCoCo y Checkstyle |
| Despliegue | Render, con ambientes de Staging y Producción |

La arquitectura separa controladores, servicios, repositorios y modelos, con DTO, Repository,
Strategy y Observer. El detalle se encuentra en el
[documento de arquitectura](diseno/Documento_de_arquitectura.md) y en los
[diagramas UML](diseno/architecture/diagramas-uml.md).

## 4. Iteraciones y resultado

Los cierres respaldados por los Planning, Reviews y el tablero son:

| Sprint | Fechas de ejecución | SP completados | Resultado registrado |
|---|---|---:|---|
| 1 | Según actas del Sprint 1 | 10/10 | Cimientos del Marketplace |
| 2 | Según actas del Sprint 2 | 9/9 | Mercado y logística base |
| 3 | 13–20 de noviembre de 2026 | 12/12 | Pedidos y pagos |
| 4 | 21–23 de noviembre de 2026 | 9/9 | Entrega y reputación |

El Planning y reparto del Sprint 4 se realizaron el 20 de noviembre. La velocidad se calculó como
Story Points por Sprint, con un promedio descriptivo de 10,25 SP en los cuatro cierres. El
[reporte de métricas](metrics/sprint-metrics-corte3.md) presenta las fuentes y el método.

## 5. Verificación y despliegue

- La última verificación limpia documentada (`clean verify`) registró **172 pruebas, 0 fallos,
  0 errores y 0 omitidas**.
- JaCoCo reportó **92,07 % de cobertura de instrucciones** y **73,85 % de ramas**; Checkstyle
  reportó cero violaciones. Estos resultados locales están documentados en el
  [DoD](dod.md) y la [Review del Sprint 4](sprints/sprint-4/review.md).
- El CI pasó para el [PR #168](https://github.com/DilanStiven/Ingenieria-de-software/pull/168)
  y para el [PR #170](https://github.com/DilanStiven/Ingenieria-de-software/pull/170).
- El workflow CD posterior al PR #168 pasó en Staging y Producción. El health check documentado
  verificó `/api/v1/estado` con HTTP 200, perfil `prod`, estado `OK` y conexión a PostgreSQL.
  El [workflow CD posterior al PR #170](https://github.com/DilanStiven/Ingenieria-de-software/actions/runs/46777167402)
  también terminó exitosamente.
- El tag y la GitHub Release [`v3.0.0-final`](https://github.com/DilanStiven/Ingenieria-de-software/releases/tag/v3.0.0-final)
  identifican el commit `b222687` aprobado mediante el PR #168. El PR #170, integrado después,
  actualizó documentación; su CI/CD también pasó.

El 30/11/2026 se ejecutó un flujo E2E comercial en producción: registro y login JWT, publicación
de cosecha, filtro por municipio/categoría, creación de mensaje y pedido mediante Observer, pago
aprobado y consulta del precio promedio. Se verificó persistencia en PostgreSQL: el pago de prueba
fue de COP 8.000 y la consulta devolvió COP 3.200/kg con una transacción. Esta prueba no cubrió
la secuencia logística de llegada/entrega ni las calificaciones de HU-13/HU-14. La suite
automatizada de `clean verify` sigue usando H2 y no sustituye una suite de migración/integración
ejecutada contra PostgreSQL real.

## 6. Artefactos de la entrega

- [Requerimientos y Product Backlog BDD](requirements/)
- [Arquitectura, diseño y decisiones](diseno/)
- [Planning, Review y retrospectivas](sprints/)
- [Definition of Done](dod.md)
- [Políticas Kanban y registro futuro de métricas](kanban-policies.md)
- [Reporte de métricas ágiles](metrics/sprint-metrics-corte3.md)
- [Evidencias de calidad y operación](evidencias/)
- [Política de versionamiento](versionamiento.md)

## 7. Limitaciones y asuntos que deben declararse

1. **Métricas históricas de flujo:** no se encontraron snapshots diarios de puntos restantes y
   conteos por estado, ni timestamps confiables de entrada a *In Progress* para cada historia.
   Por eso, el Burndown diario, el CFD histórico y el Cycle Time de Sprints cerrados no se
   presentan como mediciones. Las plantillas y el procedimiento para capturarlos a futuro están
   en [políticas Kanban](kanban-policies.md) y en `docs/metrics/`.
2. **Alcance de la demostración E2E:** está verificado en producción el flujo comercial de registro
   a pago y consulta de precios, con persistencia en PostgreSQL. No se demostró en una única
   ejecución el flujo logístico de llegada/entrega seguido de calificaciones.
3. **Trazabilidad académica:** la guía y el Backlog del proyecto difieren en la identificación
   o el escenario de algunas historias. El Backlog BDD del repositorio se utiliza como referencia
   para el alcance implementado; la diferencia debe explicarse durante la sustentación.
4. **Actas de Sprint 4:** la Review y la retrospectiva constan como realizadas el 25/11/2026.
   No se localizó la minuta original; sus documentos contienen ahora una síntesis de hechos
   verificables, claramente separada de comentarios literales y acuerdos verbales no confirmados.

Estas limitaciones se hacen explícitas para no sustituir evidencia ausente por datos estimados o
inventados. El estado detallado de cada criterio está en el
[Definition of Done](dod.md).

La guía de este corte exige `v3.0.0-final`, ya publicado. No exige tags `v1.0.0` ni `v2.0.0`;
el historial de versiones está descrito en la [política de versionamiento](versionamiento.md).

## 8. Referencias de publicación

- [Repositorio](https://github.com/DilanStiven/Ingenieria-de-software)
- [Release `v3.0.0-final`](https://github.com/DilanStiven/Ingenieria-de-software/releases/tag/v3.0.0-final)
- [PR #168 — integración de la entrega final en `main`](https://github.com/DilanStiven/Ingenieria-de-software/pull/168)
- [PR #170 — integración de actualizaciones documentales](https://github.com/DilanStiven/Ingenieria-de-software/pull/170)
- [CI posterior a PR #170](https://github.com/DilanStiven/Ingenieria-de-software/actions/runs/46777167247)
- [CD posterior a PR #170](https://github.com/DilanStiven/Ingenieria-de-software/actions/runs/46777167402)
