Desarrollo detallado del sílabo: Aplicaciones Cloud Native hasta Aplicaciones RESTful
Este desarrollo sigue el orden del documento Presentacion-silabo.pdf y amplía los contenidos desde la primera unidad hasta el tema Aplicaciones RESTful, sin avanzar a MicroProfile ni a la Unidad 4.

El sílabo organiza esta parte de la asignatura en tres unidades:

1. Aplicaciones Cloud Native
2. Patrones de diseño y tecnologías
3. Desarrollo de aplicaciones Cloud Native
   Voy a conservar esa organización y explicar los conceptos, sus características, su funcionamiento, sus ventajas, sus limitaciones y ejemplos para comprender cómo se relacionan. También tomaré como referencia la bibliografía que aparece en el documento. Una precisión importante: el PDF contiene el temario y las referencias bibliográficas, no el texto completo de los libros; por eso, no atribuiré a un libro una explicación concreta que no haya podido verificar en su contenido.

UNIDAD 1. APLICACIONES CLOUD NATIVE
1.1. Introducción a las aplicaciones Cloud Native
¿Qué significa Cloud Native?
El término Cloud Native o nativo de la nube hace referencia a una forma de diseñar, desarrollar, desplegar y administrar aplicaciones aprovechando las capacidades de las plataformas de computación en la nube.

Una aplicación Cloud Native no es simplemente una aplicación tradicional que se instala en un servidor ubicado en Internet. Es una aplicación construida para aprovechar características como:

- Escalabilidad.
- Automatización.
- Distribución de servicios.
- Tolerancia a fallos.
- Despliegues frecuentes.
- Administración dinámica de recursos.
- Monitoreo continuo.
  El objetivo es que las aplicaciones puedan adaptarse a cambios en la demanda, recuperarse de problemas y evolucionar sin tener que reconstruir toda su infraestructura.

Por ejemplo, imaginemos una tienda en línea que vende productos tecnológicos. Durante un día normal puede recibir 100 usuarios simultáneos, pero durante una promoción puede recibir 5.000.

En una arquitectura tradicional, la empresa podría necesitar comprar y configurar servidores adicionales para soportar esa demanda. En una arquitectura Cloud Native, puede utilizar infraestructura que permita aumentar o disminuir los recursos de manera automatizada, según las necesidades del sistema.
Aplicaciones tradicionales frente a aplicaciones Cloud Native
Característica Aplicación tradicional Aplicación Cloud Native
Infraestructura Servidores generalmente fijos Infraestructura flexible y dinámica
Despliegue Puede requerir procesos manuales Puede automatizarse
Escalabilidad Suele requerir ampliar servidores Puede aumentar o disminuir instancias
Arquitectura Frecuentemente monolítica Puede utilizar microservicios
Recuperación Puede depender de intervención manual Puede automatizarse
Configuración Puede estar integrada al entorno Se administra de forma externa
Actualizaciones Pueden ser complejas Pueden realizarse continuamente

Esto no significa que todas las aplicaciones tradicionales sean monolíticas ni que todas las aplicaciones Cloud Native deban utilizar microservicios. Son enfoques arquitectónicos diferentes, y la elección depende de los requisitos del proyecto.
Principales objetivos de Cloud Native

1. Agilidad

Permite desarrollar y publicar nuevas funcionalidades con mayor rapidez. Los equipos pueden realizar cambios pequeños sin tener que modificar todo el sistema.

2. Escalabilidad

Permite adaptar la capacidad de procesamiento a la cantidad de usuarios o solicitudes que recibe una aplicación.

3. Disponibilidad

Busca que los servicios permanezcan accesibles incluso cuando algunos componentes presentan problemas.

4. Automatización

Permite automatizar tareas como pruebas, construcción de imágenes, despliegues y recuperación de servicios.

5. Flexibilidad

Facilita cambiar componentes tecnológicos o aumentar recursos sin rediseñar completamente la aplicación.
Ejemplo práctico
Una plataforma de comercio electrónico puede dividir sus funcionalidades en distintos componentes:

- Servicio de usuarios: administra cuentas y autenticación.
- Servicio de productos: administra el catálogo.
- Servicio de pedidos: procesa las compras.
- Servicio de pagos: gestiona las transacciones.
- Servicio de notificaciones: envía confirmaciones.
  Cada componente puede desarrollarse y desplegarse de forma independiente. Si aumenta la cantidad de consultas al catálogo, se pueden ejecutar más instancias del servicio de productos sin necesidad de aumentar necesariamente las instancias del servicio de notificaciones.

Idea principal: Cloud Native es una forma de construir y operar software para aprovechar la elasticidad, automatización y distribución de la nube. No se limita a utilizar un proveedor como AWS, Azure o Google Cloud.

La bibliografía de Josh Long y Kenny Bastani aborda precisamente la aplicación Cloud Native, sus motivaciones, los principios de escalabilidad y confiabilidad y la metodología Twelve-Factor.
Cloud Native Java [Book]+1

1.2. Modelo de computación en la nube
¿Qué es la computación en la nube?
La computación en la nube (Cloud Computing) es un modelo que permite acceder a recursos informáticos a través de una red, generalmente Internet, sin que el usuario tenga que adquirir y administrar directamente toda la infraestructura física.

Entre los recursos que se pueden utilizar están:

- Servidores.
- Almacenamiento.
- Bases de datos.
- Redes.
- Sistemas operativos.
- Plataformas de desarrollo.
- Aplicaciones.
- Herramientas de análisis.
  En lugar de comprar un servidor físico, una empresa puede contratar una máquina virtual en un proveedor de nube y pagar por los recursos que utiliza.
  Características principales de la computación en la nube

1. Autoservicio bajo demanda

El usuario puede solicitar recursos cuando los necesita, sin depender de que un técnico del proveedor realice manualmente cada solicitud.

Ejemplo: crear una máquina virtual desde un panel de administración.

2. Acceso amplio a la red

Los servicios pueden utilizarse desde diferentes dispositivos conectados a una red, como computadoras, teléfonos y tabletas.

3. Agrupación de recursos

El proveedor comparte y administra un conjunto de recursos físicos para atender a múltiples clientes, manteniendo el aislamiento correspondiente entre ellos.

4. Elasticidad rápida

Los recursos pueden aumentar o disminuir según la demanda.

Ejemplo: una aplicación puede utilizar más capacidad durante una campaña comercial y reducirla cuando termina.

5. Servicio medido

El consumo de recursos puede medirse y facturarse según el uso, la capacidad contratada o el modelo de precios del proveedor.
Modelos de servicio de computación en la nube
Existen tres modelos principales: IaaS, PaaS y SaaS.

IaaS — Infrastructure as a Service

Infraestructura como servicio. Proporciona recursos como máquinas virtuales, redes y almacenamiento.

El cliente administra el sistema operativo, las aplicaciones y sus datos, mientras que el proveedor administra la infraestructura física.

Ejemplo: Amazon EC2, Azure Virtual Machines.

PaaS — Platform as a Service

Plataforma como servicio. Proporciona un entorno para desarrollar, ejecutar y desplegar aplicaciones sin administrar directamente toda la infraestructura subyacente.

Ejemplo: Google App Engine y plataformas administradas de despliegue de aplicaciones.

SaaS — Software as a Service

Software como servicio. Permite utilizar aplicaciones completas a través de Internet, generalmente mediante un navegador.

Ejemplo: Gmail, Microsoft 365 y Salesforce.

Diferencias entre IaaS, PaaS y SaaS
Aspecto IaaS PaaS SaaS
Recurso principal Infraestructura Plataforma Aplicación
Administración del servidor físico Proveedor Proveedor Proveedor
Administración del sistema operativo Cliente Generalmente proveedor Proveedor
Desarrollo de aplicaciones Cliente Cliente No es necesario
Uso principal Crear infraestructura Desarrollar y desplegar Utilizar software

Modelos de implementación de la nube
Además de los modelos de servicio, existen diferentes formas de implementar la infraestructura.

Nube pública

Los recursos son proporcionados por un proveedor externo y se ofrecen a diferentes clientes mediante una infraestructura compartida.

Ejemplo: AWS, Microsoft Azure y Google Cloud.

Nube privada

La infraestructura está destinada exclusivamente a una organización. Puede estar ubicada en sus instalaciones o administrada por un proveedor externo.

Se utiliza cuando una organización necesita un mayor control sobre su entorno.

Nube híbrida

Combina infraestructura privada y pública. Permite distribuir aplicaciones y datos entre ambos entornos.

Ejemplo: una empresa mantiene información interna en su infraestructura privada y utiliza servicios de nube pública para alojar su aplicación web.

Nube comunitaria

Es una infraestructura compartida por varias organizaciones que tienen necesidades o requisitos comunes.
Ventajas de la computación en la nube

- Reduce la necesidad de adquirir infraestructura física propia.
- Permite utilizar recursos bajo demanda.
- Facilita el acceso remoto.
- Permite aumentar o reducir la capacidad.
- Ofrece diferentes servicios administrados.
- Facilita la continuidad operativa mediante mecanismos de respaldo y recuperación.
  Desventajas y desafíos
- Dependencia de la conexión de red.
- Posibles costos inesperados por consumo de recursos.
- Dependencia de las características de un proveedor.
- Necesidad de proteger datos y credenciales.
- Requisitos legales y de privacidad.
- Posibles interrupciones de los servicios del proveedor.
  Idea principal: Cloud Computing proporciona los recursos tecnológicos; Cloud Native aprovecha esos recursos mediante una arquitectura y prácticas de desarrollo preparadas para entornos dinámicos y distribuidos.

  1.3. Características de las aplicaciones Cloud Native
  Las aplicaciones Cloud Native tienen características que permiten que funcionen adecuadamente en infraestructuras dinámicas y distribuidas.

1. Escalabilidad
   La escalabilidad es la capacidad de una aplicación para soportar un aumento o disminución de la carga de trabajo.

Existen dos formas principales:

Escalabilidad vertical

Consiste en aumentar los recursos de una máquina existente.

Por ejemplo:

- Aumentar la memoria RAM.
- Asignar más CPU.
- Aumentar la capacidad de almacenamiento.
  Si una máquina virtual tiene 2 GB de RAM, se puede ampliar a 8 GB para soportar una mayor carga.

Escalabilidad horizontal

Consiste en agregar más instancias de una aplicación para distribuir el trabajo.

Por ejemplo, en lugar de tener un único servidor ejecutando una aplicación, se pueden ejecutar tres instancias que atiendan las solicitudes de los usuarios.

cloudavocado.com

La escalabilidad horizontal es especialmente importante en arquitecturas distribuidas porque permite distribuir las solicitudes entre diferentes instancias. 2. Alta disponibilidad
La alta disponibilidad busca que un sistema permanezca operativo durante la mayor cantidad de tiempo posible.

Para conseguirlo se pueden utilizar:

- Varias instancias de una aplicación.
- Balanceadores de carga.
- Replicación de datos.
- Distribución de servicios en diferentes zonas.
- Supervisión del estado de los componentes.
  Ejemplo:

Si una aplicación tiene tres instancias y una deja de responder, un balanceador puede dejar de enviarle solicitudes y continuar utilizando las otras dos. 3. Resiliencia
La resiliencia es la capacidad de un sistema para continuar funcionando o recuperarse cuando alguno de sus componentes falla.

Por ejemplo, si el servicio de notificaciones no está disponible, el servicio de pedidos debería poder conservar la información de la compra y evitar que toda la aplicación deje de funcionar.

Algunas estrategias relacionadas con la resiliencia son:

- Reintentos controlados.
- Tiempos de espera.
- Circuit Breaker.
- Manejo de excepciones.
- Recuperación automática.

4. Desacoplamiento
   El desacoplamiento significa que los componentes de una aplicación tienen una dependencia limitada entre sí.

Por ejemplo, el servicio de pedidos no debería necesitar conocer todos los detalles internos del servicio de notificaciones. Solo necesita utilizar una interfaz definida para solicitar que se envíe una confirmación.

El desacoplamiento permite modificar un componente sin tener que cambiar necesariamente todos los demás. 5. Automatización
Las aplicaciones Cloud Native suelen utilizar procesos automatizados para construir, probar y desplegar software.

Una práctica importante es CI/CD:

- CI (Integración continua): permite integrar frecuentemente cambios en el código y ejecutar pruebas automáticas.
- CD (Entrega o despliegue continuo): automatiza la preparación o publicación de nuevas versiones de una aplicación.
  Ejemplo:

Cuando un desarrollador sube código a GitHub, un flujo automatizado puede ejecutar pruebas, construir una imagen Docker y preparar su despliegue. 6. Observabilidad
La observabilidad permite comprender qué ocurre dentro de una aplicación mediante información obtenida durante su ejecución.

Se apoya principalmente en tres elementos:

Logs (registros): contienen eventos y mensajes generados por la aplicación.

Ejemplo: un registro que indica que un usuario inició sesión.

Métricas: representan valores numéricos sobre el comportamiento del sistema.

Ejemplo:

- Uso de CPU.
- Memoria utilizada.
- Cantidad de solicitudes.
- Tiempo promedio de respuesta.
  Trazas distribuidas: permiten seguir una solicitud mientras pasa por diferentes servicios.

Ejemplo: una compra puede pasar por el servicio de pedidos, inventario y pagos. Una traza permite analizar cuánto tiempo tomó cada operación. 7. Portabilidad
La portabilidad permite ejecutar una aplicación en diferentes entornos con pocas modificaciones.

Los contenedores contribuyen a esta característica porque empaquetan una aplicación con sus dependencias.

Una misma imagen puede ejecutarse en un equipo de desarrollo, un servidor de pruebas o una plataforma de nube compatible. 8. Administración externa de la configuración
La configuración debe mantenerse separada del código de la aplicación.

Por ejemplo, una aplicación puede conectarse a diferentes bases de datos según el entorno:

- Desarrollo.
- Pruebas.
- Producción.
  La URL de conexión, las credenciales y otros parámetros no deberían estar escritos directamente en el código fuente.

9. Despliegue independiente
   En arquitecturas basadas en servicios independientes, cada componente puede actualizarse sin desplegar obligatoriamente toda la aplicación.

Esto permite publicar cambios con menor impacto sobre los demás componentes.

Idea principal: las características Cloud Native buscan que las aplicaciones sean escalables, disponibles, resilientes, observables, automatizadas y fáciles de mantener.

1.4. Topologías: contenedores y Serverless
Una topología describe cómo se organizan y ejecutan los componentes de una aplicación dentro de una infraestructura.

El sílabo identifica dos enfoques: contenedores y Serverless.
A. Contenedores
Un contenedor es una unidad de software que incluye una aplicación y los elementos necesarios para ejecutarla, como bibliotecas, dependencias y archivos de configuración.

Su finalidad es proporcionar un entorno de ejecución consistente.

Por ejemplo, una aplicación desarrollada con Node.js puede necesitar una versión específica del entorno de ejecución y varias dependencias. En lugar de instalar todo manualmente en cada servidor, se puede crear una imagen que incluya estos componentes.

aellxx.dev

Características de los contenedores

1. Aislamiento

Los procesos de un contenedor están aislados de otros procesos y aplicaciones mediante mecanismos del sistema operativo.

2. Portabilidad

Pueden ejecutarse en diferentes entornos compatibles con la tecnología de contenedores.

3. Ligereza

Generalmente comparten el kernel del sistema operativo anfitrión, por lo que suelen consumir menos recursos que una máquina virtual completa.

4. Rapidez de inicio

Normalmente pueden iniciarse en pocos segundos o menos, dependiendo de la aplicación y del entorno.

5. Reproducibilidad

Permiten utilizar una misma imagen para ejecutar la aplicación en distintos entornos.
Diferencia entre máquina virtual y contenedor

informatik-aktuell.de

Característica Máquina virtual Contenedor
Sistema operativo Cada máquina tiene su propio sistema operativo invitado Comparte el kernel del anfitrión
Tamaño Generalmente mayor Generalmente menor
Inicio Suele ser más lento Suele ser más rápido
Aislamiento A nivel de virtualización de hardware A nivel de sistema operativo
Recursos Puede requerir más recursos Suele utilizar menos recursos

Los contenedores no reemplazan por completo a las máquinas virtuales. Ambos pueden utilizarse juntos. Por ejemplo, un servidor virtual puede ejecutar Docker y alojar varios contenedores.
Conceptos fundamentales de Docker
Docker es una plataforma que facilita la creación, distribución y ejecución de contenedores.

Sus conceptos principales son:

- Imagen: plantilla que contiene la aplicación y sus dependencias.
- Contenedor: instancia ejecutable de una imagen.
- Dockerfile: archivo con instrucciones para construir una imagen.
- Registro (Registry): repositorio donde se almacenan y distribuyen imágenes.
- Volumen: mecanismo para conservar datos fuera del ciclo de vida de un contenedor.
- Red: permite establecer comunicación entre contenedores y otros componentes.
  Ejemplo de un Dockerfile sencillo:
  FROM node:22-alpine

WORKDIR /app

COPY package\*.json ./

RUN npm install

COPY . .

EXPOSE 3000

CMD ["npm", "start"]

Explicación:

- FROM: define la imagen base.
- WORKDIR: establece el directorio de trabajo.
- COPY: copia archivos al contenedor.
- RUN: ejecuta instrucciones durante la construcción.
- EXPOSE: documenta el puerto utilizado por la aplicación.
- CMD: establece el comando que se ejecutará al iniciar el contenedor.
  Con este archivo se puede construir una imagen que contenga una aplicación Node.js.
  B. Serverless
  Serverless significa literalmente «sin servidor», pero no significa que no existan servidores.

Es un modelo en el que el proveedor administra la infraestructura necesaria para ejecutar el código. El desarrollador se concentra principalmente en implementar la lógica de negocio.

En lugar de administrar directamente un servidor, el desarrollador puede crear funciones que se ejecutan cuando ocurre un evento.

maxidica.com.br

¿Cómo funciona Serverless?
El funcionamiento general es el siguiente:

1. Un usuario realiza una solicitud o se produce un evento.
2. El evento activa una función.
3. La plataforma ejecuta el código.
4. La función realiza una operación.
5. Se devuelve un resultado o se genera otro evento.
6. El proveedor administra los recursos necesarios para la ejecución.
   Ejemplo:

Una tienda en línea necesita generar una miniatura cuando un usuario carga una imagen de un producto.

El proceso puede ser:

1. El usuario carga una imagen.
2. La imagen se almacena en un servicio de almacenamiento.
3. El almacenamiento genera un evento.
4. Una función Serverless recibe el evento.
5. La función crea una miniatura.
6. La miniatura se almacena para que pueda mostrarse en la tienda.
   Características de Serverless

- El proveedor administra los servidores.
- La ejecución puede activarse mediante eventos.
- Puede escalar automáticamente.
- El costo puede calcularse según las ejecuciones y los recursos consumidos.
- Permite desarrollar funciones pequeñas y específicas.
  Tipos de servicios Serverless
  FaaS (Function as a Service)

Permite ejecutar funciones individuales sin administrar directamente los servidores.

Ejemplo: AWS Lambda.

BaaS (Backend as a Service)

Proporciona servicios de backend administrados, como autenticación, bases de datos o almacenamiento.

Ejemplo: servicios administrados de Firebase.
Ventajas de Serverless

- Reduce la administración de infraestructura.
- Facilita desarrollar funciones independientes.
- Permite responder a eventos.
- Puede reducir costos cuando la carga de trabajo es intermitente.
- Facilita el escalamiento automático.
  Desventajas de Serverless
- Dependencia del proveedor.
- Límites de tiempo y recursos de ejecución.
- Posibles retrasos de arranque en determinadas plataformas.
- Mayor dificultad para depurar procesos distribuidos.
- Costos difíciles de anticipar si existe un volumen elevado de ejecuciones.
  Diferencias entre contenedores y Serverless
  Característica Contenedores Serverless
  Administración Se administra la ejecución y los recursos de contenedores El proveedor administra gran parte de la infraestructura
  Ejecución Procesos o servicios que permanecen activos según su configuración Funciones o servicios activados según eventos o solicitudes
  Control Mayor control del entorno Menor control de la infraestructura
  Escalabilidad Puede administrarse mediante orquestadores Suele estar integrada en la plataforma
  Uso común APIs, aplicaciones web y microservicios Procesamiento de eventos y tareas específicas

Idea principal: los contenedores permiten empaquetar y ejecutar aplicaciones de manera consistente; Serverless permite ejecutar código sin administrar directamente los servidores que lo soportan.

1.5. Arquitecturas para aplicaciones Cloud Native
¿Qué es una arquitectura de software?
Una arquitectura de software describe la estructura de una aplicación, sus componentes, las responsabilidades de cada uno y las formas en que se comunican.

En el contexto Cloud Native, la arquitectura debe facilitar la escalabilidad, el mantenimiento, la disponibilidad y la evolución de los sistemas.

Existen diferentes enfoques arquitectónicos. Entre los más importantes están la arquitectura monolítica, la arquitectura por capas y la arquitectura de microservicios.
A. Arquitectura monolítica
Una arquitectura monolítica organiza la mayor parte de las funcionalidades de una aplicación dentro de una única unidad de despliegue.

Por ejemplo, un sistema de ventas puede contener:

- Gestión de usuarios.
- Catálogo de productos.
- Inventario.
- Pedidos.
- Pagos.
  Aunque el código esté dividido internamente en módulos, todo puede construirse y desplegarse como una única aplicación.

codeandosimple.com

Ventajas:

- Es más sencilla para proyectos pequeños.
- Facilita comenzar el desarrollo.
- Puede simplificar las pruebas iniciales.
- La comunicación entre módulos puede ser directa.
- Requiere menos infraestructura al principio.
  Desventajas:
- Los cambios pueden requerir desplegar toda la aplicación.
- El crecimiento puede hacer que el código sea difícil de mantener.
- Un problema grave puede afectar a toda la aplicación.
- Escalar una funcionalidad puede requerir escalar todo el sistema.
- Los equipos pueden tener dificultades para trabajar de forma independiente.
  Una arquitectura monolítica no es necesariamente incorrecta. Para proyectos pequeños o medianos puede ser una solución adecuada.
  B. Arquitectura por capas
  La arquitectura por capas organiza una aplicación según las responsabilidades de sus componentes.

Una estructura común contiene:

1. Capa de presentación

Es la parte con la que interactúa el usuario.

Puede ser una aplicación web, móvil o una interfaz de escritorio.

2. Capa de lógica de negocio

Contiene las reglas y operaciones principales de la aplicación.

Ejemplo: calcular el total de una compra o validar si existe suficiente inventario.

3. Capa de acceso a datos

Se encarga de comunicarse con la base de datos y realizar operaciones de lectura, escritura, actualización y eliminación.

davidadarme.com

Ejemplo:

Cuando un usuario consulta sus pedidos:

1. La interfaz envía una solicitud.
2. La capa de negocio verifica la operación.
3. La capa de acceso a datos consulta la base de datos.
4. La información regresa a la capa de negocio.
5. La interfaz muestra los resultados.
   La arquitectura por capas permite organizar mejor el código, aunque no significa necesariamente que cada capa sea un servicio independiente.
   C. Arquitectura de microservicios
   La arquitectura de microservicios divide una aplicación en servicios pequeños, independientes y organizados alrededor de capacidades específicas del negocio.

Cada servicio tiene una responsabilidad concreta y puede desarrollarse, desplegarse y escalarse de forma independiente.

blog.algomaster.io

Ejemplo de una tienda en línea:
Microservicio Responsabilidad
Usuarios Administrar cuentas y perfiles
Productos Administrar catálogo
Inventario Controlar existencias
Pedidos Gestionar compras
Pagos Procesar pagos
Notificaciones Enviar mensajes

Los servicios se comunican mediante mecanismos como:

- HTTP y APIs REST.
- Mensajería.
- Eventos.
- Protocolos de comunicación internos.
  Características de los microservicios
  Independencia: cada servicio tiene una responsabilidad definida.

Despliegue independiente: se puede actualizar un servicio sin desplegar toda la aplicación.

Escalabilidad independiente: se pueden ejecutar más instancias del servicio que recibe mayor demanda.

Desacoplamiento: los servicios se comunican mediante contratos o interfaces definidas.

Autonomía tecnológica: distintos servicios pueden utilizar tecnologías diferentes, siempre que puedan comunicarse correctamente.
Ventajas

- Facilita la evolución de funcionalidades independientes.
- Permite escalar componentes específicos.
- Favorece equipos de desarrollo autónomos.
- Permite aislar determinadas fallas.
- Facilita la implementación de despliegues independientes.
  Desventajas
- Aumenta la complejidad de la infraestructura.
- Requiere comunicación entre servicios.
- Puede introducir latencia de red.
- Complica el monitoreo y la depuración.
- Requiere estrategias para administrar datos distribuidos.
- Exige mayor atención a la seguridad de las comunicaciones.
  Monolitos frente a microservicios
  Aspecto Monolítica Microservicios
  Despliegue Una unidad principal Varias unidades independientes
  Comunicación Principalmente interna Comunicación por red o mensajería
  Escalabilidad Puede escalarse toda la aplicación Se escalan servicios específicos
  Complejidad inicial Generalmente menor Generalmente mayor
  Mantenimiento Puede complicarse al crecer Depende de la calidad de los límites entre servicios
  Infraestructura Más sencilla Requiere mayor coordinación

D. Arquitectura orientada a eventos
En una arquitectura orientada a eventos, los componentes se comunican mediante eventos que representan sucesos importantes del sistema.

Por ejemplo, cuando un cliente realiza una compra, el servicio de pedidos puede publicar un evento llamado PedidoCreado.

Otros componentes pueden reaccionar:

- Inventario descuenta las unidades.
- Notificaciones envía una confirmación.
- Analítica registra la operación.
  El servicio que genera el evento no necesita ejecutar directamente todas las operaciones de los demás componentes.

blogs.mulesoft.com

Ventajas:

- Reduce el acoplamiento entre componentes.
- Facilita procesar tareas de manera asíncrona.
- Permite incorporar nuevos consumidores de eventos.
  Desventajas:
- Puede ser más difícil rastrear el recorrido de una operación.
- Los eventos pueden procesarse con retraso.
- Se debe controlar la duplicación de eventos.
- La consistencia de los datos puede ser eventual.
  ¿Qué arquitectura conviene utilizar?
  No existe una arquitectura que sea la mejor para todos los proyectos.
- Un sistema pequeño puede funcionar adecuadamente como monolito.
- Una aplicación con módulos claramente separados puede utilizar arquitectura por capas.
- Una plataforma grande con equipos independientes puede beneficiarse de microservicios.
- Un sistema que necesita reaccionar a múltiples sucesos puede utilizar arquitectura orientada a eventos.
  Idea principal: Cloud Native no significa obligatoriamente utilizar microservicios. Significa diseñar una aplicación para aprovechar las características de los entornos cloud y elegir una arquitectura adecuada a sus necesidades.

La obra Cloud Native Patterns de Cornelia Davis destaca que el diseño Cloud Native está relacionado con la capacidad de adaptación, la operación distribuida y la tolerancia al cambio.
Cornelia Davis+1

UNIDAD 2. PATRONES DE DISEÑO Y TECNOLOGÍAS
2.1. Twelve-Factor App
¿Qué es Twelve-Factor App?
Twelve-Factor App es una metodología que establece doce principios para desarrollar aplicaciones modernas, especialmente aplicaciones web y servicios que se ejecutan en entornos dinámicos.

Su finalidad es facilitar que las aplicaciones sean:

- Portables.
- Escalables.
- Fáciles de desplegar.
- Independientes del entorno.
- Preparadas para la automatización.
- Sencillas de mantener.
  Esta metodología fue creada para orientar el desarrollo de aplicaciones que pueden ejecutarse en diferentes entornos de infraestructura.

El libro Cloud Native Java, de Josh Long y Kenny Bastani, incluye los doce factores como parte de la explicación de las aplicaciones Cloud Native.
Cloud Native Java [Book]+1

Los doce factores
Factor 1
Codebase — Base de código

Una aplicación debe tener una única base de código administrada mediante un sistema de control de versiones, como Git.

Puede tener diferentes despliegues que utilizan esa misma base de código.

Ejemplo: el mismo repositorio puede desplegarse en desarrollo, pruebas y producción.

Factor 2
Dependencies — Dependencias

Las dependencias deben declararse explícitamente y mantenerse aisladas.

La aplicación no debería depender de bibliotecas instaladas manualmente en el servidor.

Ejemplo: un proyecto Node.js utiliza package.json para declarar sus dependencias.

Factor 3
Config — Configuración

La configuración debe mantenerse separada del código.

Los valores que cambian entre entornos deben proporcionarse mediante variables de entorno u otros mecanismos de configuración.

Ejemplo: la dirección de la base de datos no debería estar escrita directamente en el código.

Factor 4
Backing Services — Servicios de respaldo

Las bases de datos, sistemas de almacenamiento, servicios de mensajería y otros recursos externos deben tratarse como servicios conectados a la aplicación.

Ejemplo: una aplicación puede utilizar PostgreSQL como servicio de base de datos y un proveedor de correo electrónico para enviar notificaciones.

Factor 5
Build, Release, Run — Construcción, publicación y ejecución

El proceso debe dividirse en tres etapas:

- Build: transforma el código en un paquete ejecutable.
- Release: combina el paquete con la configuración del entorno.
- Run: ejecuta la versión publicada.
  Separar estas etapas permite mantener un proceso de despliegue ordenado y reproducible.

Factor 6
Processes — Procesos

La aplicación debe ejecutarse como uno o varios procesos sin estado.

Esto significa que no debe depender de la memoria local de una instancia para conservar información importante entre solicitudes.

Ejemplo: las sesiones de usuarios pueden almacenarse en un servicio externo en lugar de depender de la memoria de un servidor específico.

Factor 7
Port Binding — Vinculación de puertos

La aplicación debe exponerse mediante un puerto y ofrecer un servicio accesible a través de él.

Ejemplo: una aplicación web puede escuchar solicitudes HTTP en el puerto 3000.

Factor 8
Concurrency — Concurrencia

La aplicación debe poder escalar horizontalmente mediante la ejecución de múltiples procesos o instancias.

Ejemplo: ejecutar varias instancias de una API para atender más solicitudes simultáneas.

Factor 9
Disposability — Desechabilidad

Los procesos deben poder iniciarse y detenerse rápidamente, de forma segura y controlada.

Esto facilita los despliegues, el escalamiento y la recuperación ante fallos.

Factor 10
Dev/Prod Parity — Paridad entre desarrollo y producción

Los entornos de desarrollo, pruebas y producción deben ser lo más similares posible.

Esto reduce los problemas causados por diferencias entre entornos.

Ejemplo: utilizar PostgreSQL tanto en desarrollo como en producción, en lugar de desarrollar con una base de datos completamente diferente.

Factor 11
Logs — Registros

Los registros deben tratarse como flujos de eventos generados por la aplicación.

La aplicación debe escribir sus eventos y permitir que una plataforma externa los recopile, almacene y analice.

Factor 12
Admin Processes — Procesos administrativos

Las tareas administrativas deben ejecutarse como procesos independientes, utilizando el mismo código y configuración de la aplicación.

Ejemplo: ejecutar un proceso para actualizar información o realizar una migración de base de datos.

Ejemplo de aplicación de Twelve-Factor
Imaginemos una API desarrollada con Node.js que administra pedidos.

Para aplicar los principios:

1. Se almacena el código en GitHub.
2. Se declaran las dependencias en package.json.
3. Se utilizan variables de entorno para configurar la conexión a PostgreSQL.
4. PostgreSQL se administra como un servicio externo.
5. Se construye una versión de la aplicación.
6. La API no guarda información importante únicamente en la memoria local.
7. Se expone mediante un puerto HTTP.
8. Se pueden ejecutar varias instancias.
9. Las instancias pueden reiniciarse sin perder información persistente.
10. Se mantienen entornos similares.
11. Los registros se envían a un sistema centralizado.
12. Las tareas administrativas se ejecutan mediante procesos separados.
    Importancia de Twelve-Factor
    Esta metodología permite reducir problemas comunes cuando una aplicación pasa de un entorno local a uno de producción.

También facilita el uso de contenedores, plataformas de despliegue automatizado y servicios administrados.

Idea principal: Twelve-Factor App establece buenas prácticas para que las aplicaciones puedan desarrollarse, configurarse, desplegarse y ejecutarse de manera consistente en entornos cloud.

2.2. Aplicaciones en contenedores: Docker
¿Qué es Docker?
Docker es una plataforma que permite crear, distribuir y ejecutar aplicaciones dentro de contenedores.

Su objetivo es facilitar que una aplicación funcione de manera consistente en diferentes entornos.

Por ejemplo, un desarrollador puede tener una aplicación que funciona correctamente en su computadora, pero presenta errores al ejecutarla en otro servidor debido a diferencias en las versiones de las dependencias.

Docker ayuda a resolver este problema empaquetando la aplicación y su entorno de ejecución en una imagen.
Arquitectura general de Docker
Docker utiliza una arquitectura cliente-servidor.

linkedin.com

Sus componentes principales son:

Docker Client

Es la interfaz mediante la cual el usuario ejecuta comandos, por ejemplo:
docker build
docker pull
docker run

Docker Daemon

Es el servicio que administra los objetos de Docker, como imágenes, contenedores, redes y volúmenes.

Docker Images

Son plantillas inmutables que contienen los elementos necesarios para crear contenedores.

Docker Containers

Son instancias ejecutables de imágenes.

Docker Registry

Es un repositorio para almacenar y distribuir imágenes.

Un ejemplo de registro público es Docker Hub.
Diferencia entre imagen y contenedor
Una imagen es la plantilla que permite crear un contenedor.

Un contenedor es la instancia que ejecuta la aplicación a partir de esa imagen.

Una analogía sencilla:

- Imagen: el molde.
- Contenedor: el objeto creado utilizando ese molde.
  Una misma imagen puede utilizarse para crear varios contenedores.
  ¿Qué es un Dockerfile?
  Un Dockerfile es un archivo de texto que contiene instrucciones para construir una imagen Docker.

Ejemplo:
FROM node:22-alpine

WORKDIR /app

COPY package\*.json ./

RUN npm install

COPY . .

EXPOSE 3000

CMD ["npm", "start"]

Este archivo permite construir una imagen para una aplicación Node.js.
Comandos básicos de Docker
Comando Función
docker --version Consulta la versión de Docker
docker pull nginx Descarga una imagen
docker images Lista las imágenes
docker ps Lista contenedores activos
docker ps -a Lista todos los contenedores
docker run nginx Ejecuta un contenedor
docker stop ID Detiene un contenedor
docker start ID Inicia un contenedor detenido
docker rm ID Elimina un contenedor
docker rmi nginx Elimina una imagen
docker logs ID Consulta los registros
docker build -t mi-app . Construye una imagen

Ejemplo: ejecutar Nginx con Docker
Nginx es un servidor web que puede utilizarse para servir contenido web y actuar como proxy inverso.

Para ejecutar un contenedor:
docker run -d -p 8080:80 --name servidor-web nginx

Explicación:

- docker run: crea y ejecuta un contenedor.
- -d: ejecuta el contenedor en segundo plano.
- -p 8080:80: conecta el puerto 8080 del equipo con el puerto 80 del contenedor.
- --name servidor-web: asigna un nombre al contenedor.
- nginx: especifica la imagen que se utilizará.
  Después se puede acceder a:
  http://localhost:8080

Para consultar el contenedor:
docker ps

Para detenerlo:
docker stop servidor-web

Volúmenes en Docker
Los contenedores pueden ser eliminados y creados nuevamente. Por eso, los datos importantes no deberían depender únicamente de su sistema de archivos interno.

Docker proporciona volúmenes para conservar información fuera del ciclo de vida del contenedor.

Ejemplo:
docker volume create datos-postgres

Un volumen puede utilizarse para almacenar los datos de una base de datos, de manera que no se pierdan al reemplazar el contenedor.
Redes en Docker
Las redes permiten que los contenedores se comuniquen entre sí.

Por ejemplo, una aplicación web puede ejecutarse en un contenedor y PostgreSQL en otro.

La aplicación puede conectarse a la base de datos utilizando el nombre del servicio o contenedor dentro de una red Docker adecuada.
Docker Compose
Docker Compose permite definir y administrar aplicaciones compuestas por varios contenedores mediante un archivo de configuración.

Ejemplo:
services:
app:
image: node:22-alpine
working_dir: /app
volumes: - .:/app
command: npm run dev -- --host 0.0.0.0
ports: - "3000:3000"
depends_on: - db

db:
image: postgres:17
environment:
POSTGRES_USER: postgres
POSTGRES_PASSWORD: postgres
POSTGRES_DB: tienda
volumes: - datos-postgres:/var/lib/postgresql/data

volumes:
datos-postgres:

Este ejemplo define dos servicios:

- app: aplicación Node.js.
- db: base de datos PostgreSQL.
  También define un volumen para conservar los datos de PostgreSQL.

Idea principal: Docker facilita empaquetar aplicaciones, ejecutar entornos reproducibles y administrar contenedores. Sin embargo, Docker por sí solo no resuelve toda la administración de cientos de contenedores distribuidos.

2.3. Gestión de contenedores con Kubernetes
¿Qué es Kubernetes?
Kubernetes es una plataforma de orquestación de contenedores que permite desplegar, administrar, escalar y supervisar aplicaciones distribuidas en contenedores.

Cuando una aplicación tiene pocos contenedores, se pueden administrar manualmente con Docker.

Pero cuando existen muchos contenedores ejecutándose en diferentes servidores, la administración se vuelve más compleja.

Por ejemplo, una plataforma puede tener:

- 10 contenedores para la API.
- 5 contenedores para el servicio de productos.
- 3 contenedores para el servicio de usuarios.
- 2 contenedores para notificaciones.
  Kubernetes ayuda a coordinar estos componentes.
  ¿Qué es la orquestación de contenedores?
  La orquestación consiste en automatizar tareas relacionadas con la ejecución y administración de contenedores.

Entre ellas:

- Despliegue de aplicaciones.
- Escalamiento.
- Recuperación de contenedores.
- Distribución de cargas.
- Administración de configuraciones.
- Exposición de servicios.
- Actualización de versiones.
  Arquitectura de Kubernetes
  Un clúster de Kubernetes está formado por un plano de control y uno o varios nodos de trabajo.

cloudoptimo.com

Componentes principales

1. Cluster

Es el conjunto de máquinas que trabajan coordinadamente para ejecutar aplicaciones administradas por Kubernetes.

2. Control Plane

Es el conjunto de componentes responsables de administrar el clúster y tomar decisiones sobre su estado.

Entre sus componentes están:

- API Server: recibe las solicitudes de administración.
- Scheduler: selecciona el nodo donde se ejecutará un Pod.
- Controller Manager: ejecuta controladores que ayudan a mantener el estado deseado.
- etcd: almacena información del estado del clúster.

3. Node

Es una máquina física o virtual que ejecuta las cargas de trabajo.

4. Kubelet

Es un agente que se ejecuta en cada nodo y se comunica con el plano de control para garantizar que los Pods asignados estén funcionando.

5. Pod

Es la unidad mínima de ejecución de Kubernetes.

Un Pod contiene uno o varios contenedores que comparten determinados recursos, como almacenamiento y red.

6. Container Runtime

Es el componente encargado de ejecutar los contenedores en los nodos.
Objetos fundamentales de Kubernetes
Deployment

Permite definir y administrar las réplicas de una aplicación.

Por ejemplo, se puede indicar que una API debe tener tres instancias ejecutándose.

Service

Proporciona un punto de acceso estable para comunicarse con un conjunto de Pods.

Esto resulta útil porque los Pods pueden crearse, eliminarse o cambiar de dirección IP.

ConfigMap

Permite almacenar información de configuración que no es confidencial.

Secret

Permite almacenar información sensible, como contraseñas y tokens. Debe complementarse con controles de acceso y medidas de protección adecuadas.

Namespace

Permite organizar los recursos del clúster en espacios lógicos.

Por ejemplo, se pueden separar los recursos de desarrollo y producción.

Ingress

Permite definir reglas para dirigir tráfico HTTP y HTTPS hacia servicios del clúster mediante un controlador de Ingress.
Ejemplo de Deployment en Kubernetes
El siguiente archivo define una aplicación que debe tener tres réplicas:
apiVersion: apps/v1
kind: Deployment

metadata:
name: mi-aplicacion

spec:
replicas: 3

selector:
matchLabels:
app: mi-aplicacion

template:
metadata:
labels:
app: mi-aplicacion

    spec:
      containers:
        - name: nginx
          image: nginx:latest
          ports:
            - containerPort: 80

Explicación:

- apiVersion: especifica la versión de la API de Kubernetes.
- kind: indica que se creará un Deployment.
- metadata: contiene el nombre del recurso.
- replicas: establece tres instancias deseadas.
- selector: identifica los Pods administrados.
- template: define cómo deben crearse los Pods.
- containers: especifica los contenedores.
- image: indica la imagen que se utilizará.
  Para aplicar el archivo:
  kubectl apply -f deployment.yaml

Para consultar los Pods:
kubectl get pods

Para consultar los Deployments:
kubectl get deployments

Escalamiento en Kubernetes
Si la aplicación necesita más instancias, se puede modificar la cantidad de réplicas.

Por ejemplo:
kubectl scale deployment mi-aplicacion --replicas=5

Kubernetes intentará mantener cinco Pods disponibles de acuerdo con la configuración y los recursos del clúster.
Recuperación automática
Kubernetes trabaja con un modelo de estado deseado.

Por ejemplo, si un Deployment establece que deben existir tres réplicas, el sistema intenta mantener esa cantidad.

Si un Pod desaparece, Kubernetes puede crear otro para recuperar el estado deseado.

Esto ayuda a mejorar la disponibilidad de las aplicaciones.
Diferencias entre Docker y Kubernetes
Aspecto Docker Kubernetes
Función principal Crear y ejecutar contenedores Orquestar contenedores
Imágenes Construye y utiliza imágenes Puede utilizar imágenes de registros
Escalamiento Puede administrarse manualmente o con otras herramientas Permite administrar réplicas
Recuperación Depende de la configuración y herramientas utilizadas Cuenta con controladores para mantener el estado deseado
Administración Adecuado para contenedores individuales y entornos pequeños Adecuado para aplicaciones distribuidas

Idea principal: Docker facilita la creación y ejecución de contenedores, mientras que Kubernetes administra aplicaciones formadas por múltiples contenedores y distribuidas en un clúster.

UNIDAD 3. DESARROLLO DE APLICACIONES CLOUD NATIVE
3.1. Introducción al desarrollo de aplicaciones Cloud Native
El desarrollo de aplicaciones Cloud Native consiste en aplicar prácticas y tecnologías que permitan construir software preparado para ejecutarse en infraestructuras cloud y entornos distribuidos.

No se trata solamente de escribir código y subirlo a un servidor. También implica considerar cómo se construye, configura, ejecuta, comunica, monitorea y actualiza la aplicación.
Principales aspectos del desarrollo Cloud Native

1. Diseño modular

La aplicación debe organizarse mediante componentes con responsabilidades claras.

Esto facilita el mantenimiento y permite realizar cambios sin afectar innecesariamente otras partes del sistema.

2. Independencia del entorno

La aplicación debe poder ejecutarse en diferentes entornos mediante configuraciones externas.

Por ejemplo, una API puede utilizar una base de datos de desarrollo o una de producción sin modificar el código fuente.

3. Automatización del proceso de construcción

Se deben utilizar herramientas para compilar, empaquetar, probar y desplegar aplicaciones.

4. Uso de contenedores

Los contenedores permiten empaquetar la aplicación y sus dependencias para ejecutar el mismo entorno en diferentes infraestructuras.

5. Comunicación mediante servicios

Las aplicaciones pueden comunicarse mediante APIs, protocolos HTTP, mensajería y eventos.

6. Observabilidad

Es necesario generar información que permita conocer el estado de la aplicación y detectar errores.
Ciclo de desarrollo de una aplicación Cloud Native

1. Desarrollo

Escribir el código fuente y organizar los componentes

2. Pruebas

Verificar el funcionamiento de la aplicación

3. Construcción

Generar el paquete o imagen ejecutable

4. Despliegue

Publicar la aplicación en la infraestructura cloud

5. Operación y monitoreo

Observar el comportamiento y detectar problemas

Tecnologías utilizadas
Tecnología Función
Java Lenguaje para desarrollar aplicaciones backend
Spring Boot Framework para desarrollar aplicaciones Java
Eclipse MicroProfile Especificaciones para aplicaciones Java orientadas a microservicios
Docker Empaquetar y ejecutar contenedores
Kubernetes Orquestar contenedores
Git Controlar versiones del código
PostgreSQL Administrar datos relacionales
APIs REST Permitir la comunicación entre aplicaciones

En esta etapa del sílabo se introduce el desarrollo de aplicaciones Cloud Native, los servidores embebidos y las aplicaciones RESTful. MicroProfile aparece después en el documento, por lo que no se desarrolla aquí.

3.2. Servidores embebidos (incrustados)
¿Qué es un servidor embebido?
Un servidor embebido es un servidor que se integra dentro de una aplicación y que puede iniciarse desde la propia aplicación, sin necesidad de instalar y configurar manualmente un servidor externo independiente.

En el desarrollo tradicional de aplicaciones Java, era habitual crear un archivo de aplicación y desplegarlo en un servidor de aplicaciones externo.

Con frameworks modernos, como Spring Boot, se puede incorporar un servidor web dentro de la propia aplicación.

Esto permite ejecutar la aplicación directamente desde un archivo JAR ejecutable.
Funcionamiento de un servidor embebido
El funcionamiento general es:

1. Se desarrolla una aplicación.
2. Se incorporan las dependencias del servidor embebido.
3. Se configura el puerto de ejecución.
4. Se construye el paquete ejecutable.
5. Se inicia la aplicación.
6. El servidor embebido comienza a escuchar solicitudes HTTP.

fedrianto.com

Ejemplo con Spring Boot
Spring Boot permite desarrollar aplicaciones Java que pueden ejecutarse con un servidor embebido, como Tomcat.

Ejemplo de una aplicación:
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            DemoApplication.class,
            args
        );
    }

}

La clase principal inicia la aplicación Spring Boot.

Cuando se incluye la dependencia web correspondiente, el servidor embebido se configura para atender solicitudes HTTP.
Configuración del puerto
El puerto puede configurarse en el archivo application.properties:
server.port=8080

Esto indica que el servidor web escuchará solicitudes en el puerto 8080.
Ejemplo de ejecución
Si se construye la aplicación como un JAR ejecutable, se puede iniciar mediante:
java -jar aplicacion.jar

El servidor embebido se inicia como parte del proceso de la aplicación.

Después se puede acceder a ella mediante:
http://localhost:8080

Servidores embebidos comunes en Java
Apache Tomcat

Es un servidor web y contenedor de servlets ampliamente utilizado en aplicaciones Java.

Jetty

Es un servidor web Java que puede integrarse en aplicaciones y utilizarse para atender solicitudes HTTP.

Undertow

Es un servidor web flexible que puede integrarse en aplicaciones Java.
Ventajas de los servidores embebidos

- Simplifican la ejecución de aplicaciones.
- Reducen la necesidad de configurar servidores externos.
- Facilitan la automatización del despliegue.
- Permiten distribuir aplicaciones como paquetes ejecutables.
- Facilitan el uso de contenedores.
- Mejoran la reproducibilidad del entorno de ejecución.
  Desventajas y consideraciones
- Se debe administrar correctamente la configuración del servidor.
- El uso de recursos depende de la aplicación y del servidor incorporado.
- Se deben aplicar actualizaciones de seguridad.
- No eliminan la necesidad de configurar redes, puertos y permisos.
- En determinados entornos empresariales puede seguir siendo conveniente utilizar servidores externos o plataformas administradas.
  Servidor externo frente a servidor embebido
  Característica Servidor externo Servidor embebido
  Instalación Se instala y administra por separado Se integra en la aplicación
  Despliegue Se publica la aplicación en el servidor Se ejecuta la aplicación con su servidor integrado
  Configuración Puede estar centralizada en el servidor Puede estar integrada en la configuración de la aplicación
  Ejecución Depende del servidor externo Se inicia junto con la aplicación
  Uso común Entornos tradicionales y determinados entornos empresariales Aplicaciones modernas y servicios independientes

Idea principal: un servidor embebido permite que una aplicación incorpore su propio servidor web, facilitando su ejecución, empaquetado y despliegue. Es especialmente útil cuando se construyen servicios independientes que posteriormente pueden ejecutarse dentro de contenedores.

3.3. Aplicaciones RESTful
¿Qué significa REST?
REST significa Representational State Transfer y es un estilo arquitectónico utilizado para diseñar sistemas distribuidos que se comunican mediante recursos y representaciones.

Fue descrito por Roy Fielding en su tesis doctoral.

REST no es un lenguaje de programación, una biblioteca ni un framework. Es un conjunto de restricciones arquitectónicas que orientan la construcción de servicios web.

Una aplicación RESTful es una aplicación que sigue los principios de REST en el diseño de sus interfaces.
¿Qué es una API?
API significa Application Programming Interface o interfaz de programación de aplicaciones.

Es un conjunto de reglas que permite que diferentes sistemas se comuniquen.

Por ejemplo, una aplicación frontend desarrollada con React puede comunicarse con un backend desarrollado con Java mediante una API.

El frontend envía una solicitud y el backend procesa la operación y devuelve una respuesta.

mailtarget.co

¿Qué es un recurso en REST?
Un recurso es cualquier elemento de información que puede identificarse y manipularse mediante una interfaz.

Ejemplos:

- Usuarios.
- Productos.
- Pedidos.
- Clientes.
- Categorías.
- Facturas.
  Cada recurso puede identificarse mediante una URI.

Por ejemplo:
/api/productos
/api/productos/10
/api/usuarios
/api/usuarios/5

En este ejemplo:

- /api/productos identifica la colección de productos.
- /api/productos/10 identifica un producto específico.
- /api/usuarios identifica la colección de usuarios.
- /api/usuarios/5 identifica un usuario específico.
  Protocolo HTTP
  Las aplicaciones RESTful utilizan frecuentemente HTTP para la comunicación entre clientes y servidores.

HTTP define métodos que permiten expresar el tipo de operación que se desea realizar.

Los métodos más utilizados son:
Método Operación Ejemplo
GET Consultar información Obtener una lista de productos
POST Crear un recurso Registrar un producto
PUT Reemplazar o actualizar un recurso Actualizar los datos de un producto
PATCH Modificar parcialmente un recurso Cambiar el precio de un producto
DELETE Eliminar un recurso Eliminar un producto

Ejemplo de operaciones REST
Imaginemos una API para administrar productos de una tienda.

El recurso principal será:
/api/productos

Las operaciones podrían ser:

1. Consultar todos los productos
   GET /api/productos

Respuesta:
[
{
"id": 1,
"nombre": "Teclado",
"precio": 25.50
},
{
"id": 2,
"nombre": "Mouse",
"precio": 12.00
}
]

2. Consultar un producto específico
   GET /api/productos/1

Respuesta:
{
"id": 1,
"nombre": "Teclado",
"precio": 25.50
}

3. Crear un producto
   POST /api/productos

Cuerpo de la solicitud:
{
"nombre": "Monitor",
"precio": 150.00
}

4. Actualizar un producto
   PUT /api/productos/1

Cuerpo de la solicitud:
{
"nombre": "Teclado mecánico",
"precio": 45.00
}

5. Actualizar parcialmente un producto
   PATCH /api/productos/1

Cuerpo:
{
"precio": 40.00
}

6. Eliminar un producto
   DELETE /api/productos/1

El servidor procesa la solicitud y elimina el recurso si la operación está permitida.
Principios y restricciones de REST
REST se basa en seis restricciones arquitectónicas.

1. Client-Server (Cliente-servidor)

La arquitectura separa las responsabilidades del cliente y del servidor.

El cliente se encarga de la interfaz y de realizar solicitudes. El servidor procesa las operaciones y administra los recursos.

Ejemplo:

- React: frontend.
- Spring Boot: backend.
- PostgreSQL: base de datos.
  Esta separación permite que frontend y backend evolucionen de manera independiente, siempre que mantengan un contrato de comunicación compatible.

2. Stateless (Sin estado)

Cada solicitud debe contener la información necesaria para que el servidor pueda procesarla.

El servidor no debe depender del contexto de solicitudes anteriores almacenado únicamente en su memoria para interpretar la solicitud actual.

Por ejemplo, si un usuario necesita consultar sus pedidos, la solicitud debe incluir el mecanismo de autenticación correspondiente.

Esto facilita distribuir las solicitudes entre diferentes instancias del servicio.

3. Cacheable (Almacenamiento en caché)

Las respuestas deben indicar si pueden almacenarse temporalmente en caché.

Esto permite reducir solicitudes repetidas y mejorar el rendimiento.

Por ejemplo, el catálogo público de productos puede almacenarse en caché durante un período determinado si sus datos no cambian constantemente.

4. Uniform Interface (Interfaz uniforme)

Los componentes deben comunicarse mediante una interfaz uniforme.

Esto facilita que los clientes utilicen los recursos sin necesitar conocer los detalles internos del servidor.

En una API REST, esta idea se refleja en:

- Identificación de recursos mediante URI.
- Manipulación de recursos mediante representaciones.
- Mensajes autodescriptivos.
- Uso de hipermedia como parte del estado de la aplicación (HATEOAS).

5. Layered System (Sistema por capas)

La arquitectura puede estar organizada en diferentes capas.

Por ejemplo:

- Cliente.
- API Gateway.
- Servidor de aplicaciones.
- Servicios internos.
- Base de datos.
  El cliente no necesita conocer todos los componentes internos para realizar una solicitud.

6. Code on Demand (Código bajo demanda)

Es una restricción opcional que permite que el servidor envíe código ejecutable al cliente.

Por ejemplo, podría enviar JavaScript para ampliar temporalmente las funcionalidades de un cliente web.
Formato de intercambio de información: JSON
Las APIs REST suelen utilizar JSON para intercambiar información.

JSON significa JavaScript Object Notation y es un formato de texto ligero que permite representar objetos y estructuras de datos.

Ejemplo:
{
"id": 1,
"nombre": "Laptop",
"precio": 850.00,
"disponible": true
}

Ventajas de JSON:

- Es fácil de leer.
- Es ligero.
- Puede utilizarse en diferentes lenguajes.
- Es compatible con JavaScript.
- Facilita la comunicación entre frontend y backend.
  También se pueden utilizar otros formatos, como XML, aunque JSON es muy habitual en las APIs web modernas.
  Códigos de estado HTTP
  El servidor utiliza códigos de estado para indicar el resultado de una solicitud.
  Código Significado Ejemplo
  200 OK Solicitud procesada correctamente Consulta exitosa
  201 Created Recurso creado Producto registrado
  204 No Content Operación exitosa sin contenido de respuesta Eliminación exitosa
  400 Bad Request Solicitud incorrecta Datos inválidos
  401 Unauthorized No se ha proporcionado autenticación válida Token ausente o inválido
  403 Forbidden Acceso no permitido Usuario sin permisos
  404 Not Found Recurso no encontrado Producto inexistente
  409 Conflict Conflicto con el estado del recurso Registro duplicado
  500 Internal Server Error Error interno del servidor Fallo inesperado

Es importante diferenciar:

- 401: el cliente no está autenticado correctamente.
- 403: el cliente no tiene autorización para realizar la operación.
  Arquitectura de una API REST
  Una API REST puede organizarse mediante diferentes componentes:

medium.com

Controller

Recibe las solicitudes HTTP, interpreta los parámetros y coordina la operación.

Service

Contiene la lógica de negocio.

Repository

Se encarga de acceder a la base de datos.

Model o Entity

Representa los datos que maneja la aplicación.

Esta organización permite separar las responsabilidades y mantener el código más ordenado.
Ejemplo de API REST con Spring Boot
Una aplicación puede implementar un endpoint para consultar productos.
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @GetMapping
    public List<String> listarProductos() {
        return List.of(
            "Teclado",
            "Mouse",
            "Monitor"
        );
    }

    @GetMapping("/{id}")
    public String obtenerProducto(
        @PathVariable Long id
    ) {
        return "Producto con ID: " + id;
    }

}

Explicación:

- @RestController: indica que la clase administra solicitudes web y devuelve datos como respuesta.
- @RequestMapping: establece la ruta base.
- @GetMapping: define una operación HTTP GET.
- @PathVariable: obtiene un valor incluido en la URL.
- listarProductos(): devuelve una lista de productos.
- obtenerProducto(): devuelve información asociada al identificador recibido.
  Por ejemplo, al realizar:
  GET http://localhost:8080/api/productos

Se obtiene:
[
"Teclado",
"Mouse",
"Monitor"
]

Y al realizar:
GET http://localhost:8080/api/productos/10

Se obtiene:
Producto con ID: 10

Este ejemplo es introductorio: una API de producción debería utilizar entidades o DTO, servicios, validaciones, manejo de errores y persistencia cuando corresponda.
Diferencia entre REST y RESTful
REST es el estilo arquitectónico que establece las restricciones.

RESTful es el término utilizado para describir una API o aplicación que sigue adecuadamente ese estilo.

No toda API HTTP es necesariamente RESTful. Una API puede utilizar HTTP y JSON, pero no respetar las restricciones de REST.
Ventajas de las aplicaciones RESTful

- Separan el cliente del servidor.
- Facilitan la integración entre diferentes tecnologías.
- Utilizan estándares ampliamente conocidos.
- Permiten desarrollar aplicaciones web y móviles.
- Facilitan el acceso a recursos.
- Pueden escalarse horizontalmente.
- Permiten reutilizar servicios desde diferentes clientes.
  Desventajas y desafíos
- Dependen de la comunicación mediante red.
- Pueden presentar latencia.
- Requieren controles de autenticación y autorización.
- Deben validar correctamente las solicitudes.
- Es necesario diseñar adecuadamente las rutas y los recursos.
- Los cambios en los contratos pueden afectar a los clientes.
- Se deben controlar errores y solicitudes repetidas.
  Seguridad en las APIs REST
  Una API REST debe proteger los recursos y controlar quién puede acceder a ellos.

Entre las prácticas importantes están:

HTTPS: permite proteger la comunicación mediante cifrado.

Autenticación: permite comprobar la identidad del usuario o cliente.

Autorización: permite determinar qué operaciones puede realizar un usuario.

Validación: verifica que los datos recibidos sean correctos.

Control de acceso: limita las operaciones según los permisos.

Protección de credenciales: evita almacenar contraseñas y secretos directamente en el código fuente.

Idea principal: REST permite diseñar interfaces de comunicación basadas en recursos y operaciones HTTP. Las aplicaciones RESTful facilitan la integración entre sistemas y constituyen una base importante para la comunicación entre microservicios.

El libro Cloud Native Java incluye el desarrollo de servicios web y RESTful con Spring, mientras que Spring Microservices in Action aborda el desarrollo de microservicios con Spring Boot y su comunicación mediante servicios web.
Cloud Native Java [Book]+2

Relación entre los temas estudiados
Los contenidos de las tres unidades están relacionados y forman una secuencia de aprendizaje:
Unidad 1. Aplicaciones Cloud Native

Comprender qué es la nube, cuáles son sus características y cómo se organizan las aplicaciones.

Resultado: conocer los fundamentos y las arquitecturas Cloud Native.

Unidad 2. Patrones de diseño y tecnologías

Aplicar principios de desarrollo, empaquetar aplicaciones con Docker y administrar contenedores con Kubernetes.

Resultado: conocer las herramientas y prácticas para ejecutar aplicaciones en entornos cloud.

Unidad 3. Desarrollo de aplicaciones Cloud Native

Comprender el desarrollo de aplicaciones, utilizar servidores embebidos y construir APIs RESTful.

Resultado: desarrollar servicios que puedan comunicarse con otros sistemas y ejecutarse en entornos cloud.

Bibliografía del sílabo
Estas son las referencias que aparecen en el documento original. Las mantengo identificadas como bibliografía básica y complementaria. Presentacion-silabo.pdf

Bibliografía básica

1. Long, Josh y Kenny Bastani. Cloud Native. O’Reilly, 2017. El catálogo editorial consultado identifica la obra como Cloud Native Java, de los mismos autores.
   Cloud Native Java [Book]+1
2. Saavedra, Cesar et al. Hands-On Enterprise Java Microservices with Eclipse MicroProfile. Packt, 2019.
3. Carnell, John. Spring Microservices in Action. Manning, 2017. La editorial describe el desarrollo de microservicios con Java y Spring, incluyendo configuración, enrutamiento y resiliencia.
   John Carnell+1
4. Finnigan, Ken. Enterprise Java Microservices. Manning, 2019.
5. Davis, Cornelia. Cloud Native Patterns. Manning, 2019. La obra trata patrones para aplicaciones adaptables, configuración, descubrimiento de servicios y resiliencia.
   Cornelia Davis+1
   Bibliografía complementaria
6. Walls, Craig. Spring in Action, Fifth Edition. Manning, 2019.
7. Cosmina, Luliana et al. Pro Spring 5. Apress, 2017.
8. Beernink, Jan y Arjan Tijms. Pro CDI 2 in Java EE 8. Apress, 2019.
   Nota: he conservado los nombres y títulos tal como aparecen en el sílabo. Conviene verificar los datos editoriales de las referencias antes de incorporarlas a un trabajo académico formal.

Resumen de conceptos fundamentales para estudiar
Concepto Qué debes recordar
Cloud Native Desarrollo y operación de aplicaciones preparadas para aprovechar la nube.
Cloud Computing Modelo de acceso a recursos informáticos mediante una red.
IaaS Infraestructura como servicio.
PaaS Plataforma como servicio.
SaaS Software como servicio.
Escalabilidad vertical Aumentar los recursos de una máquina.
Escalabilidad horizontal Agregar más instancias de una aplicación.
Resiliencia Capacidad de recuperarse o continuar funcionando ante fallos.
Contenedor Entorno aislado que ejecuta una aplicación y sus dependencias.
Serverless Modelo de ejecución en el que el proveedor administra la infraestructura.
Monolito Aplicación organizada como una unidad principal de despliegue.
Microservicios Servicios independientes con responsabilidades específicas.
Twelve-Factor App Doce principios para desarrollar aplicaciones modernas y portables.
Docker Plataforma para construir y ejecutar contenedores.
Imagen Docker Plantilla utilizada para crear contenedores.
Kubernetes Plataforma para orquestar contenedores.
Pod Unidad mínima de ejecución de Kubernetes.
Servidor embebido Servidor integrado dentro de una aplicación.
REST Estilo arquitectónico para sistemas distribuidos.
API RESTful Interfaz que sigue las restricciones de REST.
JSON Formato utilizado para intercambiar información.
HTTP Protocolo utilizado para la comunicación web.

Conclusión general: una aplicación Cloud Native se diseña para funcionar en infraestructuras dinámicas y distribuidas. Para lograrlo se utilizan principios como Twelve-Factor App, tecnologías como Docker y Kubernetes, servidores embebidos y mecanismos de comunicación como las APIs RESTful. Todos estos elementos permiten construir aplicaciones más adaptables, escalables y fáciles de desplegar y mantener.

Este desarrollo cubre los temas del sílabo desde Aplicaciones Cloud Native hasta Aplicaciones RESTful, incluyendo los servidores embebidos, y se detiene antes de MicroProfile: introducción, que es el siguiente tema indicado en el documento.
