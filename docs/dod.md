# Definition of Done (DoD) — Contrato de Calidad AgroValle Connect

**Institución Universitaria Antonio José Camacho**  
**Facultad de Ingeniería | Programa de Ingeniería de Sistemas**  
**Asignatura:** Ingeniería de Software II | **Período:** 2-2026  
**Docente:** Paola Andrea Bedoya Toro  
**Proyecto Integrador:** AgroValle Connect (Plataforma Agrícola del Valle del Cauca)  
**Marco Normativo de Calidad:** ISO/IEC 25010 & ISO/IEC/IEEE 29148:2018  
**Ubicación:** `docs/dod.md`  

---

## 1. Declaración de Compromiso y Principio de No Negociabilidad

En el marco metodológico ágil (Scrum / Scrumban) del proyecto **AgroValle Connect**, la **Definition of Done (DoD)** constituye el acuerdo contractual vinculante de calidad entre el equipo de desarrollo y el Product Owner (Docente). 

> **Regla de Oro:** Ninguna Historia de Usuario (HU), tarea técnica o incremento de software puede ser promovido al estado **Done**, integrado a la rama `develop` o desplegado en `main` si no cumple satisfactoriamente el **100% de los criterios** descritos en este contrato.

---

## 2. Matriz de Criterios del Definition of Done (Evolución Sprints 1 a 4)

La siguiente lista de verificación categoriza los requisitos del DoD alineados con los atributos de calidad de la norma **ISO/IEC 25010**:

### A. Adecuación Funcional y Pruebas Automatizadas (TDD)
- [x] **Criterios de Aceptación BDD:** HU-08 registra `EN_DESTINO`, permite al transportista asignado confirmar `ENTREGADA` y persiste una notificación consultable por el comprador. HU-13 y HU-14 requieren que la entrega esté completada. La Review de Sprint 4 conserva el hallazgo inicial y su actualización posterior.
- [x] **Pruebas Unitarias e Integración (JUnit 5 + Mockito):**
  - Cobertura de pruebas unitarias sobre toda la lógica de negocio en la capa de servicios (`@Service`).
  - Pruebas de integración sobre controladores REST mediante `MockMvc` validando códigos HTTP (200, 201, 400, 401, 403, 404).
  - Última verificación limpia con Spring Boot 3.5.16: 172 pruebas, 0 fallos, 0 errores y 0 omitidas (`clean verify`).
- [x] **Umbral Estricto de Cobertura JaCoCo:**
  - La ejecución de `./mvnw verify` (o `.\mvnw.cmd verify`) certifica una cobertura global superior o igual al **60%** en instrucciones y ramas.
  - Último reporte local verificado: **92,07% en instrucciones y 73,85% en ramas** (29/11/2026).

### B. Seguridad y Protección de Datos Sensibles
- [x] **Autenticación y Autorización Stateless (Spring Security + JWT):**
  - Endpoints protegidos mediante tokens criptográficos JWT firmados (HMAC-SHA256) con expiración controlada.
  - Roles implementados en `RolUsuario`: `AGRICULTOR` y `TRANSPORTISTA`. No existe un rol independiente de comprador; revisar este límite respecto a la autorización de las operaciones de compra y calificación.
- [x] **Cifrado de Contraseñas:** Ninguna credencial se persiste en texto plano; almacenamiento mediante hash irreversible con `BCryptPasswordEncoder`.
- [x] **Aislamiento de Secretos (Zero Hardcoded Secrets):**
  - Prohibición absoluta de credenciales, IPs o tokens quemados en código fuente o archivos versionados.
  - La aplicación obtiene DB/JWT desde variables de entorno de Render (`DB_URL_VAR`, `DB_USER_VAR`, `DB_PASS_VAR`, `JWT_SECRET_VAR`); GitHub Actions obtiene los hooks y URLs de salud desde Secrets.
  - El CD productivo requiere `PROD_DEPLOY_HOOK_URL` y `PROD_URL`; los valores son externos y no se guardan en el repositorio.

### C. Mantenibilidad, Clean Code y Patrones de Diseño
- [x] **Verificación Estática de Código (Checkstyle):**
  - Cero violaciones de estilo contra la configuración `checkstyle.xml` (Google Java Style Guide).
  - Imports limpios sin comodines (`.*`), indentación de 4 espacios, comentarios Javadoc en clases y métodos públicos, y variables inmutables con `final`.
- [x] **Arquitectura en 4 Capas Desacoplada:**
  - Separación estricta de responsabilidades: `controller` (HTTP/DTOs), `service` (negocio/transacciones), `repository` (Spring Data JPA) y `model` (entidades JPA).
- [x] **Patrones de Diseño GoF Implementados:**
  - **DTO:** Desacoplamiento total entre modelos JPA de base de datos y contratos REST de entrada/salida.
  - **Repository:** Abstracción del acceso a datos.
  - **Strategy:** Lógica de cálculo de tarifas y fletes logísticos intercambiable y desacoplada (`TarifaStrategy`).
  - **Observer:** Manejo desacoplado de eventos y notificaciones asíncronas (`ApplicationEventPublisher` y `@EventListener`).
- [x] **Clean Code Review:** Los dos hallazgos de `PagoService` se corrigieron y la aprobación por pares quedó registrada en el [PR #145](https://github.com/DilanStiven/Ingenieria-de-software/pull/145) por `@santiageao`; el control de CI pasó el 21 de noviembre de 2026. El alcance de la aprobación corresponde a los cambios del PR, no a una certificación integral de todos los criterios de esta lista.

### D. Persistencia y Control de Migraciones de Base de Datos
- [x] **Normalización Relacional en Tercera Forma Normal (3FN):** Esquema relacional libre de anomalías de inserción, actualización y borrado.
- [x] **Control de Versiones de BD con Flyway:**
  - Toda modificación de estructura se documenta mediante scripts SQL inmutables y versionados secuencialmente en `src/main/resources/db/migration/` (`V1__...` a `V22__...`).
  - La aplicación inicia y migra la base de datos automáticamente sin intervención manual.

### E. Integración y Despliegue Continuo (CI/CD DevOps)
- [x] **Pipeline de Integración Continua (CI):**
  - Todo Pull Request dispara automáticamente `.github/workflows/ci.yml` ejecutando compilación limpia, linter Checkstyle, suite JUnit 5 y verificación JaCoCo.
- [x] **Pipeline de Despliegue Continuo (CD):**
  - `.github/workflows/cd.yml` ejecuta CI, despliega Staging y después Producción en Render al integrarse cambios en `main`.
  - El job productivo valida que existan sus Secrets; si faltan, el deploy falla explícitamente.
- [x] **Verificación de Salud Remota (Health Check):**
  - El workflow CD posterior al PR #168 pasó en `main`, commit `b222687`. El job productivo verifica `/api/v1/estado` con HTTP 200, perfil `prod`, estado `OK` y PostgreSQL conectado; Staging también tiene una respuesta 200 verificada.

### F. Trazabilidad, Documentación y Gestión Ágil
- [x] **Estrategia de Ramificación GitFlow:**
  - Trabajo exclusivo en ramas `feature/HU-XX-descripcion`.
  - Integración a `develop` y `main` únicamente mediante Pull Requests con al menos 1 aprobación formal (Peer Review).
- [x] **Conventional Commits:** Historial de commits estandarizado con prefijos semánticos (`feat:`, `fix:`, `docs:`, `test:`, `chore:`).
- [x] **Automatización Pre-Commit (Husky):** Hook local que valida Checkstyle y pruebas antes de permitir cualquier commit.
- [ ] **Trazabilidad de Requerimientos y Diseño:**
  - Requerimientos formalizados bajo ISO/IEC/IEEE 29148:2018 y Backlog BDD en `docs/requirements/`.
  - Diagramas UML en `docs/diseno/architecture/diagramas-uml.md`. La guía usa HU-12/HU-13 para escenarios distintos a los del Backlog aprobado; HU-08, HU-13, HU-14 y HU-15 ya se implementaron según el Backlog. La demostración end-to-end en producción todavía requiere evidencia.
  - Decisiones de arquitectura en `docs/diseno/architecture-decisions/ADR-001-despliegue-staging-paas.md` y `ADR-002-estrategia-despliegue-produccion.md`.
  - [x] Publicar la velocidad verificable y un proxy de Lead Time con fuente y método en `docs/metrics/sprint-metrics-corte3.md`. El gráfico [Velocidad por Sprint (SP)](https://github.com/users/DilanStiven/projects/2/insights/4) confirma 10/9/12/9 SP; sus estimaciones y fechas de Sprint quedaron conciliadas con los Planning.
  - [ ] Completar para los Sprints ya cerrados las métricas que requieren historial: Burndown diario por Sprint, CFD con conteos diarios por estado y Cycle Time desde In Progress hasta Done. No hay fuente histórica verificable para reconstruirlas; la captura para próximos Sprints está definida en [`kanban-policies.md`](kanban-policies.md) con plantillas en `docs/metrics/`.
- [x] **Release de entrega final:** El tag `v3.0.0-final` y la GitHub Release se publicaron sobre el commit `b222687` de `main`, después del PR #168 y de CI/CD ([PR #168](https://github.com/DilanStiven/Ingenieria-de-software/pull/168), [Release](https://github.com/DilanStiven/Ingenieria-de-software/releases/tag/v3.0.0-final)).
- [ ] **Tag interno de Sprint 4:** Publicar `v1.0.0` sobre el incremento estable aprobado de Sprint 4, según el versionamiento interno del proyecto. La guía oficial de entrega final exige `v3.0.0-final`; confirmar si también se requiere `v1.0.0` para esta entrega. Los tags retrospectivos `v0.1.0`, `v0.2.0` y `v0.3.0` identifican hitos anteriores; la política está en [`versionamiento.md`](versionamiento.md).

---

## 3. Ratificación y Firmas de la Célula Scrum

El equipo de desarrollo ratifica su compromiso con este contrato de calidad técnica, el cual ha guiado la evolución del producto desde el Sprint 0 hasta el cierre del Sprint 3 y la entrega final del Tercer Corte:

| Rol | Nombre Completo | Usuario GitHub | Firma de Compromiso |
|---|---|---|:---:|
| **Scrum Master** | Dilan Stiven Castillo Valencia | `@DilanStiven` | *Aprobado y Ratificado* |
| **Developer** | Kevin Estiven Lucumi Polo | `@Steven-L777` | *Aprobado y Ratificado* |
| **Developer** | Carlos Andres Rosales Lara | `@adnoireph` | *Aprobado y Ratificado* |
| **Developer** | Santiago Edilmo Hurtado Cuenu | `@santiageao` | *Aprobado y Ratificado* |

**Fecha de última actualización:** 30 de Noviembre de 2026
**Aprobación del Product Owner:** Paola Andrea Bedoya Toro (Docente Titular)
