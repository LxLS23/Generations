package com.example.generacionesds.Controlador;

import com.example.generacionesds.Datos.CarreraDAO;
import com.example.generacionesds.Datos.EspecialidadDAO;
import com.example.generacionesds.Datos.GeneracionDAO;
import com.example.generacionesds.Modelo.Carrera;
import com.example.generacionesds.Modelo.Especialidad;
import com.example.generacionesds.Modelo.Generacion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/generacion")
public class GeneracionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        try {
            if (accion == null || accion.equals("listar")) {
                listarGeneraciones(request, response);
            } else if (accion.equals("editar")) {
                editarGeneracion(request, response);
            } else if (accion.equals("gestionarEspecialidades")) {
                gestionarEspecialidades(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Error en base de datos", e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        try {
            if (accion.equals("guardar")) {
                guardarGeneracion(request, response);
            } else if (accion.equals("actualizar")) {
                actualizarGeneracion(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Error en base de datos", e);
        }
    }

    private void listarGeneraciones(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        GeneracionDAO generacionDAO = new GeneracionDAO();
        List<Generacion> generaciones = generacionDAO.obtenerGeneraciones();

        request.setAttribute("generaciones", generaciones);
        request.getRequestDispatcher("listaGeneraciones.jsp").forward(request, response);
    }

    private void editarGeneracion(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        GeneracionDAO generacionDAO = new GeneracionDAO();
        Generacion generacion = generacionDAO.obtenerGeneracionPorId(id);

        request.setAttribute("generacion", generacion);
        request.getRequestDispatcher("formGeneracion.jsp").forward(request, response);
    }

    private void gestionarEspecialidades(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int idGeneracion = Integer.parseInt(request.getParameter("id"));

        GeneracionDAO generacionDAO = new GeneracionDAO();
        CarreraDAO carreraDAO = new CarreraDAO();
        EspecialidadDAO especialidadDAO = new EspecialidadDAO();

        Generacion generacion = generacionDAO.obtenerGeneracionPorId(idGeneracion);
        List<Carrera> carreras = carreraDAO.obtenerCarreras();
        List<Especialidad> especialidadesAsignadas = especialidadDAO.obtenerEspecialidadesPorGeneracion(idGeneracion);

        request.setAttribute("generacion", generacion);
        request.setAttribute("carreras", carreras);
        request.setAttribute("especialidadesAsignadas", especialidadesAsignadas);
        request.getRequestDispatcher("gestionEspecialidades.jsp").forward(request, response);
    }

    private void guardarGeneracion(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        String numeroGeneracion = request.getParameter("numeroGeneracion");
        int periodoAnio = Integer.parseInt(request.getParameter("periodoAnio"));
        String periodoMes = request.getParameter("periodoMes");

        Generacion generacion = new Generacion();
        generacion.setNumeroGeneracion(numeroGeneracion);
        generacion.setPeriodoAnio(periodoAnio);
        generacion.setPeriodoMes(periodoMes);

        GeneracionDAO generacionDAO = new GeneracionDAO();
        generacionDAO.insertarGeneracion(generacion);

        response.sendRedirect("generacion?accion=listar");
    }

    private void actualizarGeneracion(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        int id = Integer.parseInt(request.getParameter("idGeneracion"));
        String numeroGeneracion = request.getParameter("numeroGeneracion");
        int periodoAnio = Integer.parseInt(request.getParameter("periodoAnio"));
        String periodoMes = request.getParameter("periodoMes");

        Generacion generacion = new Generacion();
        generacion.setIdGeneracion(id);
        generacion.setNumeroGeneracion(numeroGeneracion);
        generacion.setPeriodoAnio(periodoAnio);
        generacion.setPeriodoMes(periodoMes);

        GeneracionDAO generacionDAO = new GeneracionDAO();
        generacionDAO.actualizarGeneracion(generacion);

        response.sendRedirect("generacion?accion=listar");
    }
}