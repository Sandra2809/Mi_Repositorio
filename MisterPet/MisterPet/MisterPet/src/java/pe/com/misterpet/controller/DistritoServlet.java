package pe.com.misterpet.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.util.List;
import pe.com.misterpet.dao.DistritoDAO;
import pe.com.misterpet.dao.impl.DistritoDAOImpl;
import pe.com.misterpet.model.Distrito;
import pe.com.misterpet.util.StringManager;


@WebServlet(name = "DistritoServlet", urlPatterns = {"/DistritoServlet"})
public class DistritoServlet extends HttpServlet {

    private DistritoDAO daodis;
    private int cod = 0;
    private String nom = "";
    private boolean est = false;

    @Override
    public void init() throws ServletException {
        super.init();
        daodis = new DistritoDAOImpl();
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
                    request.getRequestDispatcher("/Distritos/frmRegistrarDistrito.jsp").forward(request, response);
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
            System.getLogger(DistritoServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

    private void findAllCustom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Distrito> distritos = daodis.findAllCustom();
        request.setAttribute("distritos", distritos);
        request.getRequestDispatcher("/Distritos/frmListarDistrito.jsp")
                .forward(request, response);
    }

    private void findAll(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Distrito> distritos = daodis.findAll();
        request.setAttribute("distritos", distritos);
        request.getRequestDispatcher("/Distritos/frmHabilitarDistrito.jsp")
                .forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));

        Distrito obj = new Distrito();
        obj.setNombre(nom);
        obj.setEstado(est);

        boolean res = daodis.add(obj);

        if (res == true) {
            response.sendRedirect("DistritoServlet");
        } else {
            response.sendRedirect("DistritoServlet?accion=registro");
        }
    }

    private void find(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Distrito obj = daodis.findById(id);

        request.setAttribute("distrito", obj);
        request.getRequestDispatcher("/Distritos/frmActualizarDistrito.jsp").forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {

        cod = Integer.parseInt(request.getParameter("txtCod"));
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));

        Distrito obj = new Distrito();
        obj.setCodigo(cod);
        obj.setNombre(nom);
        obj.setEstado(est);

        boolean res = daodis.update(obj);

        if (res == true) {
            response.sendRedirect("DistritoServlet");
        } else {
            response.sendRedirect("DistritoServlet?accion=actualiza&id=" + obj.getCodigo());
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {

        cod = Integer.parseInt(request.getParameter("id"));
        Distrito obj = new Distrito();
        obj.setCodigo(cod);

        boolean res = daodis.delete(obj);

        if (res == true) {
            response.sendRedirect("DistritoServlet");
        }
    }

    private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {

        cod = Integer.parseInt(request.getParameter("id"));
        Distrito obj = new Distrito();
        obj.setCodigo(cod);

        boolean res = daodis.enable(obj);

        if (res == true) {
            response.sendRedirect("DistritoServlet?accion=habilita");
        }
    }

    private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {

        cod = Integer.parseInt(request.getParameter("id"));
        Distrito obj = new Distrito();
        obj.setCodigo(cod);

        boolean res = daodis.disable(obj);

        if (res == true) {
            response.sendRedirect("DistritoServlet?accion=habilita");
        }
    }

}
