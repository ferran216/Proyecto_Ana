# 📋 Documentación del Desarrollo del Proyecto ReUseAR

**Autor**: Ferran Latorre  
**Fecha**: Febrero 2026  
**Proyecto**: ReUseAR - Aplicación Android de Economía Circular

---

## 📑 Índice

1. [Introducción](#1-introducción)
2. [Concepto y Objetivos](#2-concepto-y-objetivos)
3. [Tecnologías Utilizadas](#3-tecnologías-utilizadas)
4. [Arquitectura del Proyecto](#4-arquitectura-del-proyecto)
5. [Implementación Detallada](#5-implementación-detallada)
6. [Características Implementadas](#6-características-implementadas)
7. [Base de Datos](#7-base-de-datos)
8. [Interfaz de Usuario](#8-interfaz-de-usuario)
9. [Problemas Encontrados y Soluciones](#9-problemas-encontrados-y-soluciones)
10. [Configuración de Gradle](#10-configuración-de-gradle)
11. [Conclusiones](#11-conclusiones)

---

## 1. Introducción

Este documento detalla el proceso completo de desarrollo de **ReUseAR**, una aplicación Android nativa desarrollada en Kotlin que promueve la sostenibilidad mediante el upcycling (reciclaje creativo) y el intercambio comunitario de objetos.

El proyecto parte de una base inicial llamada "Movies" y ha sido completamente transformado en una aplicación de economía circular con funcionalidades avanzadas.

---

## 2. Concepto y Objetivos

### 2.1 Propósito de la Aplicación

ReUseAR nace con el objetivo de:
- **Reducir residuos** mediante la reutilización creativa de objetos
- **Educar** a los usuarios en técnicas de upcycling
- **Conectar comunidades** para el intercambio de objetos
- **Gamificar** la sostenibilidad con un sistema de insignias y puntos
- **Medir el impacto** calculando el CO₂ ahorrado

### 2.2 Relación con la Sostenibilidad

La aplicación aborda varios Objetivos de Desarrollo Sostenible (ODS):
- **ODS 12**: Producción y Consumo Responsables
- **ODS 13**: Acción por el Clima
- **ODS 11**: Ciudades y Comunidades Sostenibles

---

## 3. Tecnologías Utilizadas

### 3.1 Lenguaje de Programación
- **Kotlin 1.9.22**: Lenguaje principal del proyecto
- **Java**: Solo archivos legacy heredados del proyecto original

### 3.2 Frameworks y Bibliotecas

#### Core Android
```gradle
// AndroidX Core
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat")
implementation("com.google.android.material:material")
implementation("androidx.constraintlayout:constraintlayout")
```

#### Navegación
```gradle
// Navigation Component
implementation("androidx.navigation:navigation-fragment-ktx")
implementation("androidx.navigation:navigation-ui-ktx")
```

#### Base de Datos
```gradle
// Room Database
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
kapt("androidx.room:room-compiler:2.6.1")
```

#### Componentes de UI
```gradle
// RecyclerView y otros componentes
implementation("androidx.recyclerview:recyclerview:1.3.2")
implementation("androidx.fragment:fragment-ktx:1.6.2")
implementation("androidx.activity:activity-ktx:1.8.2")
```

#### Lifecycle y ViewModel
```gradle
// Architecture Components
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
```

#### Carga de Imágenes
```gradle
// Coil para imágenes
implementation("io.coil-kt:coil:2.5.0")
```

#### Cámara
```gradle
// CameraX
implementation("androidx.camera:camera-core:1.3.1")
implementation("androidx.camera:camera-camera2:1.3.1")
implementation("androidx.camera:camera-lifecycle:1.3.1")
implementation("androidx.camera:camera-view:1.3.1")
```

#### Otros
```gradle
// WorkManager para notificaciones
implementation("androidx.work:work-runtime-ktx:2.9.0")

// Gson para JSON
implementation("com.google.code.gson:gson:2.10.1")
```

### 3.3 Versiones de SDK
- **minSdk**: 24 (Android 7.0 Nougat)
- **targetSdk**: 36 (Android 14+)
- **compileSdk**: 36
- **Java Version**: 11

---

## 4. Arquitectura del Proyecto

### 4.1 Patrón Arquitectónico: MVVM

El proyecto sigue el patrón **Model-View-ViewModel** recomendado por Google:

```
┌─────────────┐
│    View     │ ← Activities/Fragments (UI)
│  (XML + KT) │
└──────┬──────┘
       │ observa LiveData
       ↓
┌─────────────┐
│  ViewModel  │ ← Lógica de presentación
│             │
└──────┬──────┘
       │ llama métodos
       ↓
┌─────────────┐
│ Repository  │ ← Capa de abstracción de datos
│             │
└──────┬──────┘
       │ accede a
       ↓
┌─────────────┐
│     DAO     │ ← Acceso a datos (Room)
│  Database   │
└─────────────┘
```

### 4.2 Estructura de Paquetes

```
com.example.reusear/
│
├── data/
│   ├── models/          # Entidades del dominio
│   │   ├── UpcyclingProject.kt
│   │   ├── CommunityItem.kt
│   │   ├── Badge.kt
│   │   └── UserProfile.kt
│   │
│   ├── database/        # Room Database
│   │   ├── AppDatabase.kt
│   │   ├── ProjectDao.kt
│   │   ├── CommunityItemDao.kt
│   │   ├── BadgeDao.kt
│   │   ├── Converters.kt
│   │   └── SampleData.kt
│   │
│   └── repository/      # Repositorio central
│       └── ReUseARRepository.kt
│
└── ui/
    ├── activities/      # Actividades
    │   ├── MainActivity.kt
    │   ├── ProjectDetailActivity.kt
    │   ├── CommunityItemDetailActivity.kt
    │   └── AddCommunityItemActivity.kt
    │
    ├── fragments/       # Fragmentos
    │   ├── HomeFragment.kt
    │   ├── ProjectsFragment.kt
    │   ├── CommunityFragment.kt
    │   ├── BadgesFragment.kt
    │   └── ProfileFragment.kt
    │
    ├── adapters/        # Adaptadores RecyclerView
    │   ├── ProjectAdapter.kt
    │   ├── CommunityAdapter.kt
    │   └── BadgeAdapter.kt
    │
    └── viewmodels/      # ViewModels
        ├── ProjectViewModel.kt
        ├── CommunityViewModel.kt
        └── BadgeViewModel.kt
```

---

## 5. Implementación Detallada

### 5.1 Modelos de Datos

#### UpcyclingProject.kt
Representa un proyecto de upcycling con toda su información:

```kotlin
@Entity(tableName = "upcycling_projects")
data class UpcyclingProject(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val category: String,
    val difficulty: DifficultyLevel,
    val estimatedTime: Int,
    val materials: List<String>,
    val steps: List<String>,
    var isFavorite: Boolean = false,
    var isCompleted: Boolean = false,
    val co2Saved: Double,
    val points: Int,
    val imageUrl: String? = null
)

enum class DifficultyLevel {
    EASY, MEDIUM, HARD
}
```

**Campos importantes**:
- `difficulty`: Enum para nivel de dificultad
- `materials` y `steps`: Listas convertidas a JSON
- `co2Saved`: CO₂ estimado ahorrado al completar
- `points`: Puntos que otorga al completar

#### CommunityItem.kt
Representa objetos compartidos en la comunidad:

```kotlin
@Entity(tableName = "community_items")
data class CommunityItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val category: String,
    val condition: ItemCondition,
    val isOffered: Boolean, // true = ofrezco, false = busco
    val location: String,
    val contactInfo: String,
    val imageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val userId: String = "default_user"
)

enum class ItemCondition {
    NEW, LIKE_NEW, GOOD, USED, NEEDS_REPAIR
}
```

#### Badge.kt
Sistema de gamificación con insignias:

```kotlin
@Entity(tableName = "user_badges")
data class Badge(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val icon: String,
    val requirement: Int,
    val type: BadgeType,
    var currentProgress: Int = 0,
    var isUnlocked: Boolean = false,
    val unlockedAt: Long? = null
)

enum class BadgeType {
    PROJECTS_COMPLETED,
    ITEMS_SHARED,
    CO2_SAVED,
    STREAK_DAYS,
    DIFFICULTY_COMPLETED
}
```

### 5.2 Base de Datos Room

#### AppDatabase.kt
Configuración central de Room:

```kotlin
@Database(
    entities = [UpcyclingProject::class, CommunityItem::class, Badge::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun communityItemDao(): CommunityItemDao
    abstract fun badgeDao(): BadgeDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "reusear_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
```

**Características**:
- **Singleton pattern** para una única instancia
- **DatabaseCallback** para popular datos iniciales
- **TypeConverters** para convertir listas a JSON

#### Converters.kt
Conversión de tipos complejos:

```kotlin
class Converters {
    private val gson = Gson()
    
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType)
    }
}
```

### 5.3 DAOs (Data Access Objects)

#### ProjectDao.kt
Operaciones CRUD para proyectos:

```kotlin
@Dao
interface ProjectDao {
    @Query("SELECT * FROM upcycling_projects ORDER BY id DESC")
    fun getAllProjects(): LiveData<List<UpcyclingProject>>
    
    @Query("SELECT * FROM upcycling_projects WHERE isFavorite = 1")
    fun getFavoriteProjects(): LiveData<List<UpcyclingProject>>
    
    @Query("SELECT * FROM upcycling_projects WHERE isCompleted = 1")
    fun getCompletedProjects(): LiveData<List<UpcyclingProject>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: UpcyclingProject): Long
    
    @Update
    suspend fun updateProject(project: UpcyclingProject)
    
    @Query("UPDATE upcycling_projects SET isFavorite = :isFavorite WHERE id = :projectId")
    suspend fun updateFavoriteStatus(projectId: Long, isFavorite: Boolean)
    
    @Query("SELECT COUNT(*) FROM upcycling_projects WHERE isCompleted = 1")
    suspend fun getCompletedCount(): Int
}
```

### 5.4 Repository Pattern

#### ReUseARRepository.kt
Capa de abstracción que unifica todas las fuentes de datos:

```kotlin
// Ejemplo de código - Documentación
@Suppress("unused")
class ReUseARRepository(
    private val projectDao: ProjectDao,
    private val communityItemDao: CommunityItemDao,
    private val badgeDao: BadgeDao
) {
    // LiveData observables
    val allProjects: LiveData<List<UpcyclingProject>> = projectDao.getAllProjects()
    val allCommunityItems: LiveData<List<CommunityItem>> = communityItemDao.getAllItems()
    val allBadges: LiveData<List<Badge>> = badgeDao.getAllBadges()
    
    // Operaciones suspendidas (Coroutines)
    suspend fun insertProject(project: UpcyclingProject) = projectDao.insertProject(project)
    suspend fun toggleFavorite(projectId: Long, isFavorite: Boolean) =
        projectDao.updateFavoriteStatus(projectId, isFavorite)
    
    // Usar communityItemDao y badgeDao
    suspend fun getCompletedProjectsCount() = projectDao.getCompletedCount()
    suspend fun getOfferedItemsCount() = communityItemDao.getOfferedCount()
    suspend fun getUnlockedBadgesCount() = badgeDao.getUnlockedCount()
    
    // Lógica de insignias
    suspend fun checkAndUnlockBadges() {
        val completedCount = getCompletedProjectsCount()
        val sharedCount = getOfferedItemsCount()
        // Desbloquear insignias según progreso usando badgeDao
        if (completedCount >= 1) badgeDao.unlockBadge(1, System.currentTimeMillis())
    }
}
```

### 5.5 ViewModels

#### ProjectViewModel.kt
Gestión de estado para proyectos:

```kotlin
class ProjectViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ReUseARRepository
    
    val allProjects: LiveData<List<UpcyclingProject>>
    val favoriteProjects: LiveData<List<UpcyclingProject>>
    val completedProjects: LiveData<List<UpcyclingProject>>
    
    init {
        val database = AppDatabase.getDatabase(application)
        repository = ReUseARRepository(
            database.projectDao(),
            database.communityItemDao(),
            database.badgeDao()
        )
        allProjects = repository.allProjects
        favoriteProjects = repository.favoriteProjects
        completedProjects = repository.completedProjects
    }
    
    fun toggleFavorite(project: UpcyclingProject) = viewModelScope.launch {
        repository.toggleFavorite(project.id, !project.isFavorite)
    }
}
```

### 5.6 Adaptadores RecyclerView

#### ProjectAdapter.kt
Adaptador para lista de proyectos con DiffUtil:

```kotlin
class ProjectAdapter(
    private val onItemClick: (UpcyclingProject) -> Unit,
    private val onFavoriteClick: (UpcyclingProject) -> Unit
) : ListAdapter<UpcyclingProject, ProjectAdapter.ProjectViewHolder>(ProjectDiffCallback()) {
    
    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class ProjectViewHolder(
        private val binding: ItemProjectBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(project: UpcyclingProject) {
            binding.apply {
                projectTitle.text = project.title
                projectDifficulty.text = when (project.difficulty) {
                    DifficultyLevel.EASY -> "Fácil"
                    DifficultyLevel.MEDIUM -> "Medio"
                    DifficultyLevel.HARD -> "Difícil"
                }
                // Click listeners
                root.setOnClickListener { onItemClick(project) }
                favoriteButton.setOnClickListener { onFavoriteClick(project) }
            }
        }
    }
}
```

**Ventajas de DiffUtil**:
- Actualizaciones eficientes de RecyclerView
- Animaciones automáticas
- Mejor rendimiento

---

## 6. Características Implementadas

### 6.1 Sistema de Navegación

#### Bottom Navigation
Navegación principal con 5 secciones:
- 🏠 Inicio (HomeFragment)
- 🔨 Proyectos (ProjectsFragment)
- 🤝 Comunidad (CommunityFragment)
- 🏆 Insignias (BadgesFragment)
- 👤 Perfil (ProfileFragment)

#### Navigation Component
```xml
<!-- navigation/nav_graph.xml -->
<navigation>
    <fragment
        android:id="@+id/homeFragment"
        android:name="com.example.reusear.ui.fragments.HomeFragment" />
    <fragment
        android:id="@+id/projectsFragment"
        android:name="com.example.reusear.ui.fragments.ProjectsFragment" />
    <!-- ... -->
</navigation>
```

### 6.2 Catálogo de Proyectos de Upcycling

**8 proyectos implementados**:

1. **Maceteros con Botellas de Plástico**
   - Dificultad: Fácil
   - Tiempo: 30 minutos
   - CO₂ ahorrado: 0.5 kg

2. **Organizador de Escritorio con Latas**
   - Dificultad: Fácil
   - Tiempo: 45 minutos
   - CO₂ ahorrado: 0.8 kg

3. **Lámpara con Tarros de Cristal**
   - Dificultad: Media
   - Tiempo: 90 minutos
   - CO₂ ahorrado: 1.2 kg

4. **Bolso con Vaqueros Viejos**
   - Dificultad: Media
   - Tiempo: 120 minutos
   - CO₂ ahorrado: 2.5 kg

5. **Comedero para Pájaros**
   - Dificultad: Fácil
   - Tiempo: 40 minutos
   - CO₂ ahorrado: 0.6 kg

6. **Estantería con Cajas de Madera**
   - Dificultad: Difícil
   - Tiempo: 180 minutos
   - CO₂ ahorrado: 5.0 kg

7. **Posavasos con CDs**
   - Dificultad: Fácil
   - Tiempo: 20 minutos
   - CO₂ ahorrado: 0.3 kg

8. **Alfombra con Camisetas Viejas**
   - Dificultad: Media
   - Tiempo: 150 minutos
   - CO₂ ahorrado: 3.0 kg

### 6.3 Sistema de Comunidad

#### Funcionalidades
- Publicar objetos (Ofrezco/Busco)
- Filtrado por tipo (Ofertas/Solicitudes)
- Detalles del objeto con información de contacto
- Agregar fotos desde cámara o galería
- Categorización de objetos

#### Categorías Disponibles
- 📚 Libros
- 👕 Ropa
- 🔧 Herramientas
- 🪑 Muebles
- 🎮 Juguetes
- 💻 Electrónica
- 🍽️ Hogar
- 🎨 Manualidades

### 6.4 Sistema de Gamificación

#### 8 Insignias Implementadas

| Insignia | Requisito | Tipo |
|----------|-----------|------|
| 🌱 Primer Paso | Completar 1 proyecto | Proyectos |
| 🔧 Creador Novato | Completar 3 proyectos | Proyectos |
| 🎨 Artesano | Completar 5 proyectos | Proyectos |
| 🏆 Maestro del Reciclaje | Completar 10 proyectos | Proyectos |
| 🤝 Compartidor | Compartir 5 objetos | Comunidad |
| 🌍 Eco Guerrero | Ahorrar 10 kg CO₂ | Impacto |
| 💡 Innovador | Completar proyecto difícil | Dificultad |
| 🔥 Constante | Racha de 7 días | Rachas |

#### Progreso Visual
- Barra de progreso para cada insignia
- Opacidad reducida para insignias bloqueadas
- Fecha de desbloqueo visible

### 6.5 Dashboard de Estadísticas

El **HomeFragment** muestra:
- Total de proyectos completados
- Objetos compartidos en la comunidad
- CO₂ total ahorrado
- Puntos acumulados
- Racha actual y récord
- Últimos proyectos completados

---

## 7. Base de Datos

### 7.1 Tablas

#### upcycling_projects
```sql
CREATE TABLE upcycling_projects (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    description TEXT,
    category TEXT,
    difficulty TEXT,
    estimatedTime INTEGER,
    materials TEXT,  -- JSON array
    steps TEXT,      -- JSON array
    isFavorite INTEGER DEFAULT 0,
    isCompleted INTEGER DEFAULT 0,
    co2Saved REAL,
    points INTEGER,
    imageUrl TEXT
)
```

#### community_items
```sql
CREATE TABLE community_items (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    description TEXT,
    category TEXT,
    condition TEXT,
    isOffered INTEGER,
    location TEXT,
    contactInfo TEXT,
    imageUrl TEXT,
    createdAt INTEGER,
    userId TEXT
)
```

#### user_badges
```sql
CREATE TABLE user_badges (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    description TEXT,
    icon TEXT,
    requirement INTEGER,
    type TEXT,
    currentProgress INTEGER DEFAULT 0,
    isUnlocked INTEGER DEFAULT 0,
    unlockedAt INTEGER
)
```

### 7.2 Datos de Ejemplo (SampleData.kt)

Al crear la base de datos, se populan automáticamente:
- 8 proyectos de upcycling predefinidos
- 8 insignias del sistema de gamificación
- Algunos objetos de comunidad de ejemplo

---

## 8. Interfaz de Usuario

### 8.1 Layouts Implementados

#### Activities
- `activity_main.xml`: Layout principal con BottomNavigationView
- `activity_project_detail.xml`: Detalles de un proyecto
- `activity_add_community_item.xml`: Formulario para añadir objetos
- `content_main.xml`: Contenedor para NavHostFragment

#### Fragments
- `fragment_home.xml`: Dashboard con estadísticas
- `fragment_projects.xml`: Lista de proyectos con filtros
- `fragment_community.xml`: Lista de objetos de comunidad
- `fragment_badges.xml`: Grid de insignias
- `fragment_profile.xml`: Perfil del usuario

#### Items (RecyclerView)
- `item_project.xml`: CardView para proyecto
- `item_community.xml`: CardView para objeto de comunidad
- `item_badge.xml`: CardView para insignia

### 8.2 ViewBinding

Uso de ViewBinding para acceso seguro a vistas:

```kotlin
class ProjectsFragment : Fragment() {
    private var _binding: FragmentProjectsBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProjectsBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
```

**Ventajas**:
- Type-safe
- Null-safe
- Sin necesidad de `findViewById()`

### 8.3 Temas y Estilos

#### Colores principales
```xml
<color name="green_primary">#4CAF50</color>
<color name="green_dark">#388E3C</color>
<color name="blue_secondary">#2196F3</color>
<color name="orange_accent">#FF9800</color>
```

#### Material Design
- CardViews con elevación
- FloatingActionButton para acciones principales
- Chips para filtros
- ProgressBar para progreso de insignias

---

## 9. Problemas Encontrados y Soluciones

### 9.1 Problema: Error de Plugin de Gradle

**Error**:
```
org.gradle.api.plugins.UnknownPluginException: 
Plugin [id: 'com.android.application', version: '8.13.1'] was not found
```

**Causa**: Versión incorrecta del plugin de Android Gradle (8.13.1 no existe)

**Solución**: Usar versión correcta en `libs.versions.toml`:
```toml
[versions]
agp = "8.3.1"  # en lugar de 8.13.1
```

### 9.2 Problema: Error en settings.gradle.kts

**Error**:
```
Unresolved reference: RepositoriesMode
```

**Causa**: Faltaba configuración de `dependencyResolutionManagement`

**Solución en settings.gradle.kts**:
```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
```

### 9.3 Problema: Conversión de Listas en Room

**Desafío**: Room no soporta listas de strings directamente

**Solución**: Crear TypeConverter con Gson:
```kotlin
class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>): String = 
        Gson().toJson(value)
    
    @TypeConverter
    fun toStringList(value: String): List<String> = 
        Gson().fromJson(value, object : TypeToken<List<String>>() {}.type)
}
```

### 9.4 Problema: Navegación entre Fragmentos

**Desafío**: Mantener estado al cambiar entre tabs

**Solución**: Usar Navigation Component con BottomNavigationView:
```kotlin
binding.bottomNavigation.setupWithNavController(navController)
```

### 9.5 Problema: Lifecycle de ViewBinding en Fragments

**Desafío**: Memory leaks si no se limpia el binding

**Solución**: Siempre limpiar en `onDestroyView()`:
```kotlin
override fun onDestroyView() {
    super.onDestroyView()
    _binding = null
}
```

---

## 10. Configuración de Gradle

### 10.1 build.gradle.kts (Project level)

```kotlin
plugins {
    alias(libs.plugins.android.application) apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
}
```

### 10.2 build.gradle.kts (App level)

```kotlin
plugins {
    alias(libs.plugins.android.application)
    id("kotlin-android")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.reusear"
    compileSdk = 36
    
    defaultConfig {
        applicationId = "com.example.reusear"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
    
    buildFeatures {
        viewBinding = true
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    
    kotlinOptions {
        jvmTarget = "11"
    }
}
```

### 10.3 settings.gradle.kts

```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Movies - copia"
include(":app")
```

### 10.4 libs.versions.toml

```toml
[versions]
agp = "8.3.1"
kotlin = "1.9.22"
appcompat = "1.6.1"
material = "1.11.0"

[libraries]
appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
```

---

## 11. Conclusiones

### 11.1 Objetivos Alcanzados

✅ **Aplicación funcional completa** con arquitectura MVVM  
✅ **Base de datos Room** con 3 tablas y relaciones  
✅ **Sistema de navegación** con Bottom Navigation y Navigation Component  
✅ **8 proyectos de upcycling** con detalles completos  
✅ **Sistema de comunidad** para intercambio de objetos  
✅ **Gamificación** con 8 insignias y sistema de progreso  
✅ **Cálculo de impacto ambiental** (CO₂ ahorrado)  
✅ **UI moderna** con Material Design  
✅ **ViewBinding** para acceso seguro a vistas  
✅ **Coroutines** para operaciones asíncronas  

### 11.2 Aprendizajes Clave

1. **Arquitectura MVVM**: Separación clara de responsabilidades
2. **Room Database**: ORM potente para SQLite
3. **LiveData y Coroutines**: Programación reactiva y asíncrona
4. **Navigation Component**: Gestión de navegación simplificada
5. **RecyclerView con DiffUtil**: Listas eficientes y animadas
6. **Material Design**: Componentes modernos de UI
7. **Gradle Kotlin DSL**: Configuración moderna de build

### 11.3 Posibles Mejoras Futuras

🔮 **Funcionalidades adicionales**:
- Sistema de chat entre usuarios
- Localización con mapas para intercambios
- Notificaciones push con WorkManager
- Compartir en redes sociales
- Sistema de valoraciones y comentarios
- Backend con Firebase/API REST
- Autenticación de usuarios
- Sincronización en la nube

🎨 **UI/UX**:
- Modo oscuro completo
- Animaciones más elaboradas
- Onboarding para nuevos usuarios
- Tutorial interactivo
- Personalización de perfil con avatar

📊 **Analíticas**:
- Gráficos de impacto ambiental
- Comparativas con otros usuarios
- Rankings de sostenibilidad
- Exportar estadísticas

### 11.4 Impacto del Proyecto

Este proyecto demuestra cómo la tecnología puede:
- **Educar** sobre sostenibilidad de forma interactiva
- **Motivar** comportamientos eco-responsables
- **Conectar** comunidades locales
- **Medir** el impacto ambiental individual
- **Gamificar** acciones positivas

---

## 📚 Referencias y Recursos

- [Android Developers - Guide to app architecture](https://developer.android.com/topic/architecture)
- [Room Database Documentation](https://developer.android.com/training/data-storage/room)
- [Navigation Component](https://developer.android.com/guide/navigation)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [Material Design](https://material.io/design)

---

**Fin del documento** 🎯

Este proyecto ha sido una experiencia completa de desarrollo Android nativo, aplicando las mejores prácticas recomendadas por Google y contribuyendo a la sostenibilidad ambiental.

