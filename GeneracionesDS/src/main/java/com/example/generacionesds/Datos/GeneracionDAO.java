package com.example.generacionesds.Datos;

import com.example.generacionesds.Modelo.Generacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GeneracionDAO {

    public List<Generacion> obtenerGeneraciones() throws SQLException {
        List<Generacion> generaciones = new ArrayList<>();
        String sql = "SELECT * FROM generacion ORDER BY periodo_anio DESC, periodo_mes";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Generacion gen = new Generacion(
                        rs.getInt("id_generacion"),
                        rs.getString("numero_generacion"),
                        rs.getInt("periodo_anio"),
                        rs.getString("periodo_mes")
                );
                generaciones.add(gen);
            }
        }
        return generaciones;
    }

    public Generacion obtenerGeneracionPorId(int id) throws SQLException {
        String sql = "SELECT * FROM generacion WHERE id_generacion = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Generacion(
                            rs.getInt("id_generacion"),
                            rs.getString("numero_generacion"),
                            rs.getInt("periodo_anio"),
                            rs.getString("periodo_mes")
                    );
                }
            }
        }
        return null;
    }

    public boolean insertarGeneracion(Generacion generacion) throws SQLException {
        String sql = "INSERT INTO generacion (numero_generacion, periodo_anio, periodo_mes) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, generacion.getNumeroGeneracion());
            stmt.setInt(2, generacion.getPeriodoAnio());
            stmt.setString(3, generacion.getPeriodoMes());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean actualizarGeneracion(Generacion generacion) throws SQLException {
        String sql = "UPDATE generacion SET numero_generacion = ?, periodo_anio = ?, periodo_mes = ? WHERE id_generacion = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, generacion.getNumeroGeneracion());
            stmt.setInt(2, generacion.getPeriodoAnio());
            stmt.setString(3, generacion.getPeriodoMes());
            stmt.setInt(4, generacion.getIdGeneracion());

            return stmt.executeUpdate() > 0;
        }
    }
}