<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="pe.com.misterpet.model.TipoMascota"%>
<%@page import="pe.com.misterpet.model.Marca"%>
<%@page import="pe.com.misterpet.model.Categoria"%>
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
        <title>Registro de Producto</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
            List<Marca> marcas = (List<Marca>) request.getAttribute("marcas");
            List<TipoMascota> tipomascotas = (List<TipoMascota>) request.getAttribute("tipomascotas");
        %>
        <div class="container">

            <!-- Inicio del Card -->

            <div class="card">
                <div class="card-header">
                    <h1>Registro de Productos</h1>
                </div>
                <div class="card-body">

                    <!-- Inicio del Formulario -->

                    <form method="post" action="ProductoServlet?accion=registrar" accept-charset="UTF-8">
                        <div class="col-5">
                            <label for="txtNom" class="form-label">Nombre:</label>
                            <input type="text" class="form-control" id="txtNom" name="txtNom" required>
                        </div>
                        <div class="col-5">
                            <label for="txtDes" class="form-label">Descripcion:</label>
                            <textarea class="form-control" id="txtDes" name="txtDes" required></textarea>
                        </div>
                        <div class="col-5">
                            <label for="txtPre" class="form-label">Precio:</label>
                            <input type="text" class="form-control" id="txtPre" name="txtPre" required>
                        </div>
                        <div class="col-5">
                            <label for="txtCan" class="form-label">Cantidad:</label>
                            <input type="text" class="form-control" id="txtCan" name="txtCan" required>
                        </div>
                        <div class="col-5">
                            <label for="txtCan" class="form-label">Fecha de Ingreso:</label>
                            <input type="date" class="form-control" id="txtFec" name="txtFec" required>
                        </div>
                        <div class="col-5">
                            <label for="cboMarca" class="form-label">Marca:</label>
                            <select class="form-select" id="cboMarca" name="cboMarca" required>
                                <option value="0">Selecciona una marca</option>
                                <%
                                    for (Marca mar : marcas) {
                                %>
                                <option value="<%= mar.getCodigo()%>"><%= mar.getNombre()%></option>
                                <% }%>
                            </select>
                        </div>
                        <div class="col-5">
                            <label for="cboCategoria" class="form-label">Categoria:</label>
                            <select class="form-select" id="cboCategoria" name="cboCategoria" required>
                                <option value="0">Selecciona una categoria</option>
                                <%
                                    for (Categoria cat : categorias) {
                                %>
                                <option value="<%= cat.getCodigo()%>"><%= cat.getNombre()%></option>
                                <% }%>
                            </select>
                        </div>
                        <div class="col-5">
                            <label for="cboTipoMascota" class="form-label">Tipo de Mascota:</label>
                            <select class="form-select" id="cboTipoMascota" name="cboTipoMascota" required>
                                <option value="0">Selecciona un tipo de mascota</option>
                                <%
                                    for (TipoMascota tipm : tipomascotas) {
                                %>
                                <option value="<%= tipm.getCodigo()%>"><%= tipm.getNombre()%></option>
                                <% }%>
                            </select>
                        </div>

                        <div class="col-5">
                            <label for="" class="form-label">Estado:</label>
                            <div class="mb-3 form-check">
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" value="true">
                                <label class="form-check-label" for="chkEst">Habilitado</label>
                            </div>
                        </div>
                        <button type="submit" class="btn btn-primary">Registrar</button>
                        <a href="ProductoServlet?accion=regresar" class="btn btn-dark">Regresar</a>
                    </form>

                    <!-- Fin del Formulario -->

                </div>
            </div>

            <!-- Fin del Card -->

        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </body>
</html>
