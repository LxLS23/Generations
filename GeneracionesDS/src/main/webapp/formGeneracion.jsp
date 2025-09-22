<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Formulario Generación</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
  <h1>${generacion != null ? 'Editar' : 'Nueva'} Generación</h1>

  <form action="generacion" method="post">
    <c:if test="${generacion != null}">
      <input type="hidden" name="idGeneracion" value="${generacion.idGeneracion != null ? generacion.idGeneracion : 0}">
      <input type="hidden" name="accion" value="actualizar">
    </c:if>
    <c:if test="${generacion == null}">
      <input type="hidden" name="accion" value="guardar">
    </c:if>

    <div class="mb-3">
      <label class="form-label">No. Generación</label>
      <input type="text" class="form-control" name="numeroGeneracion"
             value="${generacion.numeroGeneracion}" required>
    </div>

    <div class="mb-3">
      <label class="form-label">Periodo Año</label>
      <input type="number" class="form-control" name="periodoAnio"
             value="${generacion.periodoAnio}" required>
    </div>

    <div class="mb-3">
      <label class="form-label">Periodo Mes</label>
      <select class="form-select" name="periodoMes" required>
        <option value="">Seleccionar mes</option>
        <option value="Enero" ${generacion.periodoMes == 'Enero' ? 'selected' : ''}>Enero</option>
        <option value="Febrero" ${generacion.periodoMes == 'Febrero' ? 'selected' : ''}>Febrero</option>
        <option value="Marzo" ${generacion.periodoMes == 'Marzo' ? 'selected' : ''}>Marzo</option>
        <option value="Abril" ${generacion.periodoMes == 'Abril' ? 'selected' : ''}>Abril</option>
        <option value="Mayo" ${generacion.periodoMes == 'Mayo' ? 'selected' : ''}>Mayo</option>
        <option value="Junio" ${generacion.periodoMes == 'Junio' ? 'selected' : ''}>Junio</option>
        <option value="Julio" ${generacion.periodoMes == 'Julio' ? 'selected' : ''}>Julio</option>
        <option value="Agosto" ${generacion.periodoMes == 'Agosto' ? 'selected' : ''}>Agosto</option>
        <option value="Septiembre" ${generacion.periodoMes == 'Septiembre' ? 'selected' : ''}>Septiembre</option>
        <option value="Octubre" ${generacion.periodoMes == 'Octubre' ? 'selected' : ''}>Octubre</option>
        <option value="Noviembre" ${generacion.periodoMes == 'Noviembre' ? 'selected' : ''}>Noviembre</option>
        <option value="Diciembre" ${generacion.periodoMes == 'Diciembre' ? 'selected' : ''}>Diciembre</option>
      </select>
    </div>

    <button type="submit" class="btn btn-primary">Guardar</button>
    <a href="generacion?accion=listar" class="btn btn-secondary">Cancelar</a>
  </form>
</div>
</body>
</html>