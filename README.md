# webapp-formFC

Aplicación web de registro de usuarios construida con **Java puro y Jakarta EE**, sin frameworks. Formulario con validación del lado del servidor y persistencia en MySQL con relaciones uno a muchos.

**Stack:** Java 21 · Jakarta EE 11 · Servlets · JSP · JDBC · MySQL 8 · Apache Tomcat 11 · Maven

---

## Qué hace

1. Muestra un formulario de registro (usuario, email, país, lenguajes, roles, idioma)
2. Valida los datos **en el servidor**, no solo en el navegador
3. Si hay errores, vuelve al formulario y los lista
4. Si está todo bien, guarda en MySQL y muestra una página de resultado

El formulario acepta selección múltiple (lenguajes, roles), lo que se traduce en
relaciones uno a muchos en la base.

---

## Arquitectura

```
index.jsp          formulario (vista)
     │  POST /registro
     ▼
FormServlet        validación + persistencia + respuesta
     │
     ▼
ConexionBd         provee la conexión JDBC
     │
     ▼
MySQL (cursojava)
```

| Archivo | Rol |
|---|---|
| `index.jsp` | El formulario. Recibe los errores por `request` cuando la validación falla |
| `FormServlet.java` | Servlet mapeado a `/registro`. Valida, persiste y responde |
| `ConexionBd.java` | Entrega la conexión a MySQL. Credenciales por variable de entorno |

La validación usa una lista de errores: si queda vacía, se persiste; si no,
se hace `forward` al JSP con los mensajes.

Las inserciones usan `PreparedStatement` con parámetros (`?`), así que las
consultas son inmunes a inyección SQL.

---

## Modelo de datos

Base: **`cursojava`**

```sql
CREATE TABLE clientes (
  idCliente INT AUTO_INCREMENT PRIMARY KEY,
  username  VARCHAR(100) NOT NULL,
  password  VARCHAR(100) NOT NULL,
  email     VARCHAR(100) NOT NULL,
  pais      VARCHAR(100)
);

CREATE TABLE relacionClienteLenguajes (
  idLenguaje INT AUTO_INCREMENT PRIMARY KEY,
  idCliente  INT,
  lenguajeDeProgramacion VARCHAR(100) NOT NULL,
  FOREIGN KEY (idCliente) REFERENCES clientes(idCliente)
);

CREATE TABLE relacionClienteRoles (
  idRol     INT AUTO_INCREMENT PRIMARY KEY,
  idCliente INT,
  rol       VARCHAR(100) NOT NULL,
  FOREIGN KEY (idCliente) REFERENCES clientes(idCliente)
);

CREATE TABLE relacionClienteIdioma (
  idIdioma  INT AUTO_INCREMENT PRIMARY KEY,
  idCliente INT,
  idioma    VARCHAR(100) NOT NULL,
  FOREIGN KEY (idCliente) REFERENCES clientes(idCliente)
);
```

Un cliente puede tener varios lenguajes y varios roles, por eso van en tablas
aparte con clave foránea en vez de en columnas de `clientes`.

---

## Requisitos

- **JDK 21**
- **Apache Tomcat 11.0.8** — descargar de [tomcat.apache.org](https://tomcat.apache.org/download-11.cgi)
- **MySQL 8** con la base `cursojava` creada
- **Maven** (o el que trae el IDE)

---

## Cómo levantarlo

**1. Crear la base y las tablas**

```bash
mysql -u root -p -e "CREATE DATABASE cursojava;"
mysql -u root -p cursojava < schema.sql
```

**2. Configurar el usuario manager de Tomcat**

En `<tomcat>/conf/tomcat-users.xml`:

```xml
<role rolename="manager-script"/>
<user username="TU_USUARIO" password="TU_CLAVE" roles="manager-script"/>
```

Y las mismas credenciales en el `settings.xml` de Maven, bajo el server
`TomcatServer` que referencia el `pom.xml`.

**3. Arrancar Tomcat**

```bash
cd <tomcat>/bin
startup.bat        # Windows
./startup.sh       # Linux / macOS
```

**4. Desplegar**

```bash
mvn tomcat7:redeploy
```

La aplicación queda en **http://localhost:8080/webapp-formFC/**

Para frenar Tomcat: `shutdown.bat` en esa misma carpeta.

---

## Configuración

Las credenciales de base de datos **no están escritas en el código**. Se leen
de variables de entorno, con un valor por defecto para desarrollo local:

| Variable | Por defecto |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/cursojava?useSSL=false&serverTimezone=UTC` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | `root` |

Para usar otras:

```bash
# Windows (cmd)
set DB_USER=mi_usuario
set DB_PASSWORD=mi_clave

# Linux / macOS
export DB_USER=mi_usuario
export DB_PASSWORD=mi_clave
```

---

## Notas

- El plugin de despliegue es `tomcat7-maven-plugin`, que pese al nombre funciona
  contra Tomcat 11: solo habla el protocolo del *manager*, que no cambió.
- El proyecto usa **Jakarta EE 11** (`jakarta.servlet`), por lo que requiere
  Tomcat 10 o superior. Las versiones 7, 8 y 9 usan `javax.servlet` y no sirven.
- El SQL vive dentro del servlet. Es intencional para el ejercicio; el paso
  siguiente natural sería extraerlo a una capa DAO o de repositorio.
