package com.example.gamecharacters.app;

package edu.dam.gamecharacters.app;

import edu.dam.gamecharacters.dao.EntidadGalacticaDAO;
import edu.dam.gamecharacters.model.EntidadGalactica;
import edu.dam.gamecharacters.util.ConexionSQLite;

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
