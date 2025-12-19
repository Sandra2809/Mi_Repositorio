<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Distrito"%>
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
        <title>Actualización de Distrito</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container mt-4">
            <div class="card">
                <div class="card-header"><h1>Actualización de Distrito</h1></div>
                <div class="card-body">

                    <%
                        Distrito d = (Distrito) request.getAttribute("distrito");
                        if (d == null) {
                            d = new Distrito();
                        }
                    %>

                    <form action="DistritoServlet" method="post">
                        <input type="hidden" name="accion" value="actualizar">

                        <div class="col-5 mb-3">
                            <label for="txtCod" class="form-label">Código</label>
                            <input type="text" class="form-control" id="txtCod" name="txtCod" 
                                   value="<%= d.getCodigo()%>" readonly>
                        </div>

                        <div class="col-5 mb-3">
                            <label for="txtNom" class="form-label">Nombre</label>
                            <input type="text" class="form-control" id="txtNom" name="txtNom" 
                                   value="<%= d.getNombre() == null ? "" : d.getNombre()%>" required>
                        </div>

                        <div class="col-5 mb-3">
                            <label class="form-label">Estado</label>
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" value="true"
                                       <%= (d.getEstado() != null && d.getEstado()) ? "checked" : ""%>>
                                <label class="form-check-label" for="chkEst">Habilitado</label>
                            </div>
                        </div>

                        <button type="submit" class="btn btn-success">Actualizar</button>
                        <a href="DistritoServlet" class="btn btn-dark">Regresar</a>
                    </form>

                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
