package pe.com.misterpet.controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.List;
import pe.com.misterpet.dao.EmpleadoDAO;
import pe.com.misterpet.dao.ProductoDAO;
import pe.com.misterpet.dao.ProveedorDAO;
import pe.com.misterpet.dao.RegistroCompraDAO;
import pe.com.misterpet.dao.impl.EmpleadoDAOImpl;
import pe.com.misterpet.dao.impl.ProductoDAOImpl;
import pe.com.misterpet.dao.impl.ProveedorDAOImpl;
import pe.com.misterpet.dao.impl.RegistroCompraDAOImpl;
import pe.com.misterpet.model.DetalleRegistroCompra;
import pe.com.misterpet.model.Empleado;
import pe.com.misterpet.model.Producto;
import pe.com.misterpet.model.Proveedor;
import pe.com.misterpet.model.RegistroCompra;

@WebServlet(name = "RegistroCompraServlet", urlPatterns = {"/RegistroCompraServlet"})
public class RegistroCompraServlet extends HttpServlet {

    private RegistroCompraDAO daoregcom;
    private EmpleadoDAO daoemp;
    private ProveedorDAO daoprov;
    private ProductoDAO daopro;
    //declarar variables
    private int num = 0, codemp = 0, codprov = 0;
    private boolean est = false;

    //generamos el metodo init
    @Override
    public void init() throws ServletException {
        super.init();
        daoregcom = new RegistroCompraDAOImpl();
        daoemp = new EmpleadoDAOImpl();
        daoprov = new ProveedorDAOImpl();
        daopro = new ProductoDAOImpl();
    }

//    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        response.setContentType("text/html;charset=UTF-8");
//        try (PrintWriter out = response.getWriter()) {
//            /* TODO output your page here. You may use following sample code. */
//            out.println("<!DOCTYPE html>");
//            out.println("<html>");
//            out.println("<head>");
//            out.println("<title>Servlet RegistroCompraServlet</title>");
//            out.println("</head>");
//            out.println("<body>");
//            out.println("<h1>Servlet RegistroCompraServlet at " + request.getContextPath() + "</h1>");
//            out.println("</body>");
//            out.println("</html>");
//        }
//    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //controlamos los errores
        try {
            //creamos una variable para poder capturar la accion
            String accion = request.getParameter("accion");
            //evaluamos el valor de la accion
            if (accion == null) {
                accion = "listar";
            }
            //evaluamos la accion
            switch (accion) {
                //rutas
               case "registro":
    List<Proveedor> proveedores = daoprov.findAllCustom();
    
    // ← AQUÍ CARGAMOS LOS PRODUCTOS
    List<Producto> productos = daopro.findAllCustom();
    
    
    int siguiente = daoregcom.setNumber();

    request.setAttribute("proveedores", proveedores);
    request.setAttribute("productos", productos);  // ← esta línea ya la tienes o la agregaste antes
    request.setAttribute("numero", siguiente);
    request.getRequestDispatcher("/registrocompra/frmRegistroCompra.jsp")
            .forward(request, response);
    break;
                case "actualiza":
                    find(request, response);
                    break;
                //acciones
                case "eliminar":
                    delete(request, response);
                    break;
                case "habilitar":
                    enable(request, response);
                    break;
                case "deshabilitar":
                    disable(request, response);
                    break;
                case "regresar":
                    findAll(request, response);
                    break;
                case "menu":
                    request.getRequestDispatcher("frmMenuPrincipal.jsp")
                            .forward(request, response);
                    break;
                default:
                    findAll(request, response);
                    break;
            }
        } catch (ServletException | IOException ex) {
            System.out.println("Error: " + ex.toString());
        }

    }

 @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {


    request.setCharacterEncoding("UTF-8");
    response.setContentType("text/html; charset=UTF-8");

    try {
        String accion = request.getParameter("accion"); // ✔ ahora sí

        switch (accion) {
            case "registrar":
                add(request, response);
                break;

            case "actualizar":
                update(request, response);
                break;

            case "regresar":
                findAll(request, response);
                break;

            default:
                findAll(request, response);
                break;
        }
    } catch (Exception ex) {
        System.out.println("Error: " + ex.toString());
    }
}


    private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<RegistroCompra> registrocompras = daoregcom.findAll();
        request.setAttribute("registrocompras", registrocompras);
        request.getRequestDispatcher("/registrocompra/frmListarRegistroCompra.jsp")
                .forward(request, response);
    }

private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {

    // ================== CABECERA ==================
    int codEmpleado = Integer.parseInt(request.getParameter("txtCodEmp"));
    int codProveedor = Integer.parseInt(request.getParameter("cboProveedor"));
    boolean estado = request.getParameter("chkEst") != null;

    LocalDateTime fecha = LocalDateTime.now();

    Empleado empleado = new Empleado();
    empleado.setCodigo(codEmpleado);

    Proveedor proveedor = new Proveedor();
    proveedor.setCodigo(codProveedor);

    RegistroCompra regCompra = new RegistroCompra();
    regCompra.setFecha(fecha);
    regCompra.setEstado(estado);
    regCompra.setEmpleado(empleado);
    regCompra.setProveedor(proveedor);

    boolean cabeceraOk = daoregcom.add(regCompra);
    if (!cabeceraOk) {
        response.sendRedirect("RegistroCompraServlet?accion=registro&error=cabecera");
        return;
    }

    // ================== DETALLES ==================
    String[] productos = request.getParameterValues("productos[]");
    String[] precios = request.getParameterValues("precio[]");
    String[] cantidades = request.getParameterValues("cantidad[]");

    if (productos != null) {

        for (int i = 0; i < productos.length; i++) {

            if (productos[i] == null || productos[i].isEmpty()) {
                continue;
            }

            DetalleRegistroCompra detalle = new DetalleRegistroCompra();
            detalle.setRegistrocompra(regCompra);
            detalle.setPrecio(Double.parseDouble(precios[i]));
            detalle.setCantidad(Integer.parseInt(cantidades[i]));

            Producto producto = new Producto();
            producto.setCodigo(Integer.parseInt(productos[i]));
            detalle.setProducto(producto);

            daoregcom.addDetails(detalle);
        }
    }



    response.sendRedirect("RegistroCompraServlet");
}

    private void find(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        int id = Integer.parseInt(request.getParameter("id"));
//        List<Categoria> categorias=daocat.findAllCustom();
//        List<Marca> marcas=daomar.findAllCustom();
//        Producto obj = daopro.findById(id);
//        //enviamos los datos por una variable
//        request.setAttribute("categorias", categorias);
//        request.setAttribute("marcas", marcas);
//        request.setAttribute("productos", obj);
//        //redireccionamos al formulario de actualizar
//        request.getRequestDispatcher("/producto/frmActualizarProducto.jsp").forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {
//        //PrintWriter out = response.getWriter();
//        //out.println("Prueba");
//        request.setCharacterEncoding("UTF-8");
//        response.setContentType("text/html; charset=UTF8");
//        //capturamos valores
//        cod=Integer.parseInt(request.getParameter("txtCod"));
//        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
//        des = StringManager.convertUTF8(request.getParameter("txtDes"));
//        pre = Double.parseDouble(request.getParameter("txtPre"));
//        can = Integer.parseInt(request.getParameter("txtCan")); 
//        String fecha = request.getParameter("txtFec");
//        SimpleDateFormat formato=new SimpleDateFormat("yyyy-MM-dd");
//        fec=formato.parse(fecha);
//        codcat = Integer.parseInt(request.getParameter("cboCategoria"));
//        codmar = Integer.parseInt(request.getParameter("cboMarca"));
//        est = Boolean.parseBoolean(request.getParameter("chkEst"));
//        //out.println(est);
//        
//        //creamos un objetos de las clases
//        Producto obj=new Producto();
//        Categoria objcat = new Categoria();
//        Marca objmar=new Marca();
//        //le asignamos los valores al objeto
//        obj.setCodigo(cod);
//        obj.setNombre(nom);
//        obj.setDescripcion(des);
//        obj.setPrecio(pre);
//        obj.setCantidad(can);
//        obj.setFechaingreso(fec);
//        
//        //para las claves foranes
//        objcat.setCodigo(codcat);
//        obj.setCategoria(objcat);
//        
//        objmar.setCodigo(codmar);
//        obj.setMarca(objmar);
//
//        obj.setEstado(est);
//
//        boolean res = daopro.update(obj);
//        //out.println("Prueba 2");
//        //out.println(res);
//
//        if (res == true) {
//            response.sendRedirect("ProductoServlet");
//        } else {
//            response.sendRedirect("ProductoServlet?accion=actualiza&id="+cod);
//        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        cod = Integer.parseInt(request.getParameter("id"));
//        RegistroCompra obj = new RegistroCompra();
//        obj.setCodigo(cod);
//        boolean res = daoregcom.delete(obj);
//        if (res == true) {
//            response.sendRedirect("RegistroCompraServlet");
//        }
    }

  private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {

    int num = Integer.parseInt(request.getParameter("num"));

    RegistroCompra obj = new RegistroCompra();
    obj.setNumero(num);

    daoregcom.enable(obj);

    response.sendRedirect("RegistroCompraServlet");
}



  private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {

    int num = Integer.parseInt(request.getParameter("num"));

    RegistroCompra obj = new RegistroCompra();
    obj.setNumero(num);

    daoregcom.disable(obj);

    response.sendRedirect("RegistroCompraServlet");
}



    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
