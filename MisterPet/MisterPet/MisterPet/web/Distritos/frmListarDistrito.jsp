<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="pe.com.misterpet.model.Distrito"%>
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
        <title>Lista de Distritos</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>

        <%
            List<Distrito> distritos = (List<Distrito>) request.getAttribute("distritos");
        %>

        <div class="container">

            <div class="card mt-4">
                <div class="card-header">
                    <h1>Listado de Distritos</h1>
                    <div>
                        <a href="DistritoServlet?accion=registro" class="btn btn-primary">Registrar Distrito</a>
                        <a href="DistritoServlet?accion=habilita" class="btn btn-warning">Habilitar Distrito</a>
                        <a href="DistritoServlet?accion=menu" class="btn btn-dark">Regresar</a>
                    </div>
                </div>

                <div class="card-body">
                    <div class="table-responsive">

                        <table class="table table-striped table-hover table-bordered">
                            <thead class="table-dark">
                                <tr>
                                    <th>Código</th>
                                    <th>Nombre</th>
                                    <th>Estado</th>
                                    <th>Actualizar</th>
                                    <th>Eliminar</th>
                                </tr>
                            </thead>

                            <tbody>
                                <% for (Distrito dis : distritos) { %>
                                <tr>
                                    <th><%= dis.getCodigo() %></th>
                                    <td><%= dis.getNombre() %></td>
                                    <td><%= dis.getEstado() ? "Habilitado" : "Deshabilitado" %></td>
                                    <td><a href="DistritoServlet?accion=actualiza&id=<%= dis.getCodigo() %>" class="btn btn-success">Seleccionar</a></td>
                                    <td><a href="DistritoServlet?accion=eliminar&id=<%= dis.getCodigo() %>" class="btn btn-danger">Seleccionar</a></td>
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
