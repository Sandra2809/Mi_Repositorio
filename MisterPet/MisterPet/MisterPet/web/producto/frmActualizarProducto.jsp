<%@page import="pe.com.misterpet.model.TipoMascota"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="pe.com.misterpet.model.Marca"%>
<%@page import="pe.com.misterpet.model.Categoria"%>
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
        <title>Actualizacion de Producto</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <%
            List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
            List<Marca> marcas = (List<Marca>) request.getAttribute("marcas");
            List<TipoMascota> tipomascotas = (List<TipoMascota>) request.getAttribute("tipomascotas");
            Producto producto = (Producto) request.getAttribute("productos");
        %>
        <div class="container">

            <!-- Inicio del Card -->

            <div class="card">
                <div class="card-header">
                    <h1>Actualizacion de Productos</h1>
                </div>
                <div class="card-body">

                    <!-- Inicio del Formulario -->

                    <form method="post" action="ProductoServlet?accion=actualizar" accept-charset="UTF-8">
                        <div class="col-5">
                            <label for="txtCod" class="form-label">Codigo:</label>
                            <input type="text" class="form-control" id="txtCod" name="txtCod" readonly value="<%= producto.getCodigo() %>">
                        </div>
                        <div class="col-5">
                            <label for="txtNom" class="form-label">Nombre:</label>
                            <input type="text" class="form-control" id="txtNom" name="txtNom" value="<%= producto.getNombre() %>">
                        </div>
                        <div class="col-5">
                            <label for="txtDes" class="form-label">Descripcion:</label>
                            <textarea class="form-control" id="txtDes" name="txtDes"><%= producto.getDescripcion() %></textarea>
                        </div>
                        <div class="col-5">
                            <label for="txtPre" class="form-label">Precio:</label>
                            <input type="text" class="form-control" id="txtPre" name="txtPre" value="<%= producto.getPrecio() %>">
                        </div>
                        <div class="col-5">
                            <label for="txtCan" class="form-label">Cantidad:</label>
                            <input type="text" class="form-control" id="txtCan" name="txtCan" value="<%= producto.getCantidad() %>">
                        </div>
                        <div class="col-5">
                            <label for="txtCan" class="form-label">Fecha de Ingreso:</label>
                            <%
                                SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
                                String fechaformateada="";
                                if(producto.getFechaingreso()!=null){
                                    fechaformateada=sdf.format(producto.getFechaingreso());
                                }
                            %>
                            <input type="date" class="form-control" id="txtFec" name="txtFec" value="<%= fechaformateada%>">
                        </div>
                        <div class="col-5">
                            <label for="cboMarca" class="form-label">Marca:</label>
                            <select class="form-select" id="cboMarca" name="cboMarca" >
                                <option value="0">Selecciona una marca</option>
                                <%
                                    for (Marca mar : marcas) {
                                        if(mar.getCodigo()==producto.getMarca().getCodigo()){
                                %>
                                <option value="<%= mar.getCodigo()%>" selected="true"><%= mar.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= mar.getCodigo()%>"><%= mar.getNombre()%></option>
                                <%}
                                    }%>
                            </select>
                        </div>
                        <div class="col-5">
                            <label for="cboCategoria" class="form-label">Categoria:</label>
                            <select class="form-select" id="cboCategoria" name="cboCategoria" >
                                <option value="0">Selecciona una categoria</option>
                                <%
                                    for (Categoria cat : categorias) {
                                        if(cat.getCodigo()==producto.getCategoria().getCodigo()){
                                %>
                                <option value="<%= cat.getCodigo()%>" selected="true"><%= cat.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= cat.getCodigo()%>"><%= cat.getNombre()%></option>
                                <%}
                                    }%>
                            </select>
                        </div>
                        <div class="col-5">
                            <label for="cboTipoMascota" class="form-label">Tipo de Mascota:</label>
                            <select class="form-select" id="cboTipoMascota" name="cboTipoMascota" >
                                <option value="0">Selecciona un tipo de mascota</option>
                                <%
                                    for (TipoMascota tipm : tipomascotas) {
                                        if(tipm.getCodigo()==producto.getTipomascota().getCodigo()){
                                %>
                                <option value="<%= tipm.getCodigo()%>" selected="true"><%= tipm.getNombre()%></option>
                                <% }else{%>
                                <option value="<%= tipm.getCodigo()%>"><%= tipm.getNombre()%></option>
                                <%}
                                    }%>
                            </select>
                        </div>    

                        <div class="col-5">
                            <label for="" class="form-label">Estado:</label>
                            <div class="mb-3 form-check">
                                <% if(producto.getEstado()) { %>
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" value="true" checked="true">
                                <%} else{%>
                                <input type="checkbox" class="form-check-input" id="chkEst" name="chkEst" checked="false">
                                <%}%>
                                <label class="form-check-label" for="chkEst">Habilitado</label>
                            </div>
                        </div>
                        <button type="submit" class="btn btn-success">Actualizar</button>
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
