# Versionamiento de AgroValle Connect

Este proyecto usa **Semantic Versioning (SemVer)** en tags Git para identificar los incrementos
de cada Sprint. Las etiquetas de los Sprints 1 a 3 se añaden retrospectivamente a los commits
históricos de `main`; representan hitos del código, no publicaciones binarias realizadas en esas
fechas.

## Versiones por Sprint

| Sprint | Versión | Commit objetivo | Estado |
|---|---|---|---|
| Sprint 1 | `v0.1.0` | `f84265b` — último commit de `main` previo al cierre registrado | Tag histórico |
| Sprint 2 | `v0.2.0` | `a08544c` — cierre documental del Segundo Corte | Tag histórico |
| Sprint 3 | `v0.3.0` | `7f300fb` — último commit de `main` antes del Sprint 4 | Tag histórico |
| Sprint 4 | `v1.0.0` | Commit final de Sprint 4 en `main` | Pendiente de integrar, verificar y aprobar el incremento |
| Entrega Tercer Corte | `v3.0.0-final` | Mismo commit final aprobado en `main` | Pendiente de crear después de cerrar el PR y validar CI/CD |

La guía de entrega final exige el nombre exacto `v3.0.0-final`. No se crea ese tag mientras el
incremento siga en una rama de trabajo o no haya pasado la revisión y los controles del repositorio;
se publica sobre el commit final aprobado de `main`.

## Reglas de uso

- Los tags son anotados. Los hitos históricos siguen `vMAJOR.MINOR.PATCH`; la etiqueta final
  conserva el sufijo exacto exigido por la guía de evaluación.
- Después del hito final, los cambios compatibles
  incrementan `MINOR`, las correcciones compatibles incrementan `PATCH` y los cambios incompatibles
  de API o comportamiento incrementan `MAJOR`.
- Los tags de release se publican sobre commits aprobados de `main`, después del PR y de CI. No se
  mueve ni reutiliza un tag ya publicado.
- La versión de un Sprint se refiere al estado de su incremento, no a la versión de Java ni a la
  versión de esquema de Flyway.

El número de versión Maven del artefacto (`pom.xml`) se administra por separado y debe revisarse
como parte de la publicación formal; el tag de Git no modifica automáticamente ese número.

Después de integrar el incremento en `main` y confirmar CI en verde, publicar el tag así:

```bash
git switch main
git pull --ff-only origin main
git tag -a v3.0.0-final -m "Entrega final AgroValle Connect"
git push origin v3.0.0-final
```

No ejecutar estos comandos desde una rama de trabajo ni antes de la aprobación del PR.
