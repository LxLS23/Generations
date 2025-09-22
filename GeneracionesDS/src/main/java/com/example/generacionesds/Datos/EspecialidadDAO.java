package com.example.generacionesds.Datos;

import com.example.generacionesds.Modelo.Especialidad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EspecialidadDAO {

    public List<Especialidad> obtenerEspecialidadesPorCarrera(int idCarrera) throws SQLException {
        List<Especialidad> especialidades = new ArrayList<>();
        String sql = "SELECT e.*, c.nombre as nombre_carrera FROM especialidad e " +
                "JOIN carrera c ON e.id_carrera = c.id_carrera " +
                "WHERE e.id_carrera = ? ORDER BY e.nombre";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCarrera);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Especialidad esp = new Especialidad(
                            rs.getInt("id_especialidad"),
                            rs.getString("nombre"),
                            rs.getInt("id_carrera")
                    );
                    esp.setNombreCarrera(rs.getString("nombre_carrera"));
                    especialidades.add(esp);
                }
            }
        }
        return especialidades;
    }

    public List<Especialidad> obtenerEspecialidadesPorGeneracion(int idGeneracion) throws SQLException {
        List<Especialidad> especialidades = new ArrayList<>();
        String sql = "SELECT e.*, c.nombre as nombre_carrera FROM especialidad e " +
                "JOIN carrera c ON e.id_carrera = c.id_carrera " +
                "JOIN generacion_especialidad ge ON e.id_especialidad = ge.id_especialidad " +
                "WHERE ge.id_generacion = ? ORDER BY c.nombre, e.nombre";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idGeneracion);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Especialidad esp = new Especialidad(
                            rs.getInt("id_especialidad"),
                            rs.getString("nombre"),
                            rs.getInt("id_carrera")
                    );
                    esp.setNombreCarrera(rs.getString("nombre_carrera"));
                    especialidades.add(esp);
                }
            }
        }
        return especialidades;
    }

    public boolean asignarEspecialidadAGeneracion(int idGeneracion, int idEspecialidad) throws SQLException {
        String sql = "INSERT INTO generacion_especialidad (id_generacion, id_especialidad) VALUES (?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idGeneracion);
            stmt.setInt(2, idEspecialidad);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicado
                return false;
            }
            throw e;
        }
    }

    public boolean removerEspecialidadDeGeneracion(int idGeneracion, int idEspecialidad) throws SQLException {
        String sql = "DELETE FROM generacion_especialidad WHERE id_generacion = ? AND id_especialidad = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idGeneracion);
            stmt.setInt(2, idEspecialidad);

            return stmt.executeUpdate() > 0;
        }
    }
}
