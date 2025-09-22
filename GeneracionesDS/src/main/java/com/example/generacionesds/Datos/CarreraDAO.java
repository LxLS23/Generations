package com.example.generacionesds.Datos;

import com.example.generacionesds.Modelo.Carrera;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarreraDAO {

    public List<Carrera> obtenerCarreras() throws SQLException {
        List<Carrera> carreras = new ArrayList<>();
        String sql = "SELECT * FROM carrera ORDER BY nombre";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Carrera carrera = new Carrera(
                        rs.getInt("id_carrera"),
                        rs.getString("nombre")
                );
                carreras.add(carrera);
            }
        }
        return carreras;
    }
}