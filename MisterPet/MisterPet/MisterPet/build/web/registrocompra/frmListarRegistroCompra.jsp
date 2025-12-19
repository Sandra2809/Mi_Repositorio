<%@page import="java.util.List"%>
<%@page import="pe.com.misterpet.model.RegistroCompra"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!doctype html>
<html lang="es">
    <head>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Lista de Registro de Compras</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            List<RegistroCompra> registrocompras = (List<RegistroCompra>) request.getAttribute("registrocompras");
        %>
        <div class="container">

            <!-- Inicio del card -->

            <div class="card">
                <div class="card-header">
                    <h1>Listado de Registro de Compras</h1>
                    <div>
                        <a href="RegistroCompraServlet?accion=registro" class="btn btn-primary">Registrar Compra</a>
                        <a href="RegistroCompraServlet?accion=menu" class="btn btn-dark">Regresar</a>
                    </div>
                </div>
                <div class="card-body">

                    <!-- Inicio de tabla -->
                    <div class="table-responsive">

                        <table class="table table-striped table-hover table-bordered">
                            <thead class="table-dark">
                                <tr>
                                    <th scope="col">Numero</th>
                                    <th scope="col">Fecha</th>
                                    <th scope="col">Empleado</th>
                                    <th scope="col">Proveedor</th>
                                    <th scope="col">Total</th>
                                    <th scope="col">Estado</th>
                                    <th scope="col">Habilitar</th>
                                    <th scope="col">Anular</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    if (registrocompras == null) {
                                %>
                                <tr>
                                    <td colspan="7"><h3>No hay datos disponibles</h3></td>
                                </tr>

                                <%} else {%>
                                <% for (RegistroCompra regcom : registrocompras) {
                                %>
                                <tr>
                                    <th scope="row"><%= regcom.getNumero()%></th>
                                    <td><%= regcom.getFecha()%></td>
                                    <td><%= regcom.getEmpleado().getNombre()%> 
                                        <%= regcom.getEmpleado().getApellidopaterno()%> 
                                        <%= regcom.getEmpleado().getApellidomaterno()%>
                                    </td>
                                    <td><%= regcom.getProveedor().getNombre()%> - 
                                        <%= regcom.getProveedor().getRepresentante()%>
                                    </td>
                                    <td><%= regcom.getTotal()%></td>
                                    <td><%= regcom.isEstado() ? "Habilitado" : "Anulado"%></td>
                                    <td><a href="RegistroCompraServlet?accion=habilitar&num=<%= regcom.getNumero()%>" class="btn btn-warning">Habilitar</a></td>
                                    <td><a href="RegistroCompraServlet?accion=deshabilitar&num=<%= regcom.getNumero()%>" class="btn btn-danger">Deshabilitar</a></td>
                                </tr>
                                <%}
                                }%>
                            </tbody>
                        </table>
                    </div>

                    <!-- Fin de Tabla -->

                </div>
            </div>

            <!-- Fin del card -->

        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </body>
</html>



