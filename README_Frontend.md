# DENVI-web · Frontend

Interfaz web de **DENVI** («Desarrollo de Niveles de Videojuegos»), nuestro lenguaje de dominio específico para describir niveles de videojuegos. Desde la página puedes conocer el lenguaje, descargarlo, aprenderlo con tutoriales y escribir y ejecutar programas `.dnv` directamente en el navegador.

El frontend no interpreta DENVI por sí mismo: manda el código al backend en Java (Spring Boot + ANTLR4) y muestra en tiempo real lo que el programa imprime.

---

## Qué incluye la página

| Ruta | Vista | Qué hace |
|------|-------|----------|
| `/` | `HomeView` | Página principal con cuatro secciones: **Inicio** (hero), **Instalación**, **Descripción** del lenguaje y **Prueba** (un mini editor para correr código ahí mismo). |
| `/tutoriales` | `TutorialesView` | Dos modos de aprendizaje: **Documentación** (15 temas con explicación y ejemplos ejecutables) e **Interactivo** (15 niveles tipo juego). |
| `/editor` | `EditorView` | Editor completo: varios archivos, explorador, terminal interactiva, tema claro/oscuro, importar y exportar `.dnv`. |

### Inicio
- **Hero** con el logo, el lema «Programar también es *jugar*» y botones a la prueba y a los tutoriales.
- **Instalación**: pasos para descargar `DENVI-Windows.zip`, extraerlo y ejecutar `instalar-denvi.bat`, más los comandos para comprobar la instalación (`denvi`, `Get-Command denvi`) y para correr un programa (`denvi mi_programa.dnv`).
- **Descripción**: tarjetas con el propósito del lenguaje, su vocabulario gamer (Nivel, Zona, Portal, Suceso…), sus pocas palabras reservadas y su notación (`&variables`, `#constantes`, estructuras con mayúscula).
- **Prueba**: editor con números de línea (límite de 1500 caracteres), botón **Run/Stop**, terminal de salida y un botón para abrir el código en el editor completo.

### Tutoriales
- **Documentación**: 15 temas (introducción, tipos, asignación, expresiones, decisión, repetición, entrada, funciones, clases, escenarios, arreglos, sucesos, importar, nombres y errores). Cada tema trae ejemplos clasificados como *Básico*, *Intermedio* o *Avanzado* que se pueden ejecutar o abrir en el editor.
- **Interactivo**: un mapa de niveles en forma de camino que se desbloquean en orden. Cada lección mezcla pasos de explicación (`info`) con ejercicios:
  - `opcion`: opción múltiple
  - `completar`: llenar un hueco `___` en el código
  - `armar`: formar una línea de código con fichas
- Tienes **3 vidas** por lección; los ejercicios que fallas se repiten al final. Al terminar ganas **estrellas (1 a 3) y XP**. El progreso se guarda en `localStorage` (clave `denvi-progreso`).
- La mascota de DENVI acompaña cada nivel con tres estados: saluda (nivel actual), celebra (completado) o duerme (bloqueado).

### Editor
- Varias pestañas de archivo, crear archivo nuevo, importar (solo `.dnv`) y descargar el archivo actual.
- Explorador y terminal que se pueden ocultar, y terminal que cambia de alto arrastrando.
- Tema claro/oscuro guardado en `localStorage` (`denvi-tema`).
- Atajos: `Ctrl + Enter` ejecuta, `Ctrl + B` muestra/oculta el explorador, `Ctrl + J` muestra/oculta la terminal y `Tab` inserta dos espacios.
- La terminal es **interactiva**: si el programa usa `ObtDatos`, aparece un campo para que escribas la entrada.

---

## Tecnologías

| Tecnología | Uso |
|------------|-----|
| [Vue 3](https://vuejs.org/) (Composition API) | Framework de la interfaz |
| [Vite](https://vite.dev/) | Servidor de desarrollo y empaquetado |
| [Vue Router](https://router.vuejs.org/) | Rutas `/`, `/tutoriales` y `/editor` (con carga diferida de las dos últimas) |
| [Pinia](https://pinia.vuejs.org/) | Estado global (código que pasa al editor y progreso de tutoriales) |
| [Tailwind CSS 4](https://tailwindcss.com/) (`@tailwindcss/vite`) | Estilos y paleta de colores propia |
| [Lucide](https://lucide.dev/) (`lucide-vue-next`) | Íconos |
| [Fontsource](https://fontsource.org/) | Fuentes locales: Space Grotesk, Pixelify Sans, JetBrains Mono, Nunito y Press Start 2P |
| WebSocket nativo | Ejecución de programas en tiempo real con el backend |
| `vite-plugin-vue-devtools` | Herramientas de depuración en desarrollo |

---

## Estructura de carpetas

```
frontend/
├── index.html
├── package.json
├── vite.config.js          # Plugins, alias @ y proxy hacia el backend
├── jsconfig.json
├── public/
│   ├── favicon.ico
│   ├── mascota.png
│   └── img/                # Logos, ilustraciones y la mascota en pixel art
└── src/
    ├── main.js             # Crea la app, registra Pinia, router y fuentes
    ├── App.vue             # NavBar + RouterView + FooterBar + diálogo global
    ├── assets/
    │   └── main.css        # Tailwind, colores/fuentes del tema y animaciones
    ├── router/
    │   └── index.js
    ├── views/
    │   ├── HomeView.vue
    │   ├── TutorialesView.vue
    │   └── EditorView.vue
    ├── components/
    │   ├── layout/         # NavBar.vue, FooterBar.vue
    │   ├── home/           # HeroSection, InstalacionSection, DescripcionSection, PruebaSection, CartaInfo
    │   ├── tutoriales/     # TemaDetalle.vue
    │   ├── interactivo/    # ModoInteractivo.vue, Leccion.vue, MonitoDenvi.vue
    │   ├── TerminalSalida.vue
    │   └── DialogoDenvi.vue
    ├── composables/
    │   ├── useEjecucion.js # Conexión WebSocket para ejecutar código
    │   └── useDialogo.js   # Reemplazo de confirm()/prompt() con el diseño de DENVI
    ├── stores/
    │   ├── editor.js       # Código que se manda al editor desde otras vistas
    │   └── progreso.js     # Estrellas y XP de los niveles
    ├── services/
    │   └── api.js          # Alternativa REST: POST /api/ejecutar
    └── data/
        ├── temas.js        # Texto de los 15 temas de la documentación
        ├── ejemplosTema.js # Ejemplos ejecutables por tema
        ├── niveles.js      # Pasos de cada nivel interactivo
        └── ejemplos.js     # Archivos de ejemplo del editor
```

---

## Instalación y ejecución

### Requisitos
- **Node.js** `^22.18.0` o `>=24.12.0` (según `engines` en `package.json`).
- El **backend de DENVI** corriendo en `http://localhost:8080` para poder ejecutar código (ver `README_JAVA.md` en la raíz del repo). Sin backend la página carga, pero al ejecutar aparece: *«No se pudo conectar con el servidor de DENVI. ¿Está corriendo el backend?»*

### Pasos

```sh
git clone https://github.com/Christi0-0R/DENVI-web.git
cd DENVI-web/Denvi-web/frontend
npm install
npm run dev
```

La página queda en `http://localhost:5173`. Como `vite.config.js` usa `host: true`, también se puede abrir desde otros equipos de la red con la IP de la máquina.

### Otros comandos

```sh
npm run build     # Genera la versión de producción en dist/
npm run preview   # Sirve localmente la versión ya compilada
```

### Conexión con el backend

En desarrollo, Vite redirige las peticiones al backend con un proxy:

| Ruta del frontend | Destino |
|-------------------|---------|
| `/api` | `http://localhost:8080` |
| `/ws`  | `ws://localhost:8080` |

Si el backend está en otra dirección, se pueden definir estas variables en un archivo `.env`:

```env
VITE_WS_URL=ws://mi-servidor:8080/ws/ejecutar
VITE_API_URL=http://mi-servidor:8080/api/ejecutar
```

### Protocolo de ejecución (WebSocket `/ws/ejecutar`)

| Dirección | Mensaje |
|-----------|---------|
| Frontend → backend | `{ "tipo": "ejecutar", "codigo": "..." }` |
| Frontend → backend | `{ "tipo": "entrada", "texto": "..." }` cuando el programa pide un dato |
| Backend → frontend | `salida` (texto impreso), `entrada` (el programa espera un dato), `error` (categoría, detalle, traza) y `fin` |

---

## Cómo se creó la página

### 1. Base del proyecto
El proyecto empezó con la plantilla oficial de Vue + Vite, con Vue Router y Pinia. Luego se agregó Tailwind CSS 4 como plugin de Vite y se configuró el proxy hacia el backend en Java.

### 2. Identidad visual
Como DENVI es un lenguaje para crear videojuegos, la página tiene un estilo **gamer / pixel art**:
- Paleta propia definida en `@theme` dentro de `main.css`: `pri` (naranja), `caf` (café), `crema`, `noche` (morado oscuro), `mor` (morado), `aqu` (aqua), `azu` (azul) y `lila` (fondo).
- **Pixelify Sans** para títulos, **Space Grotesk** para texto y **JetBrains Mono** para código.
- Detalles decorativos en CSS: cuadritos pixel, destellos (`✦`) que brillan, elementos que flotan y un cursor que parpadea.
- Botones con sombra sólida inferior que se "hunden" al presionarlos, como botones de un juego.
- Logos, ilustraciones y la mascota dibujados para el proyecto (`public/img/`).

### 3. Orden de construcción
Según el historial del repositorio, la página se armó por etapas:
1. **Proyecto Vue inicial** y configuración del `.gitignore`.
2. **Home**: navbar, hero, descripción del lenguaje y sección de prueba.
3. **Refinaciones** de la base.
4. **Documentación**: los 15 temas con sus ejemplos.
5. **Tutoriales interactivos y conexión con la API**: niveles tipo juego y ejecución real contra el backend.
6. **Sección de instalación**, con correcciones a la URL de descarga y a los pasos.
7. **Imágenes, logos e ícono pixel** para reemplazar los espacios reservados para dibujos.

### 4. Decisiones de diseño
- **Contenido separado de los componentes**: los temas, ejemplos y niveles viven en `src/data/` como objetos de JavaScript. Para agregar un tema o un nivel solo se edita ese archivo, sin tocar los componentes.
- **WebSocket en lugar de una sola petición HTTP**: así la salida aparece mientras el programa corre, se puede detener a medio camino y se le puede pedir datos al usuario (`ObtDatos`) desde la terminal del navegador.
- **Un solo composable para ejecutar** (`useEjecucion`), reutilizado por la sección de prueba, la documentación, las lecciones y el editor.
- **Diálogos propios** (`useDialogo` + `DialogoDenvi.vue`) en lugar de `confirm()` y `prompt()` del navegador, para que coincidan con el diseño.
- **Progreso local**: las estrellas, el XP y el tema del editor se guardan en `localStorage`, sin cuentas de usuario. Repetir un nivel ya completado solo da 5 XP para no regalar puntos.
- **Navegación por secciones**: la navbar marca la sección visible con `IntersectionObserver` y hace scroll suave con los enlaces `#inicio`, `#instalacion`, `#descripcion` y `#prueba`.
- **Interfaz en español** de principio a fin, igual que el lenguaje.
