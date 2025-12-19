<%@page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="pe.com.misterpet.model.Rol"%>
<%@page import="pe.com.misterpet.model.Sexo"%>
<%@page import="pe.com.misterpet.model.TipoDocumento"%>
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
        <title>Actualizacion de Empleado</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            List<Rol> roles = (List<Rol>) request.getAttribute("roles");
            List<Sexo> sexos = (List<Sexo>) request.getAttribute("sexos");
            List<TipoDocumento> tipodocumentos = (List<TipoDocumento>) request.getAttribute("documentos");
            List<Distrito> distritos = (List<Distrito>) request.getAttribute("distritos");
            Empleado empleado=(Empleado) request.getAttribute("empleado");
        %>
        <div class="container">

            <!-- Inicio del Card -->

            <div class="card">
                <div class="card-header">
                    <h1>Actualizacion de Empleado</h1>
                </div>
                <div class="card-body">

                    <!-- Inicio del Formulario -->

                    <form method="post" action="EmpleadoServlet?accion=actualizar" accept-charset="UTF-8">

                        <div class="col-5">
                            <label for="txtCod" class="form-label">Codigo:</label>
                            <input type="text" class="form-control" id="txtCod" name="txtCod" readonly value="<%= empleado.getCodigo() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtNom" class="form-label">Nombre:</label>
                            <input type="text" class="form-control" id="txtNom" name="txtNom" value="<%= empleado.getNombre() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtApep" class="form-label">Apellido Paterno:</label>
                            <input type="text" class="form-control" id="txtApep" name="txtApep" value="<%= empleado.getApellidopaterno() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtApem" class="form-label">Apellido Materno:</label>
                            <input type="text" class="form-control" id="txtApem" name="txtApem" value="<%= empleado.getApellidomaterno() %>">
                        </div>                       

                        <div class="col-5">
                            <label for="txtDoc" class="form-label">Documento:</label>
                            <input type="text" class="form-control" id="txtDoc" name="txtDoc" value="<%= empleado.getDocumento() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtFec" class="form-label">Fecha Nacimiento:</label>
                            <%
                                SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
                                String fechaformateada="";
                                if(empleado.getFecha()!=null){
                                    fechaformateada=sdf.format(empleado.getFecha());
                                }
                            %>
                            <input type="date" class="form-control" id="txtFec" name="txtFec" value="<%= fechaformateada%>">
                        </div>

                        <div class="col-5">
                            <label for="txtDir" class="form-label">Direccion:</label>
                            <input type="text" class="form-control" id="txtDir" name="txtDir" value="<%= empleado.getDireccion() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtTel" class="form-label">Telefono:</label>
                            <input type="text" class="form-control" id="txtTel" name="txtTel" value="<%= empleado.getTelefono() %>">
                        </div>
                        
                        <div class="col-5">
                            <label for="txtCel" class="form-label">Celular</label>
                            <input type="text" class="form-control" id="txtCel" name="txtCel" value="<%= empleado.getCelular() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtCor" class="form-label">Correo:</label>
                            <input type="email" class="form-control" id="txtCor" name="txtCor" value="<%= empleado.getCorreo() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtUsu" class="form-label">Usuario:</label>
                            <input type="text" class="form-control" id="txtUsu" name="txtUsu" value="<%= empleado.getUsuario() %>">
                        </div>

                        <div class="col-5">
                            <label for="txtCla" class="form-label">Clave:</label>
                            <input type="password" class="form-control" id="txtCla" name="txtCla" value="<%= empleado.getClave() %>">
                        </div>

                        <div class="col-5">
                            <label for="cboDistrito" class="form-label">Distrito:</label>
                            <select class="form-select" id="cboDistrito" name="cboDistrito">
                                <option value="0">Seleccione</option>
                                <%
                                    for (Distrito d : distritos) {
                                        if(d.getCodigo()==empleado.getDistrito().getCodigo()){
                                %>
                                <option value="<%= d.getCodigo()%>" selected="true"><%= d.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= d.getCodigo()%>"><%= d.getNombre()%></option>
                                <%}}%>
                            </select>
                        </div>

                        <div class="col-5">
                            <label for="cboRol" class="form-label">Rol:</label>
                            <select class="form-select" id="cboRol" name="cboRol">
                                <option value="0">Seleccione</option>
                                <%
                                    for (Rol r : roles) {
                                        if(r.getCodigo()==empleado.getRol().getCodigo()){
                                %>
                                <option value="<%= r.getCodigo()%>" selected="true"><%= r.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= r.getCodigo()%>"><%= r.getNombre()%></option>
                                <%}}%>
                            </select>
                        </div>
                            
                        <div class="col-5">
                            <label for="cboSexo" class="form-label">Sexo:</label>
                            <select class="form-select" id="cboSexo" name="cboSexo">
                                <option value="0">Seleccione</option>
                                <%
                                    for (Sexo s : sexos) {
                                        if(s.getCodigo()==empleado.getSexo().getCodigo()){
                                %>
                                <option value="<%= s.getCodigo()%>" selected="true"><%= s.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= s.getCodigo()%>"><%= s.getNombre()%></option>
                                <%}}%>
                            </select>
                        </div>
                            
                        <div class="col-5">
                            <label for="cboDocumento" class="form-label">Tipo Documento:</label>
                            <select class="form-select" id="cboDocumento" name="cboDocumento">
                                <option value="0">Seleccione</option>
                                <%
                                    for (TipoDocumento t : tipodocumentos) {
                                        if(t.getCodigo()==empleado.getTipodocumento().getCodigo()){
                                %>
                                <option value="<%= t.getCodigo()%>" selected="true"><%= t.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= t.getCodigo()%>"><%= t.getNombre()%></option>
                                <%}}%>
                            </select>
                        </div>

                        <div class="col-5">
                            <label for="" class="form-label">Estado:</label>
                            <div class="mb-3 form-check">
                                <% if(empleado.getEstado()){%>
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" value="true" checked="true">
                                <%}else{%>
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" checked="false">
                                <%}%>
                                <label class="form-check-label" for="chkEst">Habilitado</label>
                            </div>
                        </div>

                        <button type="submit" class="btn btn-success">Actualizar</button>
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
