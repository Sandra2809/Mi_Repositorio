package pe.com.misterpet.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import pe.com.misterpet.dao.CategoriaDAO;
import pe.com.misterpet.dao.MarcaDAO;
import pe.com.misterpet.dao.ProductoDAO;
import pe.com.misterpet.dao.TipoMascotaDAO;
import pe.com.misterpet.dao.impl.CategoriaDAOImpl;
import pe.com.misterpet.dao.impl.MarcaDAOImpl;
import pe.com.misterpet.dao.impl.ProductoDAOImpl;
import pe.com.misterpet.dao.impl.TipoMascotaDAOImpl;
import pe.com.misterpet.model.Categoria;
import pe.com.misterpet.model.Marca;
import pe.com.misterpet.model.Producto;
import pe.com.misterpet.model.TipoMascota;
import pe.com.misterpet.util.StringManager;


@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    private ProductoDAO daopro;
    private CategoriaDAO daocat;
    private MarcaDAO daomar;
    private TipoMascotaDAO daotipm;

    private int cod = 0, can = 0, codcat = 0, codmar = 0, codtipm = 0;
    private String nom = "", des = "";
    private double pre = 0;
    private Date fec;
    private boolean est = false;

    @Override
    public void init() throws ServletException {
        super.init();
        daopro = new ProductoDAOImpl();
        daocat = new CategoriaDAOImpl();
        daomar = new MarcaDAOImpl();
        daotipm = new TipoMascotaDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String accion = request.getParameter("accion");
            if (accion == null) {
                accion = "listar";
            }
            switch (accion) {
                case "registro":
                    List<Marca> marcas = daomar.findAllCustom();
                    List<Categoria> categorias = daocat.findAllCustom();
                    List<TipoMascota> tipomascotas = daotipm.findAllCustom();
                    request.setAttribute("marcas", marcas);
                    request.setAttribute("categorias", categorias);
                    request.setAttribute("tipomascotas", tipomascotas);
                    request.getRequestDispatcher("/producto/frmRegistrarProducto.jsp")
                            .forward(request, response);
                    break;
                case "actualiza":
                    find(request, response);
                    break;
                case "habilita":
                    findAll(request, response);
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
                    findAllCustom(request, response);
                    break;
                case "menu":
                    request.getRequestDispatcher("frmMenuPrincipal.jsp")
                            .forward(request, response);
                    break;
                default:
                    findAllCustom(request, response);
                    break;
            }
        } catch (ServletException | IOException ex) {
            System.out.println("Error: " + ex.toString());
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String accion = request.getParameter("accion");
            switch (accion) {
                case "registrar":
                    request.setCharacterEncoding("UTF-8");
                    response.setContentType("text/html; charset=UTF-8");
                    add(request, response);
                    break;
                case "actualizar":
                    update(request, response);
                    break;
                case "regresar":
                    findAllCustom(request, response);
                    break;
                default:
                    findAllCustom(request, response);
                    break;
            }
        } catch (UnsupportedEncodingException ex) {
            System.out.println("Error: " + ex.toString());
        } catch (Exception ex) {
            Logger.getLogger(ProductoServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void findAllCustom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Producto> productos = daopro.findAllCustom();
        request.setAttribute("productos", productos);
        request.getRequestDispatcher("/producto/frmListarProducto.jsp")
                .forward(request, response);
    }

    private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Producto> productos = daopro.findAll();
        request.setAttribute("productos", productos);
        request.getRequestDispatcher("/producto/frmHabilitarProducto.jsp")
                .forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        des = StringManager.convertUTF8(request.getParameter("txtDes"));
        pre = Double.parseDouble(request.getParameter("txtPre"));
        can = Integer.parseInt(request.getParameter("txtCan")); 
        String fecha = request.getParameter("txtFec");
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        fec = formato.parse(fecha);
        codcat = Integer.parseInt(request.getParameter("cboCategoria"));
        codmar = Integer.parseInt(request.getParameter("cboMarca"));
        codtipm = Integer.parseInt(request.getParameter("cboTipoMascota"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));
        
        Producto obj = new Producto();
        Categoria objcat = new Categoria();
        Marca objmar = new Marca();
        TipoMascota objtipm = new TipoMascota();
        
        obj.setNombre(nom);
        obj.setDescripcion(des);
        obj.setPrecio(pre);
        obj.setCantidad(can);
        obj.setFechaingreso(fec);
        
        objcat.setCodigo(codcat);
        obj.setCategoria(objcat);
        
        objmar.setCodigo(codmar);
        obj.setMarca(objmar);
        
        objtipm.setCodigo(codtipm);
        obj.setTipomascota(objtipm);

        obj.setEstado(est);

        boolean res = daopro.add(obj);

        if (res == true) {
            response.sendRedirect("ProductoServlet");
        } else {
            response.sendRedirect("ProductoServlet?accion=registro");
        }
    }

    private void find(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        List<Categoria> categorias=daocat.findAllCustom();
        List<Marca> marcas=daomar.findAllCustom();
        List<TipoMascota> tipomascotas=daotipm.findAllCustom();
        Producto obj = daopro.findById(id);
        request.setAttribute("categorias", categorias);
        request.setAttribute("marcas", marcas);
        request.setAttribute("tipomascotas", tipomascotas);
        request.setAttribute("productos", obj);
        request.getRequestDispatcher("/producto/frmActualizarProducto.jsp").forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        cod=Integer.parseInt(request.getParameter("txtCod"));
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        des = StringManager.convertUTF8(request.getParameter("txtDes"));
        pre = Double.parseDouble(request.getParameter("txtPre"));
        can = Integer.parseInt(request.getParameter("txtCan")); 
        String fecha = request.getParameter("txtFec");
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        fec = formato.parse(fecha);
        codcat = Integer.parseInt(request.getParameter("cboCategoria"));
        codmar = Integer.parseInt(request.getParameter("cboMarca"));
        codtipm = Integer.parseInt(request.getParameter("cboTipoMascota"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));
        
        Producto obj = new Producto();
        Categoria objcat = new Categoria();
        Marca objmar = new Marca();
        TipoMascota objtipm = new TipoMascota();
        
        obj.setCodigo(cod);
        obj.setNombre(nom);
        obj.setDescripcion(des);
        obj.setPrecio(pre);
        obj.setCantidad(can);
        obj.setFechaingreso(fec);
        
        objcat.setCodigo(codcat);
        obj.setCategoria(objcat);
        
        objmar.setCodigo(codmar);
        obj.setMarca(objmar);
        
        objtipm.setCodigo(codtipm);
        obj.setTipomascota(objtipm);

        obj.setEstado(est);

        boolean res = daopro.update(obj);

        if (res == true) {
            response.sendRedirect("ProductoServlet");
        } else {
            response.sendRedirect("ProductoServlet?accion=actualiza&id="+cod);
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Producto obj = new Producto();
        obj.setCodigo(cod);
        boolean res = daopro.delete(obj);
        if (res == true) {
            response.sendRedirect("ProductoServlet");
        }
    }

    private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Producto obj = new Producto();
        obj.setCodigo(cod);
        boolean res = daopro.enable(obj);
        if (res == true) {
            response.sendRedirect("ProductoServlet?accion=habilita");
        }
    }

    private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Producto obj = new Producto();
        obj.setCodigo(cod);
        boolean res = daopro.delete(obj);
        if (res == true) {
            response.sendRedirect("ProductoServlet?accion=habilita");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
