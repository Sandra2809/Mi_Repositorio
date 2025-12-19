<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.ArrayList"%>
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
  <title>Registro de Proveedor</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
  <div class="card">
    <div class="card-header"><h1>Registro de Proveedor</h1></div>
    <div class="card-body">

      <%
          List<Distrito> distritos = (List<Distrito>) request.getAttribute("distritos");
      %>

      <form action="ProveedorServlet?accion=registrar" method="post">
        <div class="col-5 mb-3">
          <label for="txtNom" class="form-label">Nombre del Proveedor</label>
          <input type="text" class="form-control" id="txtNom" name="txtNom" required>
        </div>

        <div class="col-5 mb-3">
          <label for="txtRep" class="form-label">Representante</label>
          <input type="text" class="form-control" id="txtRep" name="txtRep" required>
        </div>

        <div class="col-5 mb-3">
          <label for="txtRuc" class="form-label">RUC</label>
          <input type="text" class="form-control" id="txtRuc" name="txtRuc" required>
        </div>

        <div class="col-5 mb-3">
          <label for="txtDir" class="form-label">Dirección</label>
          <input type="text" class="form-control" id="txtDir" name="txtDir" required>
        </div>

        <div class="col-5 mb-3">
          <label for="txtTel" class="form-label">Teléfono</label>
          <input type="text" class="form-control" id="txtTel" name="txtTel" required>
        </div>

        <div class="col-5 mb-3">
          <label for="txtCel" class="form-label">Celular</label>
          <input type="text" class="form-control" id="txtCel" name="txtCel" required>
        </div>

        <div class="col-5 mb-3">
          <label for="txtCor" class="form-label">Correo</label>
          <input type="email" class="form-control" id="txtCor" name="txtCor" required>
        </div>

        <div class="col-5 mb-3">
          <label for="cboDistrito" class="form-label">Distrito</label>
          <select class="form-select" id="cboDistrito" name="cboDistrito" required>
            <option value="0">Selecciona un distrito</option>
            <% for(Distrito d : distritos){ %>
                <option value="<%=d.getCodigo()%>"><%=d.getNombre()%></option>
            <% } %>
          </select>
        </div>

        <div class="col-5 mb-3">
          <div class="form-check">
            <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" value="true" checked>
            <label class="form-check-label" for="chkEst">Habilitado</label>
          </div>
        </div>

        <button type="submit" class="btn btn-primary">Registrar</button>
        <a href="ProveedorServlet" class="btn btn-dark">Regresar</a>
      </form>

    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
