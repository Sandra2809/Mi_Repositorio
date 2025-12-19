<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="pe.com.misterpet.model.Producto"%>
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
        <title>Lista de Productos</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            List<Producto> productos = (List<Producto>) request.getAttribute("productos");
        %>
        <div class="container">

            <!-- Inicio del card -->

            <div class="card">
                <div class="card-header">
                    <h1>Listado de Productos</h1>
                    <div>
                        <a href="ProductoServlet?accion=registro" class="btn btn-primary">Registrar Producto</a>
                        <a href="ProductoServlet?accion=habilita" class="btn btn-warning">Habilitar Producto</a>
                        <a href="ProductoServlet?accion=menu" class="btn btn-dark">Regresar</a>
                    </div>
                </div>
                <div class="card-body">

                    <!-- Inicio de tabla -->
                    <div class="table-responsive">

                        <table class="table table-striped table-hover table-bordered">
                            <thead class="table-dark">
                                <tr>
                                    <th scope="col">Codigo</th>
                                    <th scope="col">Nombre</th>
                                    <th scope="col">Descripcion</th>
                                    <th scope="col">Precio</th>
                                    <th scope="col">Cantidad</th>
                                    <th scope="col">Fec. Ingreso</th>
                                    <th scope="col">Tipo de Mascota</th>
                                    <th scope="col">Marca</th>
                                    <th scope="col">Categoria</th>
                                    <th scope="col">Estado</th>
                                    <th scope="col">Actualizar</th>
                                    <th scope="col">Eliminar</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    for (Producto pro : productos) {
                                %>
                                <tr>
                                    <th scope="row"><%= pro.getCodigo()%></th>
                                    <td><%= pro.getNombre()%></td>
                                    <td><%= pro.getDescripcion()%></td>
                                    <td><%= pro.getPrecio()%></td>
                                    <td><%= pro.getCantidad()%></td>
                                    <td><%= pro.getFechaingreso()%></td>
                                    <td><%= pro.getTipomascota().getNombre()%></td>
                                    <td><%= pro.getMarca().getNombre()%></td>
                                    <td><%= pro.getCategoria().getNombre()%></td>
                                    <td><%= pro.getEstado() ? "Habilitado" : "Deshabilitado"%></td>
                                    <td><a href="ProductoServlet?accion=actualiza&id=<%= pro.getCodigo()%>" class="btn btn-success">Seleccionar</a></td>
                                    <td><a href="ProductoServlet?accion=eliminar&id=<%= pro.getCodigo()%>" class="btn btn-danger">Seleccionar</a></td>
                                </tr>
                                <%}%>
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
