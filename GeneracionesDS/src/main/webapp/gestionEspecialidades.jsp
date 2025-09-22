<%@ page import="com.example.generacionesds.Datos.EspecialidadDAO" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Especialidades</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script>
        function cargarEspecialidades(idCarrera) {
            if (idCarrera) {
                window.location.href = 'generacion?accion=gestionarEspecialidades&id=${generacion.idGeneracion}&carrera=' + idCarrera;
            }
        }

        function asignarEspecialidad(idEspecialidad) {
            var form = document.createElement('form');
            form.method = 'POST';
            form.action = 'especialidad';

            var inputAccion = document.createElement('input');
            inputAccion.type = 'hidden';
            inputAccion.name = 'accion';
            inputAccion.value = 'asignar';
            form.appendChild(inputAccion);

            var inputGeneracion = document.createElement('input');
            inputGeneracion.type = 'hidden';
            inputGeneracion.name = 'idGeneracion';
            inputGeneracion.value = '${generacion.idGeneracion}';
            form.appendChild(inputGeneracion);

            var inputEspecialidad = document.createElement('input');
            inputEspecialidad.type = 'hidden';
            inputEspecialidad.name = 'idEspecialidad';
            inputEspecialidad.value = idEspecialidad;
            form.appendChild(inputEspecialidad);

            document.body.appendChild(form);
            form.submit();
        }

        function removerEspecialidad(idEspecialidad) {
            var form = document.createElement('form');
            form.method = 'POST';
            form.action = 'especialidad';

            var inputAccion = document.createElement('input');
            inputAccion.type = 'hidden';
            inputAccion.name = 'accion';
            inputAccion.value = 'remover';
            form.appendChild(inputAccion);

            var inputGeneracion = document.createElement('input');
            inputGeneracion.type = 'hidden';
            inputGeneracion.name = 'idGeneracion';
            inputGeneracion.value = '${generacion.idGeneracion}';
            form.appendChild(inputGeneracion);

            var inputEspecialidad = document.createElement('input');
            inputEspecialidad.type = 'hidden';
            inputEspecialidad.name = 'idEspecialidad';
            inputEspecialidad.value = idEspecialidad;
            form.appendChild(inputEspecialidad);

            document.body.appendChild(form);
            form.submit();
        }
    </script>
</head>
<body>
<div class="container mt-4">
    <h1>Gestión de Especialidades - ${generacion.numeroGeneracion}</h1>
    <p><strong>Periodo:</strong> ${generacion.periodoMes} ${generacion.periodoAnio}</p>

    <div class="row">
        <div class="col-md-6">
            <h3>Asignar Especialidades</h3>

            <div class="mb-3">
                <label class="form-label">Seleccionar Carrera:</label>
                <select class="form-select" onchange="cargarEspecialidades(this.value)">
                    <option value="">Seleccionar carrera</option>
                    <c:forEach var="carrera" items="${carreras}">
                        <option value="${carrera.idCarrera}"
                            ${param.carrera == carrera.idCarrera ? 'selected' : ''}>
                                ${carrera.nombre}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <c:if test="${not empty param.carrera}">
                <h4>Especialidades Disponibles</h4>
                <c:set var="especialidadesCarrera" value="<%= new EspecialidadDAO().obtenerEspecialidadesPorCarrera(Integer.parseInt(request.getParameter(\"carrera\"))) %>"/>

                <c:if test="${empty especialidadesCarrera}">
                    <p>No hay especialidades para esta carrera.</p>
                </c:if>

                <c:forEach var="esp" items="${especialidadesCarrera}">
                    <div class="card mb-2">
                        <div class="card-body">
                            <h5 class="card-title">${esp.nombre}</h5>
                            <p class="card-text">Carrera: ${esp.nombreCarrera}</p>
                            <button onclick="asignarEspecialidad(${esp.idEspecialidad})"
                                    class="btn btn-success btn-sm">Asignar</button>
                        </div>
                    </div>
                </c:forEach>
            </c:if>
        </div>

        <div class="col-md-6">
            <h3>Especialidades Asignadas</h3>

            <c:if test="${empty especialidadesAsignadas}">
                <p>No hay especialidades asignadas a esta generación.</p>
            </c:if>

            <c:forEach var="esp" items="${especialidadesAsignadas}">
                <div class="card mb-2">
                    <div class="card-body">
                        <h5 class="card-title">${esp.nombre}</h5>
                        <p class="card-text">Carrera: ${esp.nombreCarrera}</p>
                        <button onclick="removerEspecialidad(${esp.idEspecialidad})"
                                class="btn btn-danger btn-sm">Remover</button>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <a href="generacion?accion=listar" class="btn btn-secondary mt-3">Volver a Generaciones</a>
</div>
</body>
</html>