# Sprint 4 Retrospectiva — AgroValle Connect

> **Estado del documento:** el equipo confirmó que la retrospectiva se realizó el 25/11/2026.
> No se localizó la minuta original ni un registro de comentarios textuales o asistentes. Las
> secciones 9–12 son una síntesis documental posterior, basada en evidencias del repositorio; no
> son una transcripción literal ni acuerdos verbales atribuidos al equipo o a la docente.

| Campo | Valor |
| --- | --- |
| **Proyecto** | AgroValle Connect |
| **Equipo Scrum** | Grupo 5 |
| **Integrantes** | Carlos Andres Rosales Lara, Kevin Estiven Lucumi Polo, Dilan Stiven Castillo Valencia, Santiago Edilmo Hurtado Cuenu |
| **Sprint** | Sprint 4 (21/11/2026 – 23/11/2026) |
| **Fecha de la Retrospectiva** | 25/11/2026 (realizada, según confirmación del equipo) |
| **Técnica utilizada** | Start / Stop / Continue |
| **Archivo** | `docs/sprints/sprint-4/retrospective.md` |

---

## 1. Contexto del Sprint

El Grupo 5 se comprometió a entregar 9 Story Points distribuidos en cuatro historias de usuario
(HU-08, HU-13, HU-14 y HU-15), con una capacidad estimada de 24 horas. Al 24/11/2026, las cuatro
historias estaban integradas en `develop`; el usuario aclaró posteriormente los tiempos reales:
1 h 30 min para HU-08, HU-14 y HU-15, y 1 h 35 min para HU-13. El equipo confirmó que la Review y
Retrospectiva se realizaron el 25/11/2026. Al no contar con las minutas, las observaciones y el
seguimiento de las secciones 9–12 se presentan como síntesis de evidencia disponible, no como
registro literal de lo conversado.

## 2. ¿Qué salió bien? (Continue)

| # | Observación (tercera persona) | Evidencia |
| --- | --- | --- |
| 1 | La verificación local de `develop` terminó con 160 pruebas, 0 fallos, 1 omitida y Checkstyle con 0 violaciones | `./mvnw verify` y `./mvnw checkstyle:check`, 24/11/2026 |
| 2 | HU-13 se completó en 1 h 35 min frente a las 2,5 h planificadas, iniciando y finalizando el mismo día (23/11/2026) | Aclaración posterior del usuario; Issue #45 originalmente reportó 2 h |
| 3 | No hay evidencia documental suficiente para atribuir otras observaciones a la sesión formal | — |

## 3. ¿Qué no funcionó? (Stop)

| # | Observación (tercera persona) | Impacto | Evidencia |
| --- | --- | --- | --- |
| 1 | El merge de `develop` en HU-13 dejó marcadores de conflicto en pruebas y colisión de versiones Flyway; el check de ese commit falló | CI no pudo compilar las pruebas hasta resolver los marcadores y asignar versiones de migración únicas | PR #150 — commit `2a3d66f`; corrección `8b34b00` |
| 2 | No hay minuta disponible para confirmar si se discutieron otros problemas | — | — |

## 4. ¿Qué se debería empezar a hacer? (Start)

| # | Propuesta (tercera persona) | Motivación |
| --- | --- | --- |
| 1 | Correr `./mvnw verify` después de integrar cambios de `develop` y antes de publicar | Detectar marcadores de conflicto, errores de compilación y colisiones entre migraciones antes de CI |
| 2 | No hay minuta disponible para confirmar si se acordaron otras propuestas | — |

## 5. Seguimiento de las acciones del Sprint 3 y de los riesgos del Planning

| Acción / Riesgo | Qué ocurrió |
| --- | --- |
| Ejecutar pruebas y Checkstyle antes de integrar | ✅ `./mvnw verify` (160 pruebas, 0 fallos, 1 omitida) y `./mvnw checkstyle:check` (0 violaciones), 24/11/2026 |
| Escribir las pruebas junto con cada historia | ✅ HU-08, HU-13, HU-14 y HU-15 integraron pruebas automatizadas |
| Sprint muy corto (3 días) — riesgo de no completar todas las historias | Las cuatro historias estaban integradas antes del cierre programado; Review y Retrospectiva realizadas el 25/11/2026, según confirmación del equipo |
| Integración HU-08/HU-13 y aviso al comprador al corte del 24/11/2026 | No se encontró transición de `EN_DESTINO` a `ENTREGADA`; el listener de llegada solo registra un log y no se verificó entrega de notificación. Cerrado técnicamente después; ver sección 10 |

## 6. Métricas del proceso

| Métrica | Valor |
| --- | --- |
| Story Points comprometidos / integrados | 9 / 9 (HU-08, HU-13, HU-14 y HU-15) |
| Horas planificadas / reales | 9 h / 6 h 5 min; HU-08, HU-14 y HU-15: 1 h 30 min cada una; HU-13: 1 h 35 min según aclaración del usuario |
| Dailies registradas | 1 acta completa; la bitácora menciona otras sesiones y registra aparte avances técnicos |
| Pull Requests fusionados | 4 (PR #148, #150, #151 y #152; HU-08 se integró además mediante `63c972b`) |
| Veces que se superó un WIP Limit | No hay registro disponible |
| Impedimentos reportados / resueltos | No hay registro completo disponible |

## 7. Acciones de mejora registradas para el cierre del Sprint 4

Las siguientes acciones aparecen en el seguimiento documental del Sprint. Sin la minuta no es
posible confirmar que su redacción coincida con acuerdos adoptados verbalmente durante la sesión.

| # | Acción (tercera persona) | Responsable | Fecha límite | Criterio de éxito |
| --- | --- | --- | --- | --- |
| 1 | Implementar y probar la transición de `EN_DESTINO` a `ENTREGADA` en el flujo HU-08/HU-13 | Equipo Scrum | Review, 25/11/2026 | Cerrada técnicamente después: endpoint de entrega y suite limpia; ver sección 10 |
| 2 | Conectar el evento de llegada con un canal de notificación al comprador y probar su recepción | Equipo Scrum | Review, 25/11/2026 | Cerrada técnicamente después: notificación persistida y bandeja autenticada; ver sección 10 |
| 3 | Registrar el enlace del PR, los asistentes y los acuerdos de la Review formal | Scrum Master / responsable del tablero | Cierre del Sprint | PR #152 enlazado; minuta y asistentes no localizados. La síntesis de la sección 9 registra hechos verificables, pero no confirma acuerdos verbales. |

## 8. Evolución del registro preliminar de HU-08

El registro inicial de HU-08, elaborado el 23/11/2026, documentó 3 SP completados técnicamente,
6 pruebas nuevas y una suite de 102 pruebas (0 fallos y 1 omitida). En ese momento no se había
registrado validación contra PostgreSQL real ni un PR de integración. También señaló que la
notificación al comprador solo generaba un log interno. Como aspectos positivos, destacó la
separación por capas y las pruebas de conductor asignado, conductor ajeno, estado incompatible,
autenticación y autorización por rol. La revisión preliminar concluyó que el incremento superaba la
suite local, pero dejó el cierre formal sujeto a validar PostgreSQL, definir una notificación
observable y registrar la revisión por pares.

Sus métricas de migración PostgreSQL real (0) y PR registrados (0) corresponden únicamente a ese
corte inicial. El registro recomendó ejecutar la migración y pruebas de integración sobre PostgreSQL
antes de cada merge, acordar un canal de notificación persistente u observable y enlazar el PR y la
Review al cerrar el incremento.

Este corte inicial se conserva como antecedente y no reemplaza el estado posterior de Sprint 4:
el PR #152 y los commits `e2abc94` y `63c972b` documentan la integración; el `verify` del 24/11/2026
reportó 160 pruebas (0 fallos y 1 omitida). La notificación persistida se implementó después
(sección 10); siguen sin comprobarse la validación con PostgreSQL real y una demostración funcional
E2E en producción.

## 9. Síntesis retrospectiva basada en evidencia

Esta sección organiza hechos que sí constan en Planning, Review, historial de integración y
validaciones. No resume opiniones personales ni comentarios textuales de la sesión.

| Tema | Síntesis documentada | Evidencia / límite |
| --- | --- | --- |
| Entrega del Sprint | Se integraron las cuatro historias planificadas, equivalentes a 9/9 SP. | Planning y Review del Sprint 4. |
| Calidad e integración | El 24/11 se documentaron 160 pruebas, 0 fallos, 1 omitida y Checkstyle sin violaciones. Un conflicto de merge y una colisión de migraciones en PR #150 requirieron corrección. | Review, sección 4; PR #150, commits `2a3d66f` y `8b34b00`. |
| Integración funcional | La revisión detectó que la llegada no completaba el flujo hasta `ENTREGADA` y que la notificación no era consultable por el comprador. Ambas brechas se cerraron técnicamente después mediante el endpoint de entrega y notificación persistida. | Review, secciones 1 y 9; ejecución limpia posterior. |
| E2E comercial en producción | El 30/11 se verificó registro, login, publicación, filtro, Observer, pedido, pago y consulta de precios, con persistencia en PostgreSQL. | Review, sección 12; el recorrido no incluyó logística de entrega ni calificaciones. |
| Validación automatizada de persistencia | La suite automatizada se ejecutó con H2; no hay una suite de migración/integración ejecutada contra una instancia PostgreSQL real. | Review, secciones 4, 6, 9 y 12. |
| Retroalimentación del Product Owner | No consta un comentario verificable. | Minuta no disponible; no se atribuye feedback. |

### Seguimientos y acuerdos verificables

La evidencia permite registrar el estado técnico de las acciones, pero no confirmar que cada una
fuera acordada verbalmente en la retrospectiva:

| Seguimiento | Estado documentado | Próximo paso / límite |
| --- | --- | --- |
| Completar y probar la transición `EN_DESTINO` → `ENTREGADA` | Cerrado técnicamente después del corte; endpoint y estado final implementados. | La ejecución E2E productiva del 30/11 no recorrió esta transición; si se necesita evidencia E2E de logística, probarla aparte. |
| Persistir y exponer la notificación de llegada al comprador | Cerrado técnicamente después del corte; notificación consultable por el comprador autenticado. | La ejecución E2E productiva cubrió el Observer de contacto/pedido, no la notificación logística de llegada. |
| Ejecutar validaciones limpias antes de integrar | Una ejecución del 24/11 pasó con 160 pruebas y Checkstyle sin violaciones; una posterior validó V22 y 171 pruebas, con 1 omitida. | Continuar ejecutando `clean verify checkstyle:check` antes de integrar. |
| Capturar Burndown, CFD y Cycle Time durante cada Sprint | El procedimiento y las plantillas se añadieron posteriormente a las políticas Kanban. | Aplicarlo en el próximo Sprint. No reconstruye métricas históricas. |
| Registrar asistentes y comentarios reales de la sesión | No verificable sin la minuta. | Si el equipo conserva la minuta o notas, incorporarlas para completar el registro literal. |

## 10. Actualización posterior al cierre técnico

Como seguimiento de las acciones 1 y 2, HU-08 ahora permite al transportista asignado completar
`EN_DESTINO` → `ENTREGADA` y persiste una notificación consultable por el comprador autenticado.
HU-13 y HU-14 solo aceptan calificaciones cuando el viaje alcanzó `ENTREGADA`; así se conecta la
dependencia entre las historias. La migración V22 agrega el soporte de base de datos.

La primera verificación limpia encontró expectativas desactualizadas de V21 en las pruebas de
migración. Se corrigieron para validar V22 y la nueva columna `comprador_id`. La nueva ejecución
`.\mvnw.cmd clean verify checkstyle:check` terminó con BUILD SUCCESS: 171 pruebas, 0 fallos,
0 errores, 1 omitida y 0 violaciones de Checkstyle. JaCoCo registró 90% en instrucciones y 72% en
ramas. La suite automatizada utilizó H2; posteriormente, el recorrido E2E comercial en producción
confirmó persistencia en PostgreSQL para los pasos ejercitados (ver sección 9). No se ejecutó una
suite automatizada de migraciones contra PostgreSQL real. La incorporación de la minuta original,
si está disponible, continúa pendiente.

El usuario informó que HU-08, HU-14 y HU-15 tomaron 1 h 30 min cada una, y aclaró que las tareas
de HU-13 tomaron en total 1 h 35 min. El issue #45 había reportado 2 h para HU-13; este documento
usa la aclaración posterior más precisa. El esfuerzo real total es 6 h 5 min frente a 9 h
planificadas (2 h 55 min menos). El Planning no desglosa las horas planificadas de HU-08, HU-14 y
HU-15, así que no se calcula una variación individual para ellas.

## 12. Conclusión

La evidencia disponible confirma que Sprint 4 cerró con 9/9 SP integrados y que las brechas de
transición de entrega y notificación identificadas en la revisión se corrigieron técnicamente
después. También se verificó en producción un E2E comercial con persistencia en PostgreSQL; ese
recorrido no incluyó entrega logística ni calificaciones. Para futuros Sprints se dejó un
procedimiento para capturar las métricas de flujo desde el inicio. Esta conclusión es una síntesis
posterior de los artefactos del proyecto, no la conclusión literal de la sesión del 25/11/2026.
