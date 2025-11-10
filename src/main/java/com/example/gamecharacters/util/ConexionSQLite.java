package com.example.gamecharacters.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionSQLite {
    private static final String URL = "jdbc:sqlite:src/main/resources/game.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Crea la base de datos y las tablas si no existen.
     * Es como el "first run" de un juego.
     */
    public static void inicializar() {
        String sqlPersonajes = """
            CREATE TABLE IF NOT EXISTS personajes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                clase TEXT NOT NULL,
                nivel INTEGER DEFAULT 1,
                puntos_vida INTEGER DEFAULT 100
            );
            """;

        String sqlEntidades = """
    CREATE TABLE IF NOT EXISTS entidades (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        nombre TEXT NOT NULL,
        especie TEXT,
        rol TEXT,
        nivel_peligro INTEGER,
        energia_vital INTEGER
    );
    """;


        try (Connection conn = conectar();
             Statement st = conn.createStatement()) {
            st.execute(sqlPersonajes);
            st.execute(sqlEntidades);
            System.out.println(" Base de datos lista. ¡Empecemos la aventura!");
        } catch (SQLException e) {
            System.err.println(" Error al inicializar: " + e.getMessage());
        }
    }
}
