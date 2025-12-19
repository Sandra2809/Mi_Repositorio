package pe.com.misterpet.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.util.List;
import pe.com.misterpet.dao.CategoriaDAO;
import pe.com.misterpet.dao.impl.CategoriaDAOImpl;
import pe.com.misterpet.model.Categoria;
import pe.com.misterpet.util.StringManager;


@WebServlet(name = "CategoriaServlet", urlPatterns = {"/CategoriaServlet"})
public class CategoriaServlet extends HttpServlet {

    private CategoriaDAO daocat;
    private int cod = 0;
    private String nom = "";
    private boolean est = false;

    @Override
    public void init() throws ServletException {
        super.init();
        daocat = new CategoriaDAOImpl();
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
                    request.getRequestDispatcher("/categoria/frmRegistrarCategoria.jsp").forward(request, response);
                    break;
                case "actualiza":
                    find(request, response);
                    break;
                case "habilita":
                    findAll(request, response);
                    break;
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
                    request.getRequestDispatcher("frmMenuPrincipal.jsp").forward(request, response);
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
            System.getLogger(CategoriaServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

    private void findAllCustom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Categoria> categorias = daocat.findAllCustom();
        request.setAttribute("categorias", categorias);
        request.getRequestDispatcher("/categoria/frmListarCategoria.jsp")
                .forward(request, response);

    }

    private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categoria> categorias = daocat.findAll();
        request.setAttribute("categorias", categorias);
        request.getRequestDispatcher("/categoria/frmHabilitarCategoria.jsp")
                .forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));
        Categoria obj = new Categoria();
        obj.setNombre(nom);
        obj.setEstado(est);
        boolean res = daocat.add(obj);
        if (res == true) {
            response.sendRedirect("CategoriaServlet");
        } else {
            response.sendRedirect("CategoriaServlet?accion=registro");
        }
    }

    private void find(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Categoria obj = daocat.findById(id);
        request.setAttribute("categorias", obj);
        request.getRequestDispatcher("/categoria/frmActualizarCategoria.jsp").forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        cod=Integer.parseInt(request.getParameter("txtCod"));
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));
        Categoria obj = new Categoria();
        obj.setCodigo(cod);
        obj.setNombre(nom);
        obj.setEstado(est);
        boolean res = daocat.update(obj);
        if (res == true) {
            response.sendRedirect("CategoriaServlet");
        } else {
            response.sendRedirect("CategoriaServlet?accion=actualiza&id="+obj.getCodigo());
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod=Integer.parseInt(request.getParameter("id"));
        Categoria obj=new Categoria();
        obj.setCodigo(cod);
        boolean res=daocat.delete(obj);
        if(res==true){
            response.sendRedirect("CategoriaServlet");
        }
    }

    private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod=Integer.parseInt(request.getParameter("id"));
        Categoria obj=new Categoria();
        obj.setCodigo(cod);
        boolean res=daocat.enable(obj);
        if(res==true){
            response.sendRedirect("CategoriaServlet?accion=habilita");
        }
    }

    private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod=Integer.parseInt(request.getParameter("id"));
        Categoria obj=new Categoria();
        obj.setCodigo(cod);
        boolean res=daocat.disable(obj);
        if(res==true){
            response.sendRedirect("CategoriaServlet?accion=habilita");
        }
    }

}
