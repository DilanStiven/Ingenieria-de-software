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
| Sprint 4 | `v1.0.0` | Incremento estable de Sprint 4 | No publicado; no exigido por la guía del Tercer Corte |
| Entrega Tercer Corte | `v3.0.0-final` | `b222687` — commit aprobado en `main` mediante PR #168 | Publicado; CI/CD pasó y existe GitHub Release |

La guía de entrega final exige el nombre exacto `v3.0.0-final`, y no exige tags `v1.0.0` ni
`v2.0.0`. No se crea el tag final mientras el
incremento siga en una rama de trabajo o no haya pasado la revisión y los controles del repositorio.
El tag se publicó sobre `b222687`, commit final aprobado en `main` mediante el PR #168, después de
validar CI/CD. Las actualizaciones documentales posteriores se integraron mediante el PR #170.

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

El siguiente procedimiento describe cómo se publicó el tag final; no debe repetirse ni reutilizarse:

```bash
git switch main
git pull --ff-only origin main
git tag -a v3.0.0-final -m "Entrega final AgroValle Connect"
git push origin v3.0.0-final
```

La publicación ya realizada está en
[`v3.0.0-final`](https://github.com/DilanStiven/Ingenieria-de-software/releases/tag/v3.0.0-final).
