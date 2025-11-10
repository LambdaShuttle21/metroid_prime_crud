package com.example.gamecharacters.app;

import com.example.gamecharacters.dao.EntidadGalacticaDAO;
import com.example.gamecharacters.model.EntidadGalactica;
import com.example.gamecharacters.util.ConexionSQLite;

/*
git init
Esto inicializa Git en tu proyecto. Es como activar el escáner de Samus: ahora tu carpeta entiende qué es un repositorio.

✅ git add .
Le dice a Git: “Quiero incluir todos los archivos en el próximo guardado (commit)”.

✅ git commit -m "mensaje"
Esto guarda un punto de control en tu proyecto. Es como un “save point” en el juego. Sí, este paso es necesario antes de subir a GitHub.

🚫 ¿Y el git clone?
Ese comando NO lo necesitas ahora. git clone se usa cuando querés descargar un proyecto de GitHub, no subir uno.

 * remote add origin: le decís a Git dónde está tu repositorio en GitHub

branch -M main: asegurás que tu rama principal se llame main

push -u origin main: subís tu proyecto a GitHub por primera vez

COMO SE SI SE SUBIO A GITHUB?

git remote add origin ... → conecta tu carpeta local con el repositorio en GitHub (el link del repo al final)

git branch -M main → asegura que tu rama principal se llama main

git push -u origin main → sube tu proyecto por primera vez

✅ ¿Cómo saber si funcionó?
Después de ejecutar el último comando (push), entrá a tu repositorio en GitHub y deberías ver todos tus archivos: src/, pom.xml, App.java, etc.
*/
public class App {
    public static void main(String[] args) {
        try {
            // Inicializa la DB (como el "first run" del juego)
            ConexionSQLite.inicializar();

            EntidadGalacticaDAO dao = new EntidadGalacticaDAO();

            System.out.println("\n🎮 === REGISTRANDO ENTIDADES GALÁCTICAS === 🎮");
            dao.insertar(new EntidadGalactica("Samus Aran", "Humana", "Cazarrecompensas", 8, 300));
            dao.insertar(new EntidadGalactica("Ridley", "Dragón espacial", "Enemigo", 10, 500));
            dao.insertar(new EntidadGalactica("Dark Samus", "Metroid", "Enemigo", 9, 400));
            dao.insertar(new EntidadGalactica("Sylux", "Desconocida", "Cazarrecompensas", 7, 280));
            dao.insertar(new EntidadGalactica("Spire", "Diamontiano", "Cazarrecompensas", 6, 250));
            dao.insertar(new EntidadGalactica("Noxus", "Vho", "Cazarrecompensas", 6, 240));
            dao.insertar(new EntidadGalactica("Kanden", "Mutante humanoide", "Cazarrecompensas", 5, 230));
            dao.insertar(new EntidadGalactica("Trace", "Kriken", "Cazarrecompensas", 8, 270));
            dao.insertar(new EntidadGalactica("Weavel", "Cyborg Pirata Espacial", "Cazarrecompensas", 7, 260));


            System.out.println("\n📜 === LISTA DE ENTIDADES === 📜");
            dao.listar().forEach(System.out::println);

            System.out.println("\n⬆️ === ACTUALIZANDO ENTIDAD === ⬆️");
            // Samus sube su nivel de peligro y energía
            EntidadGalactica samus = new EntidadGalactica(1, "Samus Aran", "Humana", "Cazarrecompensas", 9, 350);
            dao.actualizar(samus);

            System.out.println("\n💥 === ELIMINANDO ENTIDAD === 💥");
            dao.eliminar(2); // Adiós Ridley :(

            System.out.println("\n📜 === LISTA FINAL === 📜");
            dao.listar().forEach(System.out::println);

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
