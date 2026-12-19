 
<div align="center">

# 📦 BIP BIP PAPEL

### BACKEND · REST API · FULL STACK

*De una idea creativa a una aplicación web integrada.*

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)

![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=flat-square&logo=hibernate&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=flat-square&logo=postman&logoColor=white)
![AWS](https://img.shields.io/badge/AWS-232F3E?style=flat-square&logo=amazonwebservices&logoColor=white)
![Ubuntu](https://img.shields.io/badge/Ubuntu-E95420?style=flat-square&logo=ubuntu&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white)

---

**Arquitectura por capas · Persistencia relacional · Integración web · Despliegue**

[Arquitectura](#-arquitectura-del-sistema) •
[Funcionalidades](#-funcionalidades-e-integraciones) •
[API REST](#-api-rest) •
[Instalación](#-instalación-y-configuración) •
[Despliegue](#-despliegue-en-aws)

</div>

---

## 📖 Sobre el proyecto

**Bip Bip Papel** es una aplicación de comercio electrónico especializada en productos de papelería, regalos y artículos personalizables.

Su backend fue desarrollado con Java y Spring Boot mediante una API REST encargada de procesar solicitudes HTTP, administrar información persistente y establecer comunicación entre la interfaz web y una base de datos relacional MySQL.

El proyecto forma parte del programa **Java Full Stack Developer Jr. de Generation México**, integrando conocimientos de programación orientada a objetos, desarrollo web, bases de datos, control de versiones y despliegue de aplicaciones.

> El propósito del proyecto es construir una aplicación funcional mediante la integración de las diferentes tecnologías que conforman un entorno Full Stack.

## 🧰 Stack tecnológico

| Tecnología | Responsabilidad |
| :--- | :--- |
| Java 17 | Lenguaje principal del backend |
| Spring Boot 4.2.0 | Configuración y ejecución de la aplicación |
| Spring Web MVC | Controladores y comunicación HTTP |
| Spring Data JPA | Acceso y persistencia de datos |
| Hibernate | Mapeo objeto-relacional (ORM) |
| MySQL | Gestión de la base de datos relacional |
| JDBC | Conexión entre Java y MySQL |
| Gradle | Dependencias, compilación y empaquetado |
| Postman | Pruebas de endpoints |
| IntelliJ IDEA | Entorno de desarrollo |
| Git y GitHub | Control de versiones y colaboración |
| AWS | Infraestructura de despliegue |
| Ubuntu | Entorno de ejecución del servidor |

### Dependencias principales

El archivo `build.gradle` administra las dependencias necesarias para el funcionamiento del backend.

```groovy
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-webmvc'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-validation'
    runtimeOnly 'com.mysql:mysql-connector-j'
    testImplementation 'org.springframework.boot:spring-boot-starter-webmvc-test'
   testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```
Spring Boot administra las versiones de las dependencias compatibles con su configuración, mientras que Gradle se encarga de resolverlas y preparar el proyecto para su compilación.

---

## 🏗 Arquitectura del sistema

La aplicación utiliza una arquitectura por capas para separar responsabilidades, facilitar el mantenimiento y organizar el flujo de información.

```mermaid
flowchart TD
    A["Frontend<br/>HTML · CSS · JavaScript"]
    B["Controller<br/>Endpoints REST"]
    C["Service<br/>Lógica de negocio"]
    D["Repository<br/>Acceso a datos"]
    E["JPA / Hibernate"]
    F[("MySQL")]
    G["Model<br/>Entidades Java"]

    A <-->|HTTP / JSON| B
    B <--> C
    C <--> D
    D <--> E
    E <--> F
    G -.-> B
    G -.-> C
    G -.-> D

    style A fill:#1565C0,color:#fff
    style B fill:#2E7D32,color:#fff
    style C fill:#388E3C,color:#fff
    style D fill:#558B2F,color:#fff
    style E fill:#795548,color:#fff
    style F fill:#1565C0,color:#fff
    style G fill:#455A64,color:#fff
```

### Model

Representa las entidades del sistema mediante clases Java relacionadas con las tablas de MySQL.
Las anotaciones JPA permiten definir identificadores, columnas y relaciones entre entidades.

- `@Entity`: identifica una entidad persistente.
- `@Table`: establece la tabla correspondiente.
- `@Id`: identifica la clave primaria.
- `@GeneratedValue`: configura la generación de identificadores.
- `@Column`: establece propiedades de las columnas.
- `@ManyToOne`: representa relaciones de muchos a uno.
- `@JoinColumn`: define columnas de asociación.

### Repository

Contiene las interfaces responsables de la comunicación con la capa de persistencia.

Spring Data JPA proporciona métodos como:

```java
findAll();
findById(id);
save(entidad);
deleteById(id);
existsById(id);
```

Estas operaciones permiten administrar registros sin escribir manualmente todas las consultas SQL.

### Service

Centraliza la lógica de negocio y actúa como intermediario entre los controladores y los repositorios.
Sus responsabilidades incluyen la búsqueda, creación, actualización y eliminación de registros, así como el procesamiento de la información recibida.

### Controller

Expone los endpoints de la API REST y administra las solicitudes provenientes del cliente.

| Anotación | Función |
| :--- | :--- |
| `@RestController` | Define un controlador REST |
| `@RequestMapping` | Establece una ruta base |
| `@GetMapping` | Consulta información |
| `@PostMapping` | Crea registros |
| `@PutMapping` | Actualiza registros |
| `@DeleteMapping` | Elimina registros |
| `@RequestBody` | Recibe información JSON |
| `@PathVariable` | Recupera parámetros de la URL |

### Inyección de dependencias

Spring administra las instancias de los componentes y permite establecer sus dependencias mediante constructores.

Ejemplo del controlador de usuarios:

```java
private final UsuarioService service;

public ControladorUsuario(UsuarioService service) {
    this.service = service;
}
```

De esta manera, el controlador utiliza el servicio correspondiente sin crear manualmente una nueva instancia.

---

## 🗄 Base de datos

La persistencia de información se realiza mediante MySQL y un modelo relacional.
El esquema contempla seis tablas principales:

| Tabla | Responsabilidad |
| :--- | :--- |
| `usuario` | Información de usuarios |
| `categoria` | Clasificación de productos |
| `productos` | Catálogo de la tienda |
| `pedido` | Información general de compras |
| `detalle_pedido` | Productos asociados a pedidos |
| `mensaje_contacto` | Mensajes enviados por usuarios |

### Modelo relacional conceptual

```mermaid
erDiagram
    CATEGORIA ||--o{ PRODUCTOS : clasifica
    USUARIO ||--o{ PEDIDO : realiza
    PEDIDO ||--o{ DETALLE_PEDIDO : contiene
    PRODUCTOS ||--o{ DETALLE_PEDIDO : pertenece
    USUARIO ||--o{ MENSAJE_CONTACTO : envia
```

Las relaciones permiten organizar la información mediante claves primarias y foráneas, evitando duplicaciones innecesarias y favoreciendo la integridad referencial.
El diagrama representa el diseño conceptual del sistema. Las restricciones definitivas corresponden al esquema SQL y a las entidades JPA de la versión utilizada.

### Persistencia mediante ORM

Hibernate permite establecer una correspondencia entre los objetos Java y los registros de MySQL.

```mermaid
flowchart LR
    A["Objeto Java"] --> B["JPA"]
    B --> C["Hibernate"]
    C --> D["JDBC"]
    D --> E[("MySQL")]
```

El ORM facilita la conversión entre el modelo orientado a objetos y el modelo relacional.

---

## ⚡ Funcionalidades e integraciones

El desarrollo contempla doce áreas funcionales que permiten conectar las diferentes partes de la aplicación.

### 01 · Catálogo de productos

- Consulta de productos almacenados en MySQL.
- Recuperación de información mediante la API REST.
- Representación dinámica del catálogo.
- Comunicación entre productos y categorías.

### 02 · Administración de productos

- Creación de productos mediante solicitudes POST.
- Consulta de registros existentes.
- Integración de las operaciones de actualización y eliminación según los endpoints disponibles.

### 03 · Administración de categorías

- Organización del catálogo mediante categorías.
- Asociación de productos con su clasificación.
- Persistencia de relaciones mediante JPA.

### 04 · Registro y administración de usuarios

- Creación de usuarios.
- Consulta general e individual.
- Actualización de información.
- Operaciones de eliminación.

### 05 · Inicio de sesión y navegación

- Integración de formularios de acceso.
- Identificación de usuarios.
- Administración del estado de sesión desde el frontend.

Esta funcionalidad no equivale a un sistema de autenticación seguro mediante Spring Security.

### 06 · Diferenciación de administradores

- Separación de interfaces para clientes y administradores.
- Acceso a herramientas de administración desde el frontend.
- Integración de formularios para gestionar productos.

La autorización efectiva de operaciones desde el servidor constituye un área de mejora.

### 07 · Gestión del carrito

- Administración de productos seleccionados.
- Modificación de cantidades.
- Cálculo de importes.
- Preparación de información para el proceso de compra.

La persistencia del carrito mediante localStorage pertenece a la lógica del frontend.

### 08 · Procesamiento de pedidos

- Representación de compras mediante entidades.
- Asociación conceptual de pedidos con usuarios.
- Preparación de información para su almacenamiento.

### 09 · Detalles de pedido

- Asociación de productos con pedidos.
- Administración individual de registros.
- Operaciones CRUD sobre los detalles.

### 10 · Mensajes de contacto

- Recepción de información mediante formularios.
- Creación y consulta de mensajes.
- Actualización y eliminación.
- Asociación de mensajes con usuarios según el modelo relacional.

### 11 · Comunicación frontend-backend

- Centralización de rutas mediante `api.js`.
- Peticiones HTTP utilizando `fetch()`.
- Intercambio de información mediante JSON.
- Actualización dinámica de interfaces mediante JavaScript.
- Configuración de orígenes para la comunicación entre aplicaciones.

### 12 · Integración y distribución de la aplicación

- Organización de recursos estáticos.
- Integración del frontend con Spring Boot.
- Configuración de la conexión a MySQL.
- Preparación del proyecto para su compilación.
- Generación de un archivo JAR ejecutable.
- Preparación para su despliegue en infraestructura remota.

> Estas áreas describen el alcance trabajado durante la integración. La disponibilidad de cada operación debe verificarse en la versión final del proyecto.

---

## 🔌 API REST

La comunicación entre el frontend y el backend se realiza mediante solicitudes HTTP y respuestas en formato JSON.

### URL base

```text
http://localhost:8080/bipbippapel/v1
```

### Operaciones CRUD

| Método HTTP | Operación | Descripción |
| :---: | :---: | :--- |
| 🟢 `GET` | READ | Consultar información |
| 🔵 `POST` | CREATE | Crear registros |
| 🟠 `PUT` | UPDATE | Actualizar registros |
| 🔴 `DELETE` | DELETE | Eliminar registros |

### Usuarios

| Método | Endpoint |
| :--- | :--- |
| `GET` | `/usuarios` |
| `GET` | `/usuarios/{id_usuario}` |
| `POST` | `/usuarios` |
| `PUT` | `/usuarios/{id_usuario}` |
| `DELETE` | `/usuarios/{id_usuario}` |

### Mensajes de contacto

| Método | Endpoint |
| :--- | :--- |
| `GET` | `/mensajes-contacto` |
| `GET` | `/mensajes-contacto/{id_mensaje}` |
| `POST` | `/mensajes-contacto` |
| `PUT` | `/mensajes-contacto/{id_mensaje}` |
| `DELETE` | `/mensajes-contacto/{id_mensaje}` |

### Productos

| Método | Endpoint |
| :--- | :--- |
| `GET` | `/findAllProductos` |
| `POST` | `/findAllProductos` |

### Detalles de pedido

| Método | Endpoint |
| :--- | :--- |
| `GET` | `/findAllOrderDetails` |
| `GET` | `/findAllOrderDetails/{id}` |
| `POST` | `/findAllOrderDetails` |
| `PUT` | `/findAllOrderDetails/{id}` |
| `DELETE` | `/findAllOrderDetails/{id}` |

Todas las rutas anteriores utilizan el prefijo `/bipbippapel/v1`.

### Ciclo de una solicitud

```mermaid
sequenceDiagram
    participant F as Frontend
    participant C as Controller
    participant S as Service
    participant R as Repository
    participant M as MySQL

    F->>C: Solicitud HTTP
    C->>S: Ejecutar operación
    S->>R: Consultar o modificar
    R->>M: Operación SQL
    M-->>R: Resultado
    R-->>S: Entidad Java
    S-->>C: Resultado procesado
    C-->>F: Respuesta HTTP / JSON
```

### Ejemplo de consumo mediante JavaScript

```javascript
const API_URL = "/bipbippapel/v1";

async function obtenerProductos() {
    const respuesta = await fetch(
        `${API_URL}/findAllProductos`
    );

    if (!respuesta.ok) {
        throw new Error("Error al consultar productos");
    }

    return await respuesta.json();
}
```

Este ejemplo utiliza una ruta relativa, apropiada cuando el frontend y el backend se sirven desde el mismo origen.

---

## 📂 Integración Full Stack

La integración contempla la incorporación de los archivos del frontend dentro de los recursos estáticos de Spring Boot.

### Estructura de distribución integrada

```text
BipBipPapel_Backend/
│
├── gradle/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/bipbippapelBackend/
│   │   │       ├── controller/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── assets/
│   │       │   ├── css/
│   │       │   ├── html/
│   │       │   ├── js/
│   │       │   ├── api.js
│   │       │   ├── app.js
│   │       │   └── index.html
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── .gitignore
└── README.md
```

### ¿Por qué utilizar static?

Spring Boot puede servir automáticamente los recursos ubicados dentro de:

```text
src/main/resources/static/
```

Esto permite distribuir los archivos HTML, CSS, JavaScript e imágenes junto con el backend.

```mermaid
flowchart TD
    A["Navegador"] --> B["Spring Boot :8080"]
    B --> C["Recursos estáticos"]
    B --> D["API REST"]
    C --> E["HTML · CSS · JS"]
    D --> F["Service / Repository"]
    F --> G[("MySQL")]
```

### Ventajas de la distribución integrada

- Una sola aplicación ejecutable.
- Un mismo origen para la interfaz y la API.
- Menor dependencia de servidores estáticos externos.
- Simplificación del despliegue.
- Uso de rutas relativas para consumir endpoints.

### CORS

Cuando el frontend y el backend se ejecutan desde orígenes diferentes, el navegador aplica restricciones de seguridad conocidas como CORS.

Por ejemplo:

```text
Frontend: http://localhost:5500
Backend:  http://localhost:8080
```

La configuración de CORS permite autorizar los orígenes correspondientes.

Al servir ambos componentes desde el mismo origen mediante Spring Boot, las solicitudes relativas a la API no requieren una autorización CORS adicional.

---

## 🚀 Instalación y configuración

### Requisitos previos

![JDK](https://img.shields.io/badge/JDK-17-ED8B00?style=flat-square&logo=openjdk)
![MySQL](https://img.shields.io/badge/MySQL-8+-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Git](https://img.shields.io/badge/Git-Requerido-F05032?style=flat-square&logo=git&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-Wrapper_incluido-02303A?style=flat-square&logo=gradle)

### 1. Obtener el código fuente

```bash
git clone https://github.com/DanielMirandaAyalaDev/BipBipPapel_Backend.git

cd BipBipPapel_Backend
```

### 2. Preparar el entorno

<details>
<summary><b>🍎 macOS</b></summary>

Si se dispone de Homebrew:

```bash
brew install openjdk@17
brew install mysql
```

Configurar Java para la sesión actual:

```bash
export JAVA_HOME="$(brew --prefix openjdk@17)/libexec/openjdk.jdk/Contents/Home"

export PATH="$JAVA_HOME/bin:$PATH"
```

Iniciar MySQL:

```bash
brew services start mysql
```

Verificar las instalaciones:

```bash
java -version
mysql --version
```

Conceder permisos al Gradle Wrapper:

```bash
chmod +x gradlew
```

</details>

<details>
<summary><b>🐧 Linux / Ubuntu</b></summary>

```bash
sudo apt update

sudo apt install openjdk-17-jdk mysql-server git
```

Verificar Java:

```bash
java -version
```

Iniciar MySQL:

```bash
sudo systemctl start mysql
```

Conceder permisos de ejecución:

```bash
chmod +x gradlew
```

</details>

<details>
<summary><b>🪟 Windows</b></summary>

Instalar:

- JDK 17.
- MySQL Server.
- Git.
- IntelliJ IDEA, opcionalmente.

Configurar JAVA_HOME y verificar:

```powershell
java -version
mysql --version
```

Utilizar el Gradle Wrapper para Windows:

```powershell
.\gradlew.bat --version
```

</details>

> Gradle Wrapper permite utilizar la versión de Gradle configurada en el proyecto sin instalar Gradle globalmente. La JVM utilizada para ejecutar Gradle también debe ser compatible con la versión del Wrapper.

### 3. Configurar MySQL

Crear la base de datos correspondiente:

```sql
CREATE DATABASE IF NOT EXISTS bipbippapel;
```

Importar el esquema SQL del proyecto y verificar que los nombres de las tablas coincidan con las entidades.

### 4. Configurar application.properties

Ubicación:

```text
src/main/resources/application.properties
```

Este archivo permite configurar el servidor, la conexión JDBC y el comportamiento de Hibernate.

Ejemplo de configuración:

```properties
spring.application.name=bipbippapelBackend

server.port=${PORT:8080}

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/bipbippapel}

spring.datasource.username=${DB_USER}

spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=validate

spring.jpa.show-sql=false
```

| Propiedad | Descripción |
| :--- | :--- |
| `server.port` | Puerto del servidor HTTP |
| `spring.datasource.url` | Dirección JDBC de MySQL |
| `spring.datasource.username` | Usuario de la base de datos |
| `spring.datasource.password` | Credencial de acceso |
| `spring.jpa.hibernate.ddl-auto` | Administración del esquema |
| `spring.jpa.show-sql` | Visualización de consultas SQL |

#### Administración del esquema

| Valor | Comportamiento |
| :--- | :--- |
| `none` | No administra el esquema |
| `validate` | Verifica su compatibilidad |
| `update` | Intenta actualizar las tablas |
| `create` | Recrea el esquema al iniciar |
| `create-drop` | Crea y elimina el esquema |

> [!WARNING]
> Las opciones create y create-drop pueden eliminar información existente. No deben utilizarse indiscriminadamente en bases de datos con información importante.

#### Variables de entorno

En macOS y Linux:

```bash
export DB_USER="usuario_mysql"
export DB_PASSWORD="contraseña_mysql"
export DB_URL="jdbc:mysql://localhost:3306/bipbippapel"
```

Las credenciales reales no deben publicarse en GitHub.

### 5. Ejecutar la aplicación

![macOS](https://img.shields.io/badge/macOS-000000?style=flat-square&logo=apple&logoColor=white)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=flat-square&logo=linux&logoColor=black)

```bash
./gradlew bootRun
```

Con el frontend integrado en static:

```text
Aplicación: http://localhost:8080
API REST:   http://localhost:8080/bipbippapel/v1
```

---

## 📦 Compilación y empaquetado JAR

Spring Boot permite generar un archivo JAR ejecutable que contiene las clases Java compiladas, los recursos estáticos y las dependencias necesarias para iniciar la aplicación.

### Del código fuente al ejecutable

```mermaid
flowchart LR
    A["Código Java"]
    B["Frontend / static"]
    C["application.properties"]
    D["Gradle bootJar"]
    E["JAR ejecutable"]
    F["Servidor"]

    A --> D
    B --> D
    C --> D
    D --> E
    E --> F

    style D fill:#02303A,color:#fff
    style E fill:#ED8B00,color:#fff
    style F fill:#2E7D32,color:#fff
```

### Preparación desde un ZIP

Si el proyecto se distribuye como código fuente comprimido:

1. Extraer el archivo ZIP.
2. Abrir la carpeta que contiene `build.gradle`.
3. Revisar los recursos estáticos.
4. Configurar application.properties.
5. Verificar la conexión a MySQL.
6. Ejecutar las pruebas correspondientes.
7. Generar el archivo JAR.

El ZIP contiene el proyecto; el JAR representa la aplicación empaquetada.

### Compilación

![macOS](https://img.shields.io/badge/macOS-000000?style=flat-square&logo=apple)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=flat-square&logo=linux&logoColor=black)

```bash
./gradlew clean bootJar
```
### ¿Qué realiza cada tarea?

- `clean`: elimina los resultados de compilaciones anteriores.
- `bootJar`: genera el archivo ejecutable de Spring Boot.
- `build`: ejecuta el ciclo general de construcción y comprobaciones configuradas.
- `bootRun`: ejecuta la aplicación desde el entorno de desarrollo.

### Ubicación del ejecutable

```text
build/
└── libs/
    └── proyecto-version.jar
```

Consultar el archivo generado:

```bash
ls -lh build/libs/
```

### Estructura interna de un Boot JAR

```text
aplicacion.jar
├── META-INF/
├── BOOT-INF/
│   ├── classes/
│   │   ├── static/
│   │   ├── application.properties
│   │   └── clases Java compiladas
│   └── lib/
│       └── dependencias
└── cargador de Spring Boot
```

### Ejecución

```bash
java -jar build/libs/NOMBRE_DEL_ARCHIVO.jar
```

El nombre debe sustituirse por el archivo realmente generado.

> [!IMPORTANT]
> Un JAR de Spring Boot no es una aplicación gráfica. Se ejecuta mediante Java y mantiene disponible un servidor HTTP mientras el proceso permanece activo.

---

## ☁️ Despliegue en AWS

<div align="center">

![AWS](https://img.shields.io/badge/Amazon_Web_Services-232F3E?style=for-the-badge&logo=amazonwebservices&logoColor=white)
![Ubuntu](https://img.shields.io/badge/Ubuntu_Server-E95420?style=for-the-badge&logo=ubuntu&logoColor=white)
![Java](https://img.shields.io/badge/Java_Runtime-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

</div>

El despliegue permite ejecutar la aplicación en infraestructura remota sin depender de que el equipo de desarrollo permanezca encendido.

### Arquitectura de referencia

```mermaid
flowchart TD
    A["Usuarios / Navegador"]
    A -->|HTTP| B

    subgraph AWS["Infraestructura AWS"]
        B["Servidor Ubuntu"]
        B --> C["Proceso Java"]
        C --> D["Spring Boot JAR"]
        D --> E["Frontend estático"]
        D --> F["API REST"]
    end

    F <-->|JDBC| G[("MySQL")]
```


## 🧪 Pruebas y diagnóstico

![Postman](https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

Postman permite comprobar los endpoints independientemente del frontend.

### Ejemplo de consulta

```http
GET http://localhost:8080/bipbippapel/v1/usuarios
```

### Consulta individual

```http
GET http://localhost:8080/bipbippapel/v1/usuarios/1
```

### Consulta desde terminal

```bash
curl http://localhost:8080/bipbippapel/v1/findAllProductos
```

Para solicitudes POST y PUT se utiliza un cuerpo JSON compatible con la entidad correspondiente y el encabezado:

```http
Content-Type: application/json
```

### Diagnóstico de errores

| Problema | Elemento que debe verificarse |
| :--- | :--- |
| Error 404 | Ruta y método HTTP |
| Error 400 | Estructura del JSON recibido |
| Error 500 | Registros del servidor y excepciones |
| Error CORS | Origen del frontend |
| Error JDBC | Conexión y credenciales de MySQL |
| Puerto ocupado | Procesos activos |
| JAR que no inicia | Versión de Java y configuración |
| Cambios que no aparecen | Versión del JAR desplegado |

### Pruebas de integración

- [ ] Compilación exitosa.
- [ ] Conexión con MySQL.
- [ ] Consulta de productos.
- [ ] Operaciones CRUD.
- [ ] Registro y consulta de usuarios.
- [ ] Envío de mensajes de contacto.
- [ ] Comunicación entre frontend y API.
- [ ] Carga de recursos estáticos.
- [ ] Ejecución del JAR.
- [ ] Verificación del despliegue.

---

## 🛡 Decisiones técnicas y alcance

### Arquitectura sin DTO

La aplicación utiliza directamente las entidades Model para recibir y devolver información desde los controladores.

```java
@PostMapping
public UsuarioModel crear(
        @RequestBody UsuarioModel datos) {

    return service.crear(datos);
}
```

Esta decisión simplifica la arquitectura durante la etapa de desarrollo académico.

Sin embargo, el uso directo de entidades puede acoplar la estructura de la API con el modelo de persistencia y exponer atributos que no deberían formar parte de las respuestas HTTP.

### Arquitectura sin Spring Security

El proyecto no incorpora Spring Security.

La diferenciación de usuarios y administradores desde el frontend no sustituye la autenticación ni la autorización verificadas por el servidor.

Por esta razón, el sistema representa una implementación académica y no una plataforma comercial preparada para administrar información sensible en producción.

### Evolución del proyecto

| Área | Mejora propuesta |
| :--- | :--- |
| Seguridad | Autenticación y autorización |
| Transferencia de datos | Implementación de DTO |
| Errores | Manejo centralizado de excepciones |
| Documentación | OpenAPI / Swagger |
| Pruebas | Automatización con JUnit |
| Infraestructura | HTTPS y despliegue automatizado |
| Persistencia | Respaldos y migraciones controladas |

---

## 🔗 Repositorio relacionado

[![Frontend](https://img.shields.io/badge/Bip_Bip_Papel-Frontend-181717?style=for-the-badge&logo=github)](https://github.com/DanielMirandaAyalaDev/BipBipPapel)

El repositorio frontend contiene el desarrollo original de las interfaces, estilos, recursos gráficos y funcionalidades JavaScript.

---

## 👥 Equipo de desarrollo

<div align="center">

### Generation México

**Java Full Stack Developer Jr. · 2026**

</div>

| Integrante |
| :--- |
| Daniel Miranda Ayala |
| Iris Carina Lora Rivera |
| Héctor Adrian Sánchez Arroyo |
| Teresa Erandi Mejía Pascual |
| Ruben Misael Olguin Vivian |
| Paula Cecilia Velazquez Ortiz |
| Axel Yahir García Rodríguez |

---

<div align="center">

### BIP BIP PAPEL

**Diseñamos, desarrollamos, integramos y desplegamos.**

De la creatividad al código.

![Java](https://img.shields.io/badge/Powered_by-Java-ED8B00?style=flat-square&logo=openjdk)
![Spring](https://img.shields.io/badge/Built_with-Spring_Boot-6DB33F?style=flat-square&logo=springboot)
![Generation](https://img.shields.io/badge/Generation-México-1565C0?style=flat-square)

*Hecho con cariño para inspirarnos en el siguiente proceso de empleabilidad 

</div>
