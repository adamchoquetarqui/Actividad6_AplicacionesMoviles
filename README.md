# Buscador de Libros - Aplicación Android
![Captura portada](Portada.jpg)
**Materia:** Aplicaciones Móviles I  
**Universidad:** Universidad Privada Domingo Savio  
**Estudiante:** Adam Fabio Choquetarqui Villca  

Una aplicación móvil híbrida para buscar libros utilizando la Google Books API, con funcionalidades de favoritos y almacenamiento local, diseñada con los colores institucionales de la UPDS.

## Características

### 🔍 Búsqueda de Libros

- Campo de búsqueda intuitivo
- Integración con Google Books API
- Resultados en tiempo real
- Información detallada: título, autor, descripción, fecha de publicación, páginas, categorías

### ❤️ Sistema de Favoritos
- Añadir/quitar libros de favoritos
- Almacenamiento local con StateFlow
- Sincronización entre pantallas
- Vista dedicada de favoritos

### 📱 Interfaz de Usuario
- Diseño Material Design 3 con colores institucionales UPDS
- Navegación con bottom navigation
- Pantallas responsivas
- Estados de carga y manejo de errores
- Colores institucionales: Azul, Rojo, Verde y Blanco

### 🏗️ Arquitectura
- MVVM (Model-View-ViewModel)
- Jetpack Compose para la UI
- StateFlow para almacenamiento local
- Retrofit para llamadas API
- Coroutines para operaciones asíncronas
- Navigation Compose para navegación

## Pantallas

### 1. Pantalla de Búsqueda
![Captura Busqueda](Busqueda.jpg)
![Captura Resultados](Resultados.jpg)
- Campo de búsqueda con botón
- Lista de resultados con miniaturas
- Botones de favoritos en cada libro
- Estados de carga y mensajes de error

### 2. Pantalla de Detalles
![Captura Detalles](Detalles.jpg)
- Información completa del libro
- Imagen de portada en alta resolución
- Botón para añadir/quitar de favoritos
- Navegación de regreso

### 3. Pantalla de Favoritos
![Captura Favoritos](Favoritos.jpg)
- Lista de libros guardados localmente
- Acceso rápido a detalles
- Estado vacío informativo

## Requisitos Técnicos

- **Android API**: 26+ (Android 8.0 Oreo)
- **Kotlin**: 2.0.21
- **Jetpack Compose**: 2024.09.00
- **Retrofit**: 2.9.0
- **Coil**: 2.5.0

## Instalación y Configuración

1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Sincroniza las dependencias de Gradle
4. Antes de ejecutar o subir el proyecto, reemplaza el placeholder de la API key por una clave propia:
   - Archivo `app/src/main/java/com/example/buscadordelibros/network/GoogleBooksApiService.kt`
     - Reemplaza "Aqui va tu api key" por tu clave de Google Books API
   - Opcional: configura la clave desde variables de entorno/gradle properties para mayor seguridad
5. Ejecuta la aplicación en un dispositivo o emulador

> Nota de seguridad: Nunca subas claves reales al repositorio. Mantén "Aqui va tu api key" en el código público y usa claves reales solo en entornos privados/CI con variables de entorno.

## Uso

1. **Búsqueda**: Escribe el título, autor o tema del libro en el campo de búsqueda
2. **Resultados**: Revisa la lista de libros encontrados
3. **Detalles**: Toca en un libro para ver información completa
4. **Favoritos**: Usa el botón de corazón para guardar libros favoritos
5. **Navegación**: Cambia entre búsqueda y favoritos usando la barra inferior

## API Key

La aplicación usa Google Books API. En este repositorio el valor está reemplazado por el placeholder "Aqui va tu api key". Debes generar tu propia API key en Google Cloud Console (habilitando Google Books API) y colocarla localmente antes de ejecutar.

## Estructura del Proyecto

```
app/src/main/java/com/example/buscadordelibros/
├── data/           # Modelos de datos
├── network/        # Servicios de API
├── ui/            # ViewModels y componentes de UI
│   ├── components/ # Componentes reutilizables
│   ├── navigation/ # Navegación de la app
│   └── screens/   # Pantallas principales
└── MainActivity.kt # Actividad principal
```

## Colores Institucionales UPDS

La aplicación utiliza los colores institucionales de la Universidad Privada Domingo Savio:
- **Azul**: Color principal para elementos destacados
- **Rojo**: Color de acento para botones y acciones importantes
- **Verde**: Color secundario para elementos complementarios
- **Blanco**: Color de fondo para mantener la claridad


## Soporte

Para soporte técnico o preguntas, por favor abre un issue en el repositorio.
