<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="pe.com.misterpet.model.TipoMascota"%>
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
        <title>Actualizacion de Tipo de mascota</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            TipoMascota tipomascotas=(TipoMascota)request.getAttribute("tipomascotas");
            %>
        <div class="container">
            <div class="card">
                <div class="card-header">
                    <h1>Actualizacion de tipo de mascota</h1>
                </div>
                <div class="card-body">
                    <form method="post" action="TipoMascotaServlet?accion=actualizar" accept-charset="UTF-8">
                        <div class="col-12">
                            <label for="txtCod" class="form-label">Codigo:</label>
                            <input type="text" class="form-control" id="txtCod" name="txtCod" readonly value="<%= tipomascotas.getCodigo()%>">
                        </div>
                        <div class="col-12">
                            <label for="txtNom" class="form-label">Nombre:</label>
                            <input type="text" class="form-control" id="txtNom" name="txtNom" value="<%= tipomascotas.getNombre()%>">
                        </div>
                        <div class="col-5">
                            <label for="exampleInputEmail1" class="form-label">Estado:</label>
                            <div class="mb-3 form-check">
                                <% if(tipomascotas.getEstado()==true) {%>
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" checked="true" value="true">
                                <%}else{%>
                                <input type="checkbox" class="form-check-input" id="chkEst" checked="false">
                                <%}%>
                                <label class="form-check-label" for="chkEst">Habilitado</label>
                            </div>
                        </div>
                        <button type="submit" class="btn btn-success">Actualizar</button>
                        <a href="TipoMascotaServlet?accion=regresar" class="btn btn-dark">Regresar</a>
                    </form>
                </div>
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </body>
</html>
