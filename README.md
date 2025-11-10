# Metroid Prime CRUD 🚀

Proyecto Java con Maven que gestiona entidades galácticas del universo Metroid Prime usando SQLite y JDBC.

## 🧠 ¿Qué hace este proyecto?

Este sistema permite crear, listar, actualizar y eliminar personajes del universo Metroid Prime, incluyendo Samus Aran, Dark Samus y los cazarrecompensas de *Metroid Prime Hunters*. La base de datos se genera automáticamente al iniciar el programa.

## 🛠️ Tecnologías usadas

- Java 17
- Maven
- SQLite
- JDBC

## 📦 Estructura del proyecto

src/ ├── main/ │ ├── java/ │ │ ├── com.example.gamecharacters.app/ # Clase principal (App.java) │ │ ├── com.example.gamecharacters.dao/ # DAO para EntidadGalactica │ │ ├── com.example.gamecharacters.model/ # Modelo EntidadGalactica │ │ └── com.example.gamecharacters.util/ # Conexión SQLite │ └── resources/ │ └── metroid.db # Base de datos SQLite


## ▶️ Cómo ejecutar

Desde la raíz del proyecto, ejecutá:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.gamecharacters.app.App"

👾 Personajes incluidos
Samus Aran

Dark Samus

Sylux

Spire

Noxus

Kanden

Trace

Weavel

📜 Licencia
Este proyecto es educativo y sin fines comerciales. Inspirado en la saga Metroid Prime de Nintendo.




