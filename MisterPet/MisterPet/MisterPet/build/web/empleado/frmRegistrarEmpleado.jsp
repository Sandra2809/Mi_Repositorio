<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Distrito"%>
<%@page import="pe.com.misterpet.model.Rol"%>
<%@page import="pe.com.misterpet.model.Sexo"%>
<%@page import="pe.com.misterpet.model.TipoDocumento"%>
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
        <title>Registro de Empleado</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            List<Distrito> distritos = (List<Distrito>) request.getAttribute("distritos");
            List<Rol> roles = (List<Rol>) request.getAttribute("roles");
            List<Sexo> sexos = (List<Sexo>) request.getAttribute("sexos");
            List<TipoDocumento> tipodocs = (List<TipoDocumento>) request.getAttribute("tipodocumentos");
        %>
        <div class="container">
            <!-- Inicio del Card -->
            <div class="card">
                <div class="card-header">
                    <h1>Registro de Empleado</h1>
                </div>
                <div class="card-body">
                    <!-- Inicio del Formulario -->
                    <form method="post" action="EmpleadoServlet?accion=registrar" accept-charset="UTF-8">
                        <div class="col-5">
                            <label for="txtNom" class="form-label">Nombre:</label>
                            <input type="text" class="form-control" id="txtNom" name="txtNom" required>
                        </div>

                        <div class="col-5">
                            <label for="txtApeP" class="form-label">Apellido Paterno:</label>
                            <input type="text" class="form-control" id="txtApep" name="txtApep" required>
                        </div>

                        <div class="col-5">
                            <label for="txtApeM" class="form-label">Apellido Materno:</label>
                            <input type="text" class="form-control" id="txtApem" name="txtApem" required>
                        </div>

                        <div class="col-5">
                            <label for="txtDoc" class="form-label">Documento:</label>
                            <input type="text" class="form-control" id="txtDoc" name="txtDoc" required>
                        </div>

                        <div class="col-5">
                            <label for="txtFec" class="form-label">Fecha:</label>
                            <input type="date" class="form-control" id="txtFec" name="txtFec" required>
                        </div>

                        <div class="col-5">
                            <label for="txtDir" class="form-label">Dirección:</label>
                            <input type="text" class="form-control" id="txtDir" name="txtDir" required>
                        </div>

                        <div class="col-5">
                            <label for="txtTel" class="form-label">Teléfono:</label>
                            <input type="text" class="form-control" id="txtTel" name="txtTel">
                        </div>

                        <div class="col-5">
                            <label for="txtCel" class="form-label">Celular:</label>
                            <input type="text" class="form-control" id="txtCel" name="txtCel" required>
                        </div>

                        <div class="col-5">
                            <label for="txtCor" class="form-label">Correo:</label>
                            <input type="email" class="form-control" id="txtCor" name="txtCor" required>
                        </div>

                        <div class="col-5">
                            <label for="txtUsu" class="form-label">Usuario:</label>
                            <input type="text" class="form-control" id="txtUsu" name="txtUsu" required>
                        </div>

                        <div class="col-5">
                            <label for="txtCla" class="form-label">Clave:</label>
                            <input type="password" class="form-control" id="txtCla" name="txtCla" required>
                        </div>

                        <div class="col-5">
                            <label for="cboDistrito" class="form-label">Distrito:</label>
                            <select class="form-select" id="cboDistrito" name="cboDistrito" required>
                                <option value="0">Selecciona un distrito</option>
                                <%
                                    for (Distrito d : distritos) {
                                %>
                                <option value="<%= d.getCodigo()%>"><%= d.getNombre()%></option>
                                <% } %>
                            </select>
                        </div>

                        <div class="col-5">
                            <label for="cboRol" class="form-label">Rol:</label>
                            <select class="form-select" id="cboRol" name="cboRol" required>
                                <option value="0">Selecciona un rol</option>
                                <%
                                    for (Rol r : roles) {
                                %>
                                <option value="<%= r.getCodigo()%>"><%= r.getNombre()%></option>
                                <% } %>
                            </select>
                        </div>

                        <div class="col-5">
                            <label for="cboSexo" class="form-label">Sexo:</label>
                            <select class="form-select" id="cboSexo" name="cboSexo" required>
                                <option value="0">Selecciona sexo</option>
                                <%
                                    for (Sexo s : sexos) {
                                %>
                                <option value="<%= s.getCodigo()%>"><%= s.getNombre()%></option>
                                <% } %>
                            </select>
                        </div>

                        <div class="col-5">
                            <label for="cboDocumento" class="form-label">Tipo Documento:</label>
                            <select class="form-select" id="cboDocumento" name="cboDocumento" required>
                                <option value="0">Selecciona tipo documento</option>
                                <%
                                    for (TipoDocumento t : tipodocs) {
                                %>
                                <option value="<%= t.getCodigo()%>"><%= t.getNombre()%></option>
                                <% } %>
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
                        <a href="EmpleadoServlet?accion=regresar" class="btn btn-dark">Regresar</a>
                    </form>
                    <!-- Fin del Formulario -->
                </div>
            </div>
            <!-- Fin del Card -->
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </body>
</html>
