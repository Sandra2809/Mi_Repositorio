<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Rol"%>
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
    <title>Habilitación de Roles</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<%
    List<Rol> roles = (List<Rol>) request.getAttribute("roles");
%>

<div class="container mt-4">

    <div class="card">
        <div class="card-header">
            <h1>Habilitación de Roles</h1>
            <a href="RolServlet" class="btn btn-dark">Regresar</a>
        </div>

        <div class="card-body">
            <div class="table-responsive">

                <table class="table table-striped table-hover table-bordered">
                    <thead class="table-dark">
                        <tr>
                            <th>Código</th>
                            <th>Nombre</th>
                            <th>Estado</th>
                            <th>Habilitar</th>
                            <th>Deshabilitar</th>
                        </tr>
                    </thead>

                    <tbody>
                        <% for (Rol rol : roles) { %>
                        <tr>
                            <td><%= rol.getCodigo() %></td>
                            <td><%= rol.getNombre() %></td>
                            <td><%= rol.getEstado() ? "Habilitado" : "Deshabilitado" %></td>

                            <td>
                                <a href="RolServlet?accion=habilitar&id=<%= rol.getCodigo() %>"
                                   class="btn btn-warning">
                                    Habilitar
                                </a>
                            </td>

                            <td>
                                <a href="RolServlet?accion=deshabilitar&id=<%= rol.getCodigo() %>"
                                   class="btn btn-danger">
                                    Deshabilitar
                                </a>
                            </td>
                        </tr>
                        <% } %>
                    </tbody>

                </table>

            </div>
        </div>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
