# Guía completa: aplicaciones Cloud Native y REST

Resumen de estudio basado en el temario actualizado de [Materia.md](Materia.md). Incluye las tres unidades que aparecen en el archivo y relaciona los conceptos con el código real de este repositorio. Las secciones “En el proyecto” describen lo que se encontró en el código; los demás ejemplos sirven para estudiar aunque no estén implementados aquí.

## Mapa del temario

1. **Unidad 1 — Aplicaciones Cloud Native:** concepto, nube, características, topologías y arquitecturas.
2. **Unidad 2 — Patrones y tecnologías:** Twelve-Factor App, Docker y Kubernetes.
3. **Unidad 3 — Desarrollo Cloud Native:** desarrollo, servidores embebidos y aplicaciones RESTful.

La idea que conecta las unidades es: diseñar software para que pueda configurarse, ejecutarse y crecer en entornos cambiantes; empaquetarlo y administrarlo de forma reproducible; y permitir que sus componentes se comuniquen mediante interfaces claras.

# Unidad 1. Aplicaciones Cloud Native

## 1.1. ¿Qué significa Cloud Native?

**Cloud Native** (nativo de la nube) es una forma de diseñar, desarrollar, desplegar y operar software para aprovechar la elasticidad, automatización y distribución que ofrecen los entornos cloud. No significa simplemente “una aplicación alojada en Internet” ni obliga a usar microservicios.

Sus metas comunes son **agilidad** (publicar cambios con frecuencia), **escalabilidad** (ajustar capacidad), **disponibilidad** (seguir atendiendo solicitudes), **automatización** y **flexibilidad**. Por ejemplo, una tienda puede aumentar las instancias del catálogo durante una promoción y reducirlas después.

| Aplicación más tradicional | Enfoque Cloud Native |
|---|---|
| Infraestructura más fija | Recursos dinámicos y ajustables |
| Despliegues a menudo manuales | Procesos automatizables |
| Puede escalar como una unidad | Puede escalar componentes o instancias |
| Configuración ligada al entorno | Configuración externa al código |

Son tendencias, no reglas absolutas: una aplicación tradicional puede ser modular y una aplicación Cloud Native no tiene que ser microservicios.

## 1.2. Computación en la nube

**Cloud Computing** permite usar recursos informáticos a través de una red sin comprar y administrar toda la infraestructura física. Incluye cómputo, almacenamiento, redes, bases de datos, plataformas y aplicaciones.

Características frecuentes: autoservicio bajo demanda, acceso por red, recursos compartidos con aislamiento, elasticidad rápida y consumo medido. La elasticidad ajusta los recursos a la demanda; el servicio medido permite contabilizar su uso.

### Modelos de servicio

| Modelo | Qué recibes | Qué suele administrar el cliente | Ejemplo de uso |
|---|---|---|---|
| **IaaS** | Máquinas virtuales, red, almacenamiento | SO, aplicaciones y datos | Configurar una VM y desplegar una API |
| **PaaS** | Plataforma administrada para desplegar aplicaciones | Código, datos y configuración de la app | Publicar una aplicación sin administrar el servidor físico |
| **SaaS** | Aplicación lista para usar | Uso y configuración funcional | Correo o suite de oficina web |

### Modelos de implementación

- **Pública:** proveedor ofrece recursos a múltiples clientes con aislamiento.
- **Privada:** infraestructura reservada para una organización.
- **Híbrida:** integra nube privada y pública.
- **Comunitaria:** compartida por organizaciones con necesidades comunes.

La nube facilita elasticidad y acceso a servicios administrados, pero requiere controlar costos, conexión, privacidad, credenciales y dependencia del proveedor.

**Diferencia clave:** Cloud Computing proporciona recursos; Cloud Native es el enfoque de arquitectura y operación que aprovecha recursos dinámicos.

## 1.3. Características de aplicaciones Cloud Native

- **Escalabilidad vertical:** aumentar CPU, memoria o almacenamiento de una máquina.
- **Escalabilidad horizontal:** agregar instancias y repartir solicitudes. Es central para servicios distribuidos.
- **Alta disponibilidad:** mantener el sistema accesible, por ejemplo usando varias instancias y balanceo.
- **Resiliencia:** soportar fallos parciales y recuperarse. Se usan tiempos de espera, reintentos limitados, circuit breaker y manejo de errores.
- **Automatización y despliegue frecuente:** compilar, empaquetar y desplegar con procesos repetibles.
- **Observabilidad:** usar registros, métricas y trazas para entender el comportamiento y localizar problemas.
- **Configuración externa:** cambiar puertos, URL y credenciales por entorno sin editar el código.

**Distinción para examen:** disponibilidad describe que el servicio esté accesible; resiliencia describe cómo tolera o supera fallas. Escalabilidad describe cómo responde a cambios en carga.

## 1.4. Topologías: contenedores y Serverless

Una **topología** describe cómo se organizan y ejecutan los componentes y dónde ocurre su administración.

### Contenedores

La aplicación y sus dependencias se empaquetan en una imagen que puede ejecutarse como contenedor. Es útil cuando se necesita controlar el entorno de ejecución y mover cargas entre ambientes compatibles. El equipo o la plataforma administra el ciclo de vida del contenedor; con muchos contenedores se suele usar un orquestador como Kubernetes.

### Serverless

En Serverless, el proveedor administra gran parte de los servidores y la plataforma de ejecución; el desarrollador se concentra en el código o función y su configuración. Puede escalar según eventos o solicitudes y cobrar según uso, dependiendo del servicio. “Serverless” no significa que no existan servidores: significa que el usuario no los administra directamente.

| Contenedores | Serverless |
|---|---|
| Más control sobre imagen y entorno | Menos administración de infraestructura |
| La plataforma ejecuta y coordina contenedores | La plataforma ejecuta código ante eventos/solicitudes |
| Adecuado para procesos persistentes o con requisitos de entorno | Conveniente para tareas acotadas y cargas variables |
| Se deben considerar réplicas, actualizaciones y capacidad | Se deben considerar límites de ejecución, eventos y dependencia del proveedor |

La elección depende de duración del proceso, control necesario, patrón de carga, costos y capacidades del equipo.

## 1.5. Arquitecturas para aplicaciones Cloud Native

### Monolítica

La aplicación se construye y despliega como una unidad principal. Es sencilla para iniciar y operar, aunque al crecer puede hacerse difícil cambiar o escalar solo una función.

### Por capas

Separa responsabilidades, por ejemplo presentación/API, lógica de negocio y acceso a datos. Favorece orden y mantenimiento, pero las capas siguen formando parte de una aplicación que puede desplegarse como una unidad.

### Microservicios

Divide el sistema en servicios pequeños con responsabilidades definidas, contratos explícitos y posibilidad de despliegue/escala independiente. Da autonomía, pero añade complejidad de red, seguridad, consistencia, monitoreo y operación. No es automáticamente mejor para proyectos pequeños.

### Orientada a eventos

Los componentes publican y reciben eventos (por ejemplo, `PedidoCreado`) en vez de llamar directamente a cada componente. Reduce el acoplamiento y facilita trabajo asíncrono; a cambio, el recorrido de una operación puede ser más difícil de seguir y la consistencia puede ser eventual.

| Arquitectura | Comunicación típica | Ventaja | Costo o reto |
|---|---|---|---|
| Monolito | Llamadas internas | Inicio simple | Cambios y escalado pueden afectar toda la unidad |
| Capas | Llamadas entre capas | Responsabilidades ordenadas | Dependencias entre capas deben cuidarse |
| Microservicios | HTTP, API, mensajería | Despliegue/escala por servicio | Red, fallos parciales y datos distribuidos |
| Eventos | Publicación/suscripción | Menor acoplamiento y asincronía | Trazabilidad y consistencia eventual |

**En el proyecto:** `app-books` y `app-authors` muestran dos servicios con responsabilidades separadas, y `app-books` consulta autores mediante un REST Client. Es un ejemplo de comunicación entre servicios; no prueba por sí solo que todo el repositorio sea una arquitectura de microservicios completa.

# Unidad 2. Patrones de diseño y tecnologías

## 2.1. Twelve-Factor App

Es una metodología de doce factores para crear aplicaciones web y servicios portables, escalables, automatizables y fáciles de operar en entornos dinámicos.

| # | Factor | En palabras simples |
|---:|---|---|
| 1 | **Codebase** (base de código) | Una base bajo control de versiones puede tener varios despliegues. |
| 2 | **Dependencies** (dependencias) | Declarar dependencias explícitamente; no depender de paquetes instalados a mano en el servidor. |
| 3 | **Config** (configuración) | Separar valores por entorno del código: puertos, URL y credenciales. |
| 4 | **Backing services** (servicios de respaldo) | Tratar base de datos, correo o mensajería como servicios conectados. |
| 5 | **Build, release, run** | Separar construcción del artefacto, configuración de la versión publicada y ejecución. |
| 6 | **Processes** (procesos) | Ejecutar procesos sin estado local importante; persistir datos en servicios adecuados. |
| 7 | **Port binding** (vinculación de puerto) | La aplicación se expone por un puerto y puede atender HTTP. |
| 8 | **Concurrency** (concurrencia) | Escalar mediante más procesos o instancias según la carga. |
| 9 | **Disposability** (desechabilidad) | Iniciar y detener procesos con rapidez y de forma controlada. |
| 10 | **Dev/prod parity** (paridad) | Mantener desarrollo, pruebas y producción lo más parecidos posible. |
| 11 | **Logs** (registros) | Emitir registros como flujo de eventos para que una plataforma los recoja. |
| 12 | **Admin processes** | Ejecutar migraciones y tareas administrativas como procesos separados. |

**En el proyecto:** el código está en Git; `app-books` y `app-authors` declaran puerto y conexión PostgreSQL en `application.properties`; hay Compose para PostgreSQL. Esto ilustra base de código, configuración y servicio de respaldo. Las propiedades revisadas aún escriben usuario/contraseña de ejemplo directamente; para producción, credenciales deben manejarse mediante configuración segura externa. Twelve-Factor es una guía de diseño, no algo que se cumpla por tener un archivo de configuración.

**Tip:** si cambia el entorno, se cambia configuración, no se recompila el código solo para poner otra URL o puerto.

## 2.2. Docker y contenedores

**Docker** permite construir, distribuir y ejecutar aplicaciones en contenedores. Sus piezas principales son:

- **Cliente:** recibe comandos como `docker build` y `docker run`.
- **Daemon:** administra imágenes, contenedores, redes y volúmenes.
- **Imagen:** plantilla inmutable con aplicación y entorno.
- **Contenedor:** instancia en ejecución de una imagen.
- **Registry:** almacén para publicar y descargar imágenes, como Docker Hub.
- **Dockerfile:** instrucciones para construir una imagen.
- **Volumen:** persistencia de datos fuera del ciclo de vida del contenedor.
- **Red:** comunicación entre contenedores.
- **Docker Compose:** define y levanta varios servicios con configuración declarativa.

**Analogía:** imagen = molde; contenedor = instancia creada desde el molde. La imagen no es el contenedor.

Comandos comunes: `docker build` construye imagen; `docker pull` descarga; `docker images` lista imágenes; `docker ps` muestra contenedores activos; `docker logs` muestra registros; `docker stop` detiene; `docker run` crea y ejecuta.

`docker run -d -p 8080:80 nginx` ejecuta Nginx en segundo plano y conecta puerto 8080 del equipo con puerto 80 del contenedor. Los datos de una base de datos deben persistirse en un volumen, no depender solo del sistema de archivos efímero del contenedor.

**En el proyecto:** `app-authors/compose.yaml` y `web03/compose.yaml` definen PostgreSQL con usuario/base de datos y puerto expuesto. Son ejemplos de servicio de respaldo y Compose; en los archivos inspeccionados se ve la base de datos, no necesariamente contenedores para los servicios Java.

## 2.3. Kubernetes

**Kubernetes** orquesta contenedores: declara el estado deseado y trabaja para mantenerlo. Un **clúster** reúne el plano de control y nodos de trabajo.

- **API Server:** recibe solicitudes de administración.
- **Scheduler:** decide en qué nodo ubicar un Pod.
- **Controller Manager:** controla que los recursos se acerquen al estado deseado.
- **etcd:** guarda información del estado del clúster.
- **Node:** máquina que ejecuta cargas de trabajo.
- **Kubelet:** agente del nodo que se comunica con el control plane.
- **Pod:** unidad mínima desplegable; contiene uno o varios contenedores relacionados.
- **Container Runtime:** ejecuta contenedores.

Objetos que conviene distinguir:

| Objeto | Función |
|---|---|
| **Deployment** | Declara versión y cantidad de réplicas de Pods; permite actualizaciones. |
| **Service** | Da dirección estable para acceder a Pods que pueden reemplazarse. |
| **ConfigMap** | Guarda configuración no secreta. |
| **Secret** | Guarda datos sensibles; requiere controles de acceso y protección. |
| **Namespace** | Agrupa recursos de forma lógica. |
| **Ingress** | Define reglas de entrada HTTP/HTTPS mediante un controlador. |

Ejemplo mental: si un Deployment pide tres réplicas y un Pod desaparece, Kubernetes intenta crear otro para recuperar el estado deseado. `kubectl apply -f archivo.yaml` aplica manifiestos; `kubectl get pods` consulta Pods; `kubectl scale deployment nombre --replicas=5` solicita cinco réplicas.

**Docker vs Kubernetes:** Docker construye y ejecuta contenedores; Kubernetes coordina aplicaciones compuestas por muchos contenedores. Kubernetes puede usar imágenes construidas con Docker, pero no es “Docker con más comandos”.

**En el proyecto:** no se encontraron manifiestos Kubernetes en el conjunto de archivos Java/Compose revisado; aquí Kubernetes es materia conceptual, no una capacidad que atribuyamos al repositorio.

# Unidad 3. Desarrollo de aplicaciones Cloud Native

## 3.1. Desarrollo Cloud Native

No es solo escribir código y subirlo a un servidor. Considera diseño modular, configuración independiente del entorno, automatización, contenedores, comunicación entre servicios y observabilidad.

Ciclo típico: **desarrollo → pruebas → construcción → despliegue → operación/monitoreo**. Las herramientas posibles incluyen Java, Spring Boot o MicroProfile, Git, Docker, Kubernetes, PostgreSQL y APIs REST. La tecnología se elige según el problema.

**En el proyecto:** el backend Java usa Quarkus/Jakarta REST y PostgreSQL; la configuración de puertos/base de datos está en propiedades; libros consulta autores usando MicroProfile REST Client y Stork. El tema REST se desarrolla en esta unidad; MicroProfile también aparece en el código real, aunque el alcance señalado en `Materia.md` termina en REST.

## 3.2. Servidores embebidos

Un **servidor embebido** forma parte de la aplicación y se inicia con ella; no exige desplegar el artefacto en un servidor externo administrado por separado. En Java, un framework puede empaquetar la app como JAR ejecutable e iniciar un servidor HTTP (por ejemplo Tomcat, Jetty o Undertow).

Flujo: desarrollar la app → incluir servidor/dependencias → configurar puerto → construir ejecutable → iniciarlo → recibir HTTP. En Spring Boot se puede configurar con `server.port=8080` y ejecutar con `java -jar aplicacion.jar`.

Ventajas: ejecución y despliegue simples, automatización y empaquetado cómodo en contenedores. Consideraciones: aún hay que configurar red, puerto y seguridad, además de actualizar el servidor.

**En el proyecto:** los servicios Quarkus tienen `quarkus.http.port=8080` para books y `8070` para authors, además de `quarkus.http.host=0.0.0.0`. Quarkus ejecuta el servidor HTTP integrado de la aplicación. Los números son puertos configurados en el proyecto, no una definición universal.

## 3.3. Aplicaciones RESTful

### Conceptos fundamentales

**API** (*Application Programming Interface*) es un contrato que permite que sistemas se comuniquen. **REST** (*Representational State Transfer*) es un estilo arquitectónico descrito por Roy Fielding; **RESTful** caracteriza una implementación que sigue sus principios. REST no es un lenguaje, framework ni protocolo. HTTP suele transportar las solicitudes y JSON o XML las representaciones.

| Concepto | Ejemplo con libros |
|---|---|
| Recurso | Un libro |
| URI | `/books/978...` |
| Representación | JSON con ISBN, título, precio y autores |
| Cliente | Frontend u otro servicio |
| Servidor | Servicio que procesa y devuelve la respuesta |

El cliente-servidor separa interfaz y lógica/datos. Una aplicación web y una móvil podrían consumir la misma API sin conocer las tablas o implementación interna del servidor.

### Seis restricciones de REST

1. **Cliente-servidor:** responsabilidades de interfaz y servidor separadas.
2. **Stateless:** cada petición trae contexto necesario; no depende de una sesión de comunicación previa. Sí puede haber base de datos.
3. **Cacheable:** respuestas pueden reutilizarse con reglas HTTP; `Cache-Control`, `ETag` y `Last-Modified` ayudan.
4. **Interfaz uniforme:** recursos identificables, manipulación mediante representaciones, mensajes autodescriptivos e hipermedia (HATEOAS) en su forma completa.
5. **Sistema por capas:** proxy, gateway, API, lógica y almacenamiento pueden ser capas distintas.
6. **Código bajo demanda:** opcional; servidor puede enviar código que ejecuta el cliente, como JavaScript.

### Métodos HTTP

| Método | Intención | Ejemplo | Idempotencia típica |
|---|---|---|---|
| `GET` | Consultar sin cambiar el recurso | `GET /books/123` | Sí y seguro |
| `POST` | Crear o procesar | `POST /books` con JSON | No necesariamente |
| `PUT` | Reemplazar un recurso | `PUT /books/123` con representación completa | Sí |
| `PATCH` | Cambiar parte de un recurso | `PATCH /books/123` con campo a cambiar | No necesariamente |
| `DELETE` | Eliminar/requerir eliminación | `DELETE /books/123` | Sí |

**Seguro** significa que la finalidad del método no es modificar el estado del recurso. **Idempotente** significa que repetir la misma operación tiene el mismo efecto previsto que ejecutarla una vez; las respuestas pueden diferir. Por ejemplo, el primer `DELETE` podría contestar `204` y otro `404`, aunque el efecto final siga siendo “no existe”.

### URI y rutas

Una URI completa puede incluir esquema (`https`), host, prefijos (`/api/v1`), colección (`/books`) e identificador (`/123`). Usa sustantivos, estructura consistente y parámetros de ruta para identificar recursos (`/books/{isbn}`). Parámetros de consulta van después de `?` y sirven para filtrar/ordenar/paginar (`/books?pagina=1&limite=20`). Los métodos HTTP ya expresan acciones, así que evita rutas verbales como `/getBook`.

### Mensajes HTTP y formatos

La **solicitud** contiene método, URI, versión, encabezados y, cuando aplica, cuerpo. La **respuesta** contiene estado, encabezados y cuerpo opcional.

- `Content-Type`: formato del cuerpo enviado.
- `Accept`: formato que el cliente acepta recibir.
- `Authorization`: credencial/token.
- `Cache-Control` y `ETag`: caché y validación.
- `Location`: dirección relacionada, a menudo del recurso creado.

JSON usa objetos/arreglos y es común en APIs; XML usa etiquetas. La **negociación de contenido** permite acordar representaciones según encabezados como `Accept`. En Jakarta REST, `@Produces` y `@Consumes` declaran formatos de respuesta y solicitud.

### Códigos HTTP

| Grupo/código | Significado y ejemplo |
|---|---|
| `1xx` | Informativo; procesamiento continúa. |
| `2xx` | Éxito: `200 OK`, `201 Created`, `202 Accepted`, `204 No Content`. |
| `3xx` | Redirección o caché: `301`, `302`, `304 Not Modified`, `307`, `308`. |
| `4xx` | Problema de solicitud: `400 Bad Request`, `401` sin autenticación válida, `403` sin permiso, `404 Not Found`, `409 Conflict`, `429` límite excedido. |
| `5xx` | Problema al atender: `500 Internal Server Error`, `503 Service Unavailable`. |

**Tip:** 401 responde “¿quién eres?”; 403 responde “te reconozco, pero no puedes hacer esto”. Usa estados que describan el resultado; no respondas `200` a todo.

### Ejemplos REST reales en este repositorio

| Recurso | Endpoint | Comportamiento |
|---|---|---|
| Authors | `GET /authors` | Lista autores. |
| Authors | `GET /authors/{id}` | Busca por id; `404` si falta. |
| Authors | `GET /authors/find/{isbn}` | Busca autores asociados a ISBN. |
| Books | `GET /books` | Lista libros y completa autores. |
| Books | `GET /books/{isbn}` | Busca por ISBN; `404` si falta. |
| Books | `GET /books/test` | Muestra una instancia de `authors-api` seleccionada por Stork. |
| Ping | `GET /ping` | Responde `pong`. |

Código basado en `app-authors/.../AuthorRest.java`:

```java
@Path("/authors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthorRest {
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        return authorRepository.findByIdOptional(id)
                .map(author -> Response.ok(author).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
}
```

`@Path` define ruta; `@GET` el método; `@PathParam` obtiene el valor `{id}`; `@Produces` indica JSON; `Response.ok` produce éxito y `NOT_FOUND` expresa que no se encontró.

En `web01` y `web02`, `@ApplicationPath("/api")` es prefijo de aplicación y `HolaRest` usa `@Path("/hola")` más `@Path("/{name}")`. Esto muestra cómo se componen rutas: `/api/hola/{name}`.

**Importante:** en los recursos de libros/autores inspeccionados hay `GET`; no se vieron handlers `POST`, `PUT`, `PATCH` ni `DELETE`. Esos métodos se estudian en teoría, pero no se deben presentar como implementados por este proyecto.

### Java: Jakarta REST, Spring y MicroProfile

- **Jakarta REST (JAX-RS):** anotaciones para rutas, métodos HTTP, parámetros y formatos (`@Path`, `@GET`, `@PathParam`, `@Produces`).
- **Spring Boot:** alternativa Java para crear servicios; suele usar `@RestController`, `@GetMapping` y puede traer servidor embebido.
- **MicroProfile:** APIs para microservicios Java, entre ellas REST Client y configuración.
- **Quarkus:** framework usado en `app-books`/`app-authors`, compatible con Jakarta REST y MicroProfile.

No mezcles sus anotaciones: el código real de los recursos mostrado usa Jakarta REST, no Spring MVC.

### Microservicios y llamada entre books y authors

Los microservicios separan responsabilidades y pueden desplegarse y escalarse por separado. REST permite comunicarlos por contratos HTTP. Esto facilita interoperabilidad, pero agrega latencia, fallos de red, retos de consistencia, autenticación y monitoreo.

En `AuthorRestClient.java` el cliente declarativo define la llamada:

```java
@Path("/authors")
@RegisterRestClient(baseUri = "stork://authors-api")
public interface AuthorRestClient {
    @GET
    @Path("/find/{isbn}")
    List<AuthorDto> findByBook(@PathParam("isbn") String isbn);
}
```

`BookServiceImpl` consulta ese cliente y agrega la lista al `BookDto`. Flujo: petición de libros → `BookRest` → servicio/repositorio de libros → llamada HTTP a authors → DTO de libro con autores. El cliente no consulta directamente la base de datos de authors.

La configuración de `app-books` usa Consul para descubrir `authors-api` y Stork con `round-robin`; `BookRest.test()` muestra una instancia elegida. Descubrimiento encuentra instancias y balanceo decide a cuál enviar una petición. No son lo mismo.

### Seguridad REST

- **HTTPS/TLS:** protege la comunicación en tránsito.
- **Autenticación:** verifica identidad.
- **Autorización:** verifica permisos de esa identidad sobre el recurso/acción.
- **JWT:** token con header, payload y firma; puede enviarse como `Authorization: Bearer <token>`. El contenido no queda cifrado automáticamente: no guardes secretos o contraseñas en el payload.
- **Validación:** comprueba campos obligatorios, formato, rangos y tamaño antes de procesar.
- **Control de acceso:** verifica permiso en cada operación, no solo que el usuario inició sesión.

En los endpoints consultados no se observa implementación de JWT, permisos ni validación detallada; son temas de estudio y requisitos para una API segura, no funcionalidades que afirmemos ya existentes.

### REST en Cloud Native; ventajas y límites

Un API Gateway puede ser entrada común para enrutamiento, seguridad y límites de tráfico. Un balanceador reparte solicitudes entre instancias. Health checks reportan disponibilidad. Circuit breaker, timeouts y reintentos acotados ayudan con fallos parciales. Docker empaqueta servicios y Kubernetes puede administrar réplicas. En el repositorio sí se ve Consul/Stork y Compose para PostgreSQL; no se debe asumir que hay Kubernetes, gateway o circuit breaker configurados.

**Ventajas REST:** HTTP/JSON conocidos, interoperabilidad, separación cliente-servidor, reutilización, flexibilidad y escalado de servicios.

**Desafíos:** dependencia y latencia de red, seguridad, fallos parciales, datos distribuidos, versionamiento y respuestas que pueden incluir datos innecesarios.

| Tecnología | Idea principal |
|---|---|
| REST | Recursos y métodos HTTP. |
| SOAP | Protocolo de mensajes, frecuentemente XML y contratos. |
| GraphQL | Cliente selecciona los campos que necesita. |
| gRPC | Llamadas a procedimientos remotos; comúnmente Protocol Buffers. |

### Buenas prácticas REST

Usa nombres de recursos consistentes; escoge el método y estado HTTP correctos; valida entradas; protege con HTTPS y controles de acceso; documenta (por ejemplo OpenAPI); versiona cambios incompatibles; pagina colecciones grandes; gestiona errores sin mostrar consultas, contraseñas ni trazas; habilita caché cuando tenga sentido.

Ejemplos: `/api/v1/products`, `GET /products?pagina=1&limite=20`; error JSON con código claro y mensaje seguro. Son ejemplos de diseño, no rutas que necesariamente existan en este repositorio.

## Repaso de alta prioridad

- Cloud Native es un modo de diseñar y operar para elasticidad y automatización; no significa necesariamente microservicios.
- Cloud Computing ofrece recursos; IaaS ofrece infraestructura, PaaS plataforma, SaaS aplicación.
- Escalar vertical = más recursos a una máquina; horizontal = más instancias.
- Alta disponibilidad busca estar accesible; resiliencia ayuda a superar fallos.
- Imagen Docker es plantilla; contenedor es instancia. Docker ejecuta contenedores; Kubernetes los orquesta.
- Twelve-Factor separa configuración, dependencias, procesos, construcción, logs y operación para facilitar portabilidad.
- Servidor embebido viaja con la aplicación y arranca con ella.
- REST es estilo, HTTP es protocolo habitual, JSON es representación.
- Stateless no significa sin base de datos.
- GET consulta; POST crea/procesa; PUT reemplaza; PATCH cambia parcialmente; DELETE elimina.
- Idempotencia habla del efecto de repetir, no de respuestas idénticas.
- En este proyecto, `app-books` llama a `app-authors` mediante REST Client y completa los DTO de libros.
- Distingue lo que el código implementa de lo que el temario enseña.

## Preguntas para practicar

1. Explica con un ejemplo la diferencia entre Cloud Computing y Cloud Native.
2. Compara IaaS, PaaS y SaaS. ¿Quién administra el sistema operativo en cada modelo?
3. ¿Cuál es la diferencia entre escalabilidad vertical y horizontal?
4. Compara contenedores y Serverless. ¿Qué significa realmente “serverless”?
5. ¿Cuándo elegirías monolito, microservicios o eventos? Da una ventaja y un reto de cada uno.
6. Enumera los doce factores o explica al menos Config, Backing Services, Processes y Logs.
7. ¿En qué se diferencia una imagen de un contenedor? ¿Para qué sirve un volumen?
8. ¿Qué hacen Deployment, Service, ConfigMap y Secret en Kubernetes?
9. ¿Qué es un servidor embebido y qué puerto usan books y authors en este proyecto?
10. ¿Qué diferencia hay entre REST, RESTful, HTTP, recurso, URI y representación?
11. ¿Qué endpoint se usa para consultar autores de un libro? Traza el flujo desde `GET /books`.
12. ¿Por qué `401` y `403` significan cosas distintas?
13. ¿Qué métodos son idempotentes y por qué importa en sistemas distribuidos?
14. Menciona dos retos de comunicación entre microservicios y cómo reducirías su impacto.

## Código del proyecto relacionado

- [AuthorRest.java](app-authors/src/main/java/com/programacion/distribuida/authors/rest/AuthorRest.java)
- [BookRest.java](app-books/src/main/java/com/programacion/distribuida/books/rest/BookRest.java)
- [BookServiceImpl.java](app-books/src/main/java/com/programacion/distribuida/books/service/impl/BookServiceImpl.java)
- [AuthorRestClient.java](app-books/src/main/java/com/programacion/distribuida/books/clients/AuthorRestClient.java)
- [Configuración de app-books](app-books/src/main/resources/application.properties)
- [Compose de app-authors](app-authors/compose.yaml)

Consulta [Materia.md](Materia.md) para las explicaciones extendidas y la bibliografía del sílabo.
