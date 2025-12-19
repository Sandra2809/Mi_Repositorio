<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page import="pe.com.misterpet.model.RegistroCompra"%>
<%@page import="pe.com.misterpet.model.Producto"%>
<%@page import="java.util.ArrayList"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
<%@page import="pe.com.misterpet.model.Proveedor"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    HttpSession sesion = request.getSession();
    List<Empleado> empleados = new ArrayList<>();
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
    <title>Registro de Compra</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <script>
        function agregarfila() {
            var table = document.getElementById("TbDetalleCompra");
            var selectOriginal = document.querySelector('select[name="productos[]"]');
            var selectClonado = selectOriginal.cloneNode(true);
            selectClonado.selectedIndex = 0;
            selectClonado.setAttribute("onchange", "actualizarprecio(this)");

            var newRow = table.insertRow(-1);
            newRow.innerHTML = `
                <td><input type="text" class="form-control" name="codigo[]" readonly></td>
                <td></td>
                <td><input type="text" class="form-control" name="precio[]" readonly></td>
                <td><input type="number" min="1" class="form-control" name="cantidad[]" required></td>
                <td><button type="button" onclick="eliminarfila(this)" class="btn btn-danger">Eliminar</button></td>
            `;
            newRow.cells[1].appendChild(selectClonado);
        }

        function eliminarfila(btn) {
            var tbody = document.querySelector("#TbDetalleCompra tbody");
            if (tbody.rows.length > 1) {
                btn.closest("tr").remove();
            } else {
                alert("Debe existir al menos un producto");
            }
        }

        function actualizarprecio(select) {
            var option = select.options[select.selectedIndex];
            var precio = option.getAttribute("data-precio");
            var codigo = option.value;

            var fila = select.closest("tr");
            fila.querySelector('input[name="precio[]"]').value = precio || "";
            fila.querySelector('input[name="codigo[]"]').value = codigo || "";
        }
        
 
        document.addEventListener("DOMContentLoaded", function() {
            // Obtener el selector de la primera fila
            var firstSelect = document.getElementById("firstProduct");
            
            // Si el selector existe y su valor no es "Seleccione" (vacío), actualizar precio.
            if (firstSelect && firstSelect.value !== "") {
                actualizarprecio(firstSelect);
            }
        });
        // =========================================================
    </script>
</head>

<body>
<%
    List<Proveedor> proveedores = (List<Proveedor>) request.getAttribute("proveedores");
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    int numero = (int) request.getAttribute("numero");
%>

<div class="container mt-4">
    <div class="card">
        <div class="card-header">
            <h3>Registro de Compra</h3>
        </div>

        <div class="card-body">
            <form action="RegistroCompraServlet" method="post">
                <input type="hidden" name="accion" value="registrar">

                <div class="mb-3">
                    <label>Número</label>
                    <input class="form-control" name="txtNum" value="<%=numero%>" readonly>
                </div>

                <div class="mb-3">
                    <label>Empleado</label>
                    <input type="hidden" name="txtCodEmp" value="<%=empleados.get(0).getCodigo()%>">
                    <input class="form-control" value="<%=empleados.get(0).getNombre()%> <%=empleados.get(0).getApellidopaterno()%>" readonly>
                </div>

                <div class="mb-3">
                    <label>Proveedor</label>
                    <select class="form-select" name="cboProveedor" required>
                        <option value="">Seleccione</option>
                        <c:forEach items="${proveedores}" var="p">
                            <option value="${p.codigo}">${p.nombre}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
    <label class="form-label">Estado</label><br>
    <div class="form-check form-check-inline">
        <input class="form-check-input" type="checkbox" 
               name="chkEst" id="chkEst" checked>
        <label class="form-check-label" for="chkEst">
            Habilitado
        </label>
    </div>
</div>

                <hr>
                <h5>Detalle de Compra</h5>

                <button type="button" class="btn btn-dark mb-2" onclick="agregarfila()">Agregar Producto</button>

                <table class="table table-bordered" id="TbDetalleCompra">
                    <thead class="table-dark">
                        <tr>
                            <th>Código</th>
                            <th>Producto</th>
                            <th>Precio</th>
                            <th>Cantidad</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><input class="form-control" name="codigo[]" readonly></td>
                            <td>
<select class="form-select" name="productos[]" onchange="actualizarprecio(this)" required **id="firstProduct"**>                                    <option value="">Seleccione</option>
                                    <c:forEach items="${productos}" var="prod">
                                        <option value="${prod.codigo}" data-precio="${prod.precio}">
                                            ${prod.nombre}
                                        </option>
                                    </c:forEach>
                                </select>
                            </td>
                            <td><input class="form-control" name="precio[]" readonly></td>
                            <td><input class="form-control" name="cantidad[]" type="number" min="1" required></td>
                            <td>
                                <button type="button" onclick="eliminarfila(this)" class="btn btn-danger">X</button>
                            </td>
                        </tr>
                    </tbody>
                </table>

                <button type="submit" class="btn btn-primary">Registrar Compra</button>
                <a href="RegistroCompraServlet?accion=regresar" class="btn btn-secondary">Regresar</a>
            </form>
        </div>
    </div>
</div>

</body>
</html>
