<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    ///validando la sesion
    HttpSession sesion = request.getSession();
    List<Empleado> empleadas = new ArrayList<>();
    //validamos la sesion
    if (sesion != null && sesion.getAttribute("empleados") != null) {
        empleadas = (List<Empleado>) sesion.getAttribute("empleados");
    } else {
        response.sendRedirect("index.jsp");
    }
    %>
<!doctype html>
<html lang="es">
    <head>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Lista de Empleados</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <%
            List<Empleado> empleados = (List<Empleado>) request.getAttribute("empleados");
        %>

        <div class="container">

            <div class="card">
                <div class="card-header">
                    <h1>Listado de Empleados</h1>
                    <div>
                        <a href="EmpleadoServlet?accion=registro" class="btn btn-primary">Registrar Empleado</a>
                        <a href="EmpleadoServlet?accion=habilita" class="btn btn-warning">Habilitar Empleado</a>
                        <a href="EmpleadoServlet?accion=menu" class="btn btn-dark">Regresar</a>
                    </div>
                </div>

                <div class="card-body">

                    <div class="table-responsive">

                        <table class="table table-striped table-hover table-bordered">
                            <thead class="table-dark">
                                <tr>
                                    <th scope="col">Código</th>
                                    <th scope="col">Nombre</th>
                                    <th scope="col">Apellido Paterno</th>
                                    <th scope="col">Apellido Materno</th>
                                    <th scope="col">Num. Documento</th>
                                    <th scope="col">Fech. Nacimiento</th>
                                    <th scope="col">Dirección</th>
                                    <th scope="col">Teléfono</th>
                                    <th scope="col">Correo</th>
                                    <th scope="col">Usuario</th>
                                    <th scope="col">Clave</th>
                                    <th scope="col">Distrito</th>
                                    <th scope="col">Rol</th>
                                    <th scope="col">Sexo</th>
                                    <th scope="col">Tipo Doc</th>
                                    <th scope="col">Estado</th>
                                    <th scope="col">Actualizar</th>
                                    <th scope="col">Eliminar</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    for (Empleado emp : empleados) {
                                %>
                                <tr>
                                    <td><%= emp.getCodigo() %></td>
                                    <td><%= emp.getNombre() %></td>
                                    <td><%= emp.getApellidopaterno() %></td>
                                    <td><%= emp.getApellidomaterno() %></td>
                                    <td><%= emp.getDocumento() %></td>
                                    <td><%= emp.getFecha() %></td>
                                    <td><%= emp.getDireccion() %></td>
                                    <td><%= emp.getTelefono() %></td>
                                    <td><%= emp.getCorreo() %></td>
                                    <td><%= emp.getUsuario() %></td>
                                    <td><%= emp.getClave() %></td>
                                    <td><%= emp.getDistrito().getNombre() %></td>
                                    <td><%= emp.getRol().getNombre() %></td>
                                    <td><%= emp.getSexo().getNombre() %></td>
                                    <td><%= emp.getTipodocumento().getNombre() %></td>
                                    <td><%= emp.getEstado() ? "Habilitado" : "Deshabilitado" %></td>
                                    <td><a href="EmpleadoServlet?accion=actualiza&id=<%= emp.getCodigo() %>" class="btn btn-success">Seleccionar</a></td>
                                    <td><a href="EmpleadoServlet?accion=eliminar&id=<%= emp.getCodigo() %>" class="btn btn-danger">Seleccionar</a></td>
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

