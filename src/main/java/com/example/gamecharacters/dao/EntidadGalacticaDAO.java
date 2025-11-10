package com.example.gamecharacters.dao;

import com.example.gamecharacters.model.EntidadGalactica;
import com.example.gamecharacters.util.ConexionSQLite;

import java.sql.*;
import java.util.*;

//vamos a desmenuzar esto, el DATA ACCESS OBJECT (DAO) NOS PERMITE ACCEDER A LOS DATOS DE NUESTRO OBJETO, SE ENCARGA DE HABLAR CON LA BBDD
//ES AQUI DONDE SE IMPLEMENTA EL CRUD
public class EntidadGalacticaDAO {

    /**
     * CREATE - Insertar nueva entidad
     */
    public void insertar(EntidadGalactica entidad) throws SQLException {//insertamos un nuevo personaje o entidad a la BBDD
        String sql = "INSERT INTO entidades(nombre, especie, rol, nivel_peligro, energia_vital) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getEspecie());
            ps.setString(3, entidad.getRol());
            ps.setInt(4, entidad.getNivelPeligro());
            ps.setInt(5, entidad.getEnergiaVital());
            ps.executeUpdate();
            System.out.println("🚀 Entidad registrada: " + entidad.getNombre());
        }
    }

    /**
     * READ - Listar todas las entidades
     */
    public List<EntidadGalactica> listar() throws SQLException {//LISTAMOS LAS ENTIDADES CON UN ARRAYLIST
        List<EntidadGalactica> lista = new ArrayList<>();
        String sql = "SELECT * FROM entidades";
        try (Connection conn = ConexionSQLite.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                EntidadGalactica entidad = new EntidadGalactica(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("especie"),
                    rs.getString("rol"),
                    rs.getInt("nivel_peligro"),
                    rs.getInt("energia_vital")
                );
                lista.add(entidad);
            }
        }
        return lista;
    }

    /**
     * UPDATE - Actualizar nivel de peligro y energía
     */
    public void actualizar(EntidadGalactica entidad) throws SQLException {//ACTUALIZAMOS EL NIVEL DE PELIGRO Y ENERGIA DE UN PERSONAJE O ENTIDAD
        String sql = "UPDATE entidades SET nivel_peligro = ?, energia_vital = ? WHERE id = ?";
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidad.getNivelPeligro());
            ps.setInt(2, entidad.getEnergiaVital());
            ps.setInt(3, entidad.getId());
            ps.executeUpdate();
            System.out.println("🔧 Entidad actualizada: " + entidad.getNombre());
        }
    }

    /**
     * DELETE - Eliminar una entidad por ID
     */
    public void eliminar(int id) throws SQLException {//BORRAMOS UNA ENTIDAD POR SU ID CON EL ID QUE LE PASEMOS POR PARAMETRO
        String sql = "DELETE FROM entidades WHERE id = ?";
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("💥 Entidad eliminada (ID: " + id + ")");
        }
    }
}