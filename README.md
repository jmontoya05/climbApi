# 🧗‍♂️ Risk Climbing Assistant (Backend – climbApi)

## 📘 Descripción general

**Risk Climbing Assistant** es una aplicación diseñada para ayudar a excursionistas a determinar el conjunto óptimo de elementos necesarios para escalar un risco, considerando el equilibrio entre **peso total** y **aporte calórico mínimo requerido**.

El módulo **climbApi** corresponde al **backend del sistema**, implementado en **Java (Spring Boot)**, responsable de procesar los cálculos, administrar los elementos disponibles, y almacenar el historial de resultados generados por los usuarios.

Este servicio se encuentra actualmente **desplegado en AWS Elastic Beanstalk**, accesible públicamente.

📘 **Documentación:** [Swagger](https://climb-api.us-east-1.elasticbeanstalk.com/api/v1/swagger-ui/index.html)  
🌐 **Frontend:** [ClimbWeb](https://main.d3i26gmbkj24mk.amplifyapp.com/)    
🔗 **Repositorio frontend:** [GitHub](https://github.com/jmontoya05/climbWeb)  

---

## ⚙️ Arquitectura y diseño

El backend está construido siguiendo una **arquitectura por capas (Layered Architecture)**, que permite una clara separación de responsabilidades, facilitando la **mantenibilidad, extensibilidad y testeo** del sistema.

### Capas principales:

- **Controller Layer**  
  Gestiona las solicitudes HTTP (REST API) y expone los endpoints del servicio.

- **Service Layer**  
  Contiene la lógica de negocio, incluyendo el algoritmo de selección óptima de elementos basado en restricciones de peso y calorías.

- **Repository Layer**  
  Gestiona la persistencia de datos utilizando **Spring Data JPA**.

- **Model Layer**  
  Define las entidades principales del sistema (`Item` y `CalculationRecord`).

---

## 🧩 Interoperabilidad

El servicio está desarrollado con **Spring Boot**, que permite exponer los recursos a través de una **API RESTful**.  
Gracias al uso de JSON como formato estándar de intercambio de datos, la API es **totalmente interoperable**, pudiendo ser consumida desde:

- Aplicaciones frontend (React, Angular, Vue, etc.)
- Clientes móviles (Android, iOS)
- Otros servicios backend (por ejemplo, microservicios adicionales)

La interoperabilidad se garantiza mediante:
- Esquemas de datos consistentes y autodescriptivos.
- Documentación automática mediante **Swagger / OpenAPI 3.0**.
- Soporte completo para operaciones CRUD y consultas personalizadas.

---

## 🧠 Multiplataforma

El backend puede ejecutarse en **cualquier sistema operativo** que soporte **Java 17+**, incluyendo:

- 🪟 Windows  
- 🐧 Linux  
- 🍎 macOS  

Esto se logra gracias a que Spring Boot empaqueta la aplicación como un **.jar ejecutable independiente**, eliminando dependencias específicas del entorno.

---

## 🧰 Tecnologías utilizadas

| Tecnología | Descripción |
|-------------|-------------|
| **Java 17** | Lenguaje principal del proyecto. |
| **Spring Boot 3** | Framework para creación de aplicaciones Java basadas en microservicios. |
| **Spring Web** | Módulo utilizado para la creación de endpoints REST. |
| **Spring Data JPA** | Abstracción para el acceso y persistencia de datos. |
| **H2 Database** | Base de datos embebida que permite persistir datos en un archivo local sin requerir servidor externo. |
| **Swagger (springdoc-openapi)** | Generación automática de documentación interactiva. |
| **Gradle** | Sistema de construcción utilizado para compilar, testear y empaquetar el proyecto. |
| **AWS Elastic Beanstalk** | Entorno de despliegue en la nube, ofreciendo acceso público y escalabilidad. |

---

## 💾 Persistencia

El sistema utiliza **H2 Database** con configuración en **modo archivo**, lo que permite mantener la información entre ejecuciones sin requerir una base de datos externa.

H2 es una **base de datos relacional ligera**, ideal para entornos de desarrollo o pruebas, que ofrece:
- Persistencia local en disco.
- Bajo consumo de recursos.
- Compatibilidad con SQL estándar y JPA/Hibernate.

### Entidades persistidas:
- **Item**: Representa un elemento utilizable por los excursionistas (peso, calorías, nombre).  
- **CalculationRecord**: Guarda el resultado de cada cálculo exitoso (peso total, calorías totales, fecha, y elementos seleccionados).

---

## 🚀 Endpoints principales

**Base path:** `https://climb-api.us-east-1.elasticbeanstalk.com/api/v1`

| Método | Endpoint | Descripción |
|---------|-----------|-------------|
| `GET` | `/items` | Obtiene todos los elementos almacenados. |
| `POST` | `/items` | Agrega un nuevo elemento. |
| `DELETE` | `/items/{id}` | Elimina un elemento por ID. |
| `POST` | `/calculate` | Calcula el conjunto óptimo de elementos basado en los criterios de peso y calorías. |
| `GET` | `/history` | Devuelve el historial de cálculos realizados exitosamente. |

📘 Todos los endpoints están documentados y disponibles en [Swagger UI.](https://climb-api.us-east-1.elasticbeanstalk.com/api/v1/swagger-ui/index.html)  

---

## 🔧 Mantenibilidad

El sistema es **fácil de mantener** gracias a:
- Código modular y organizado por capas.
- Dependencias gestionadas con Gradle.
- Control de versiones mediante **GitHub**.
- Separación de responsabilidades clara (controladores, servicios, repositorios y modelos).

El uso de Spring Boot facilita la actualización de versiones y librerías, así como la integración de nuevos módulos o funcionalidades.

---

## 📈 Escalabilidad

El diseño actual permite escalar la aplicación en varias direcciones:

### Escalabilidad vertical
La instancia EC2 puede ampliarse con más recursos (RAM, CPU) sin afectar el código.

### Escalabilidad horizontal
El backend puede desplegarse en múltiples instancias detrás de un **balanceador de carga (AWS ELB)**, compartiendo una base de datos centralizada (MySQL, PostgreSQL, etc.).

### Persistencia escalable
Gracias al uso de **Spring Data JPA**, es posible cambiar de H2 a cualquier otra base de datos SQL con mínima configuración, por ejemplo:
- **MySQL**
- **PostgreSQL**
- **Amazon RDS**

---

## 💡 Mejoras futuras

- 🔒 Implementar autenticación (JWT / OAuth2).  
- 🧱 Migrar a arquitectura **hexagonal o limpia** para soportar mayor crecimiento.  
- ☁️ Migrar la persistencia a **MySQL o PostgreSQL** alojado en **AWS RDS**.  
- 🔄 Configurar **Nginx como reverse proxy** para manejo de HTTPS y caching.  
- 📊 Integrar métricas y monitoreo con **Spring Actuator** o **AWS CloudWatch**.

---

## 🧾 Control de versiones

El proyecto utiliza **Git y GitHub** para control de versiones, permitiendo rastrear cambios, gestionar ramas y mantener un historial de desarrollo claro y colaborativo.

---

## 👤 Autor

**Santiago Montoya**  
Desarrollador y autor del proyecto **Risk Climbing Assistant** – Backend (*climbApi*).

---

## 🔗 Enlaces relacionados

📘 **Documentación:** [Swagger](https://climb-api.us-east-1.elasticbeanstalk.com/api/v1/swagger-ui/index.html)
🌐 **Frontend:** [ClimbWeb](https://main.d3i26gmbkj24mk.amplifyapp.com/)  
🔗 **Repositorio frontend:** [GitHub](https://github.com/jmontoya05/climbWeb)
