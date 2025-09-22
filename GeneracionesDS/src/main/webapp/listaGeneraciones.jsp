<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Generaciones</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h1>Generaciones</h1>
    <!--<a href="formGeneracion.jsp" class="btn btn-primary mb-3">Nueva Generación</a> -->

    <table class="table table-striped">
        <thead>
        <tr>
            <th>No. Generación</th>
            <th>Periodo Año</th>
            <th>Periodo Mes</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="gen" items="${generaciones}">
            <tr>
                <td>${gen.numeroGeneracion}</td>
                <td>${gen.periodoAnio}</td>
                <td>${gen.periodoMes}</td>
                <td>
                    <a href="generacion?accion=editar&id=${gen.idGeneracion}" class="btn btn-warning btn-sm">Editar</a>
                    <a href="generacion?accion=gestionarEspecialidades&id=${gen.idGeneracion}" class="btn btn-info btn-sm">Gestionar Especialidades</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>