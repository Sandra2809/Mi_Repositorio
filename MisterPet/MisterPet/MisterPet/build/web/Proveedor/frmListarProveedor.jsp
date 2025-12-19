<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Proveedor"%>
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
        <title>Lista de Proveedores</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>

        <%
            List<Proveedor> proveedores = (List<Proveedor>) request.getAttribute("proveedores");
        %>

        <div class="container">

            <div class="card mt-4">
                <div class="card-header">
                    <h1>Listado de Proveedores</h1>
                    <div>
                        <a href="ProveedorServlet?accion=registro" class="btn btn-primary">Registrar Proveedor</a>
                        <a href="ProveedorServlet?accion=habilita" class="btn btn-warning">Habilitar Proveedor</a>
                        <a href="frmMenuPrincipal.jsp" class="btn btn-dark">Regresar</a>
                    </div>
                </div>

                <div class="card-body">
                    <div class="table-responsive">

                        <table class="table table-striped table-hover table-bordered">
                            <thead class="table-dark">
                                <tr>
                                    <th>Código</th>
                                    <th>Nombre</th>
                                    <th>Representante</th>
                                    <th>RUC</th>
                                    <th>Dirección</th>
                                    <th>Teléfono</th>
                                    <th>Celular</th>
                                    <th>Correo</th>
                                    <th>Distrito</th>
                                    <th>Estado</th>
                                    <th>Actualizar</th>
                                    <th>Eliminar</th>
                                </tr>
                            </thead>

                            <tbody>
                                <% for (Proveedor pro : proveedores) { %>
                                <tr>
                                    <td><%= pro.getCodigo() %></td>
                                    <td><%= pro.getNombre() %></td>
                                    <td><%= pro.getRepresentante() %></td>
                                    <td><%= pro.getRuc() %></td>
                                    <td><%= pro.getDireccion() %></td>
                                    <td><%= pro.getTelefono() %></td>
                                    <td><%= pro.getCelular() %></td>
                                    <td><%= pro.getCorreo() %></td>
                                    <td><%= pro.getDistrito().getNombre() %></td>
                                    <td><%= pro.getEstado() ? "Habilitado" : "Deshabilitado" %></td>
                                    <td>
                                        <a href="ProveedorServlet?accion=actualiza&id=<%= pro.getCodigo() %>"
                                           class="btn btn-success">
                                            Seleccionar
                                        </a>
                                    </td>
                                    <td>
                                        <a href="ProveedorServlet?accion=eliminar&id=<%= pro.getCodigo() %>"
                                           class="btn btn-danger">
                                            Seleccionar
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
