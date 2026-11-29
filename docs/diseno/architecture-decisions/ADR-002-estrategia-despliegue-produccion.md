# ADR-002: Estrategia de Despliegue en Producción y Disponibilidad de Servicio

* **Estado:** Aceptado; workflow configurado, pendiente de primera validación remota de Producción
* **Fecha:** 2026-11-29
* **Autores:** Célula de Desarrollo AgroValle Connect
* **Contexto Técnico:** Asignatura Ingeniería de Software II - UNIAJC

---

## 1. Contexto y Problemática

El proyecto integrador **AgroValle Connect** conecta a productores agrícolas del Valle del Cauca con compradores comerciales urbanos. Staging se conserva separado para pruebas funcionales; el servicio productivo ya está configurado en Render y requiere:

1. Separación de variables de entorno y secretos entre Staging y Producción.
2. Despliegue automatizado después de que CI y el despliegue de Staging terminen correctamente.
3. Verificación del endpoint de salud, del perfil `prod` y de la conexión a PostgreSQL.

---

## 2. Opciones Consideradas

### Opción 1: Despliegue en Contenedores Kubernetes (GKE / EKS)
- **Ventajas:** Máxima escalabilidad horizontal, orquestación granular, balanceo avanzado y soporte nativo para despliegues *Canary* o *Blue/Green*.
- **Desventajas:** Alta complejidad operativa, sobrecosto de administración de clúster para la escala inicial del proyecto y curva de aprendizaje pronunciada.

### Opción 2: Plataforma de Contenedores Gestionada (AWS ECS / Google Cloud Run / Render Pro)
- **Ventajas:** Ejecución de contenedores Docker con autoescalado elástico, certificados SSL automáticos, soporte de *Zero-Downtime Rolling Updates* y costos proporcionales al consumo real.
- **Desventajas:** Menor flexibilidad en la configuración de redes de bajo nivel en comparación con Kubernetes.

### Opción 3: Despliegue en Máquinas Virtuales IaaS Tradicionales (Compute Engine / EC2)
- **Ventajas:** Control total del sistema operativo y configuración del servidor web.
- **Desventajas:** Mantenimiento manual de parches de seguridad, configuración compleja de balanceadores y dificultad para automatizar despliegues continuos sin herramientas externas.

---

## 3. Decisión Adoptada

Se adopta **Render** para el servicio productivo separado de Staging:

1. **Estrategia de despliegue:** `.github/workflows/cd.yml` ejecuta CI, despliega Staging y luego Producción ante cambios integrados en `main`.
2. **Secretos de GitHub Actions:** `PROD_DEPLOY_HOOK_URL` y `PROD_URL`; los valores no se almacenan en el repositorio. La aplicación recibe en Render las variables de base de datos y JWT (`DB_URL_VAR`, `DB_USER_VAR`, `DB_PASS_VAR`, `JWT_SECRET_VAR`) y activa `SPRING_PROFILES_ACTIVE=prod`.
3. **Health check:** `GET /api/v1/estado` debe responder HTTP 200 con perfil `prod`, estado `OK` y `PostgreSQL Connected`. El workflow falla si falta un secreto o no se cumple esa respuesta.
4. **Release tag:** `v3.0.0-final` se publica en el commit aprobado de `main` después del PR y CI, según [`versionamiento.md`](../../versionamiento.md); no es un disparador anticipado del despliegue.

---

## 4. Consecuencias y Mantenibilidad

### Consecuencias Positivas:
- El mismo pipeline valida la compilación, las pruebas, el despliegue a Staging y la salud de Producción.
- Los hooks de despliegue y la URL de salud no se exponen en el código fuente.
- El perfil productivo selecciona explícitamente sus variables de entorno y valida la conexión a PostgreSQL.

### Consecuencias Negativas / Mitigaciones:
- Todo cambio aprobado en `main` activa el despliegue productivo, por lo que la protección de rama, PR, revisión y CI son controles obligatorios.
- La configuración del workflow no demuestra por sí misma la disponibilidad remota; la primera ejecución debe quedar en verde antes de afirmar que Producción respondió correctamente.
