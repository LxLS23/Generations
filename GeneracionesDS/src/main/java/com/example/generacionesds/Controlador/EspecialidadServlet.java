package com.example.generacionesds.Controlador;

import com.example.generacionesds.Datos.EspecialidadDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/especialidad")
public class EspecialidadServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        int idGeneracion = Integer.parseInt(request.getParameter("idGeneracion"));

        try {
            if (accion.equals("asignar")) {
                asignarEspecialidad(request, response, idGeneracion);
            } else if (accion.equals("remover")) {
                removerEspecialidad(request, response, idGeneracion);
            }
        } catch (SQLException e) {
            throw new ServletException("Error en base de datos", e);
        }
    }

    private void asignarEspecialidad(HttpServletRequest request, HttpServletResponse response, int idGeneracion)
            throws SQLException, IOException {

        int idEspecialidad = Integer.parseInt(request.getParameter("idEspecialidad"));

        EspecialidadDAO especialidadDAO = new EspecialidadDAO();
        especialidadDAO.asignarEspecialidadAGeneracion(idGeneracion, idEspecialidad);

        response.sendRedirect("generacion?accion=gestionarEspecialidades&id=" + idGeneracion);
    }

    private void removerEspecialidad(HttpServletRequest request, HttpServletResponse response, int idGeneracion)
            throws SQLException, IOException {

        int idEspecialidad = Integer.parseInt(request.getParameter("idEspecialidad"));

        EspecialidadDAO especialidadDAO = new EspecialidadDAO();
        especialidadDAO.removerEspecialidadDeGeneracion(idGeneracion, idEspecialidad);

        response.sendRedirect("generacion?accion=gestionarEspecialidades&id=" + idGeneracion);
    }
}