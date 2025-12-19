<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    ///validando la sesion
    HttpSession sesion = request.getSession();
    List<Empleado> empleados = new ArrayList<>();
    //validamos la sesion
    if (sesion != null && sesion.getAttribute("empleados") != null) {
        empleados = (List<Empleado>) sesion.getAttribute("empleados");
    } else {
        response.sendRedirect("index.jsp");
    }
    %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registro de Rol</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">
    <div class="card">
        <div class="card-header">
            <h1>Registro de Rol</h1>
        </div>

        <div class="card-body">

            <form action="RolServlet" method="post">
                <!-- Indica la acción que espera el servlet -->
                <input type="hidden" name="accion" value="registrar">

                <div class="col-5 mb-3">
                    <label for="txtNom" class="form-label">Nombre del Rol</label>
                    <input type="text" class="form-control" id="txtNom" name="txtNom" required>
                </div>

                <div class="col-5 mb-3">
                    <label class="form-label">Estado</label>
                    <div class="form-check">
                        <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" value="true" checked>
                        <label class="form-check-label" for="chkEst">Habilitado</label>
                    </div>
                </div>

                <button type="submit" class="btn btn-primary">Registrar</button>
                <a href="RolServlet" class="btn btn-dark">Regresar</a>
            </form>

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
