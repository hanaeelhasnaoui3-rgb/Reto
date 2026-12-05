# GymApp Web

Aplicación web de rutinas de gimnasio desarrollada con **Angular y TypeScript** como parte del Reto 1 de segundo curso de Desarrollo de Aplicaciones Multiplataforma (DAM).

## 1. Descripción del proyecto

GymApp Web permite consultar rutinas de entrenamiento, filtrarlas según su nivel de dificultad, buscar rutinas por nombre y visualizar los ejercicios y las series que componen cada entrenamiento.

La aplicación utiliza datos en formato JSON y presenta una interfaz organizada en un listado de rutinas y una zona de detalles.

## 2. Objetivos

- Mostrar las rutinas disponibles a partir de un archivo JSON.
- Permitir la búsqueda de rutinas por nombre.
- Filtrar las rutinas por nivel de dificultad.
- Visualizar los ejercicios y las series de cada rutina.
- Calcular la duración total de los ejercicios y entrenamientos.
- Mostrar mensajes de carga, error y ausencia de resultados.
- Ofrecer una interfaz adaptable a diferentes tamaños de pantalla.
- Comprobar el funcionamiento mediante pruebas automatizadas.

## 3. Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Angular | Desarrollo de la aplicación web |
| TypeScript | Lógica y tipado de datos |
| HTML | Estructura de las interfaces |
| CSS | Diseño y estilos |
| HttpClient | Obtención de datos JSON |
| Signals | Gestión reactiva de los datos y estados |
| Playwright | Pruebas automatizadas |
| Git y GitHub | Control de versiones |

## 4. Estructura de los datos

La aplicación trabaja con tres entidades principales:

**Workout:** representa una rutina de entrenamiento. Contiene nombre, descripción, nivel, vídeo y una lista de ejercicios.

**Ejercicio:** representa una actividad dentro de una rutina. Contiene nombre, descripción, tiempo de descanso y una lista de series.

**Serie:** representa una parte del ejercicio. Contiene nombre, fotografía, repeticiones y duración en segundos.

La estructura de los datos es:

```text
Gimnasio
  └── Workouts
       └── Ejercicios
            └── Series
```

El archivo JSON de referencia contiene:

| Elemento | Cantidad |
|---|---:|
| Workouts | 14 |
| Ejercicios | 42 |
| Series | 101 |
| Niveles | 0 a 4 |

## 5. Funcionalidades

### 5.1. Listado de rutinas

La pantalla principal muestra las rutinas disponibles con información como el nombre, el nivel de dificultad, el número de ejercicios y la duración total.

Al seleccionar una rutina, se muestra su información detallada.

### 5.2. Filtro por nivel

Los entrenamientos se agrupan en cuatro categorías:

| Categoría | Niveles | Rutinas del JSON |
|---|---|---:|
| Todos | 0–4 | 14 |
| Principiante | 0–1 | 6 |
| Intermedio | 2–3 | 6 |
| Avanzado | 4 | 2 |

### 5.3. Búsqueda de rutinas

El buscador permite localizar rutinas escribiendo parte de su nombre.

La búsqueda no distingue entre mayúsculas y minúsculas, se actualiza mientras se escribe y puede combinarse con el filtro por nivel.

El botón **Limpiar filtros** permite recuperar el listado completo.

### 5.4. Detalle de entrenamientos

Al seleccionar una rutina se muestra su descripción y la relación de ejercicios.

Cada ejercicio incluye información sobre su nombre, descripción, duración, descanso y número de series.

También se puede acceder a los detalles de las series.

### 5.5. Cálculo de tiempos

La duración de cada ejercicio se calcula sumando la duración de todas sus series y un descanso por cada serie, incluida la última.

**Fórmula:**

```text
Tiempo del ejercicio =
Suma de duraciones de las series
+ (Número de series × Descanso)
```

La duración total de un workout es la suma de las duraciones de sus ejercicios.

Ejemplos del JSON:

| Elemento | Duración |
|---|---|
| Plancha abdominal | 03:47 |
| Puente de glúteos | 01:35 |
| Sesión de Pilates Core | 05:22 |
| Fuerza de piernas | 08:20 |

Los tiempos se muestran en formato `mm:ss`.

### 5.6. Estados de la aplicación

La aplicación contempla los siguientes estados:

- **Carga:** mientras se obtienen los datos.
- **Error:** cuando no se pueden recuperar las rutinas.
- **Sin resultados:** cuando ninguna rutina coincide con los filtros seleccionados.
- **Contenido disponible:** cuando los datos se han cargado correctamente.

## 6. Obtención de datos

Los datos se recuperan mediante `HttpClient` desde un archivo JSON alojado en GitHub.

URL de origen:

https://raw.githubusercontent.com/HAJAR-NASSIT/gymweb-json/refs/heads/main/gimnasio_comun.json

El servicio de Angular almacena los workouts y gestiona los estados de carga y error mediante Signals.

## 7. Instalación y ejecución

### Requisitos

- Node.js y npm compatibles con la versión de Angular utilizada.
- Angular CLI.
- Navegador web.
- Git, opcional para clonar el repositorio.

### Instalación

Clonar el repositorio del proyecto o descargar su código fuente.

Desde la carpeta `gymapp-web`, instalar las dependencias:

```bash
npm install
```

Iniciar el servidor de desarrollo:

```bash
ng serve
```

Abrir en el navegador:

```text
http://localhost:4200
```

### Compilación

Para comprobar que el proyecto se compila correctamente:

```bash
npx ng build
```

## 8. Pruebas automatizadas con Playwright

Se utiliza Playwright para comprobar el funcionamiento de la aplicación mediante pruebas de extremo a extremo (E2E).

### Instalación

Si Playwright todavía no está configurado:

```bash
npm init playwright@latest
```

### Ejecución de pruebas

Primero, iniciar Angular:

```bash
ng serve
```

Después, abrir otro terminal y ejecutar:

```bash
npx playwright test tests/gymapp.spec.ts --ui
```

También se pueden ejecutar desde la terminal:

```bash
npx playwright test tests/gymapp.spec.ts
```

### Pruebas implementadas

La batería de pruebas incluye comprobaciones de:

1. Carga inicial de las rutinas.
2. Número de workouts disponibles.
3. Filtrado por nivel principiante.
4. Filtrado por nivel intermedio.
5. Filtrado por nivel avanzado.
6. Visualización de datos procedentes del JSON.
7. Estados de carga y error.
8. Recuperación de datos mediante reintento.
9. Selección de workouts.
10. Visualización de ejercicios y series.
11. Actualización de detalles al cambiar de workout.
12. Cálculo de tiempos.
13. Búsqueda parcial por nombre.
14. Búsqueda sin distinguir mayúsculas y minúsculas.
15. Combinación de búsqueda y filtros.
16. Restablecimiento de filtros.
17. Mensajes cuando no existen resultados.
18. Adaptación a pantallas móviles y tabletas.
19. Validación de la estructura y cantidades del JSON.

**Estado de las pruebas:** los cuatro primeros tests de carga y filtrado se han ejecutado correctamente. La batería ampliada está preparada para su ejecución y validación.

## 9. Relación con la rúbrica

| Criterio | Implementación o comprobación |
|---|---|
| Organización de interfaces y componentes | Modelos de datos y separación de responsabilidades |
| Carga de datos | HttpClient, Signals y gestión de estados |
| Visualización y selección | Listado, detalle, ejercicios y series |
| Pipes | Formato de duración; verificar implementación del pipe personalizado |
| Filtro por nivel | Todos, Principiante, Intermedio y Avanzado |
| Búsqueda | Búsqueda parcial e integración con filtros |
| Tiempo total | Cálculo de duraciones y descansos |
| Diseño y usabilidad | Interfaz responsive; pendiente validación completa |
| Sin resultados | Mensaje informativo cuando no hay coincidencias |
| Publicación y documentación | README y publicación pendiente de confirmar |

## 10. Control de versiones

El proyecto utiliza Git y GitHub para registrar los cambios realizados durante el desarrollo.

Se recomienda mantener commits descriptivos, por ejemplo:

```text
Implementar carga de workouts con HttpClient
Añadir filtro por nivel y búsqueda
Implementar detalle de ejercicios y series
Calcular duración total de workouts
Añadir pruebas automatizadas con Playwright
Actualizar documentación del proyecto
```

## 11. Publicación

**URL de la aplicación:** pendiente de añadir tras el despliegue.

**Repositorio de código:** pendiente de añadir la URL del repositorio correspondiente.

La aplicación deberá publicarse en GitHub Pages u otra plataforma compatible y comprobarse desde un navegador externo.

## 12. Estado del proyecto

La aplicación dispone de las funcionalidades principales de consulta, filtrado, búsqueda y visualización de entrenamientos.

Las primeras cuatro pruebas automatizadas de Playwright se han completado correctamente.

Antes de la entrega final quedan por verificar la batería completa de pruebas, el funcionamiento responsive, la compilación de producción, la implementación del pipe personalizado, la estructura interna de componentes y la publicación de la aplicación.

## 13. Contexto académico

**Proyecto:** GymApp Web  
**Ciclo formativo:** Desarrollo de Aplicaciones Multiplataforma (DAM)  
**Curso:** Segundo curso, 2026/2027  
**Centro:** CIFP Elorrieta-Errekamari  
**Tipo:** Proyecto académico — Reto 1
