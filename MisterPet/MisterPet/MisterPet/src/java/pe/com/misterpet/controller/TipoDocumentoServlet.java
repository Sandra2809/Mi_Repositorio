/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pe.com.misterpet.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.util.List;
import pe.com.misterpet.dao.TipoDocumentoDAO;
import pe.com.misterpet.dao.impl.TipoDocumentoDAOImpl;
import pe.com.misterpet.model.TipoDocumento;
import pe.com.misterpet.util.StringManager;


@WebServlet(name = "TipoDocumentoServlet", urlPatterns = {"/TipoDocumentoServlet"})
public class TipoDocumentoServlet extends HttpServlet {

    private TipoDocumentoDAO daotipd;
    private int cod = 0;
    private String nom = "";
    private boolean est = false;

    @Override
    public void init() throws ServletException {
        super.init();
        daotipd = new TipoDocumentoDAOImpl();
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
                    request.getRequestDispatcher("/tipodocumento/frmRegistrarTipoDocumento.jsp").forward(request, response);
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
            System.getLogger(TipoDocumentoServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

    private void findAllCustom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<TipoDocumento> tipodocumentos = daotipd.findAllCustom();
        request.setAttribute("tipodocumentos", tipodocumentos);
        request.getRequestDispatcher("/tipodocumento/frmListarTipoDocumento.jsp")
                .forward(request, response);

    }

    private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<TipoDocumento> tipodocumentos = daotipd.findAll();
        request.setAttribute("tipodocumentos", tipodocumentos);
        request.getRequestDispatcher("/tipodocumento/frmHabilitarTipoDocumento.jsp")
                .forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));
        TipoDocumento obj = new TipoDocumento();
        obj.setNombre(nom);
        obj.setEstado(est);
        boolean res = daotipd.add(obj);
        if (res == true) {
            response.sendRedirect("TipoDocumentoServlet");
        } else {
            response.sendRedirect("TipoDocumentoServlet?accion=registro");
        }
    }

    private void find(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        TipoDocumento obj = daotipd.findById(id);
        request.setAttribute("tipodocumentos", obj);
        request.getRequestDispatcher("/tipodocumento/frmActualizarTipoDocumento.jsp").forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        cod=Integer.parseInt(request.getParameter("txtCod"));
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));
        TipoDocumento obj = new TipoDocumento();
        obj.setCodigo(cod);
        obj.setNombre(nom);
        obj.setEstado(est);
        boolean res = daotipd.update(obj);
        if (res == true) {
            response.sendRedirect("TipoDocumentoServlet");
        } else {
            response.sendRedirect("TipoDocumentoServlet?accion=actualiza&id=" + obj.getCodigo());
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod=Integer.parseInt(request.getParameter("id"));
        TipoDocumento obj=new TipoDocumento();
        obj.setCodigo(cod);
        boolean res=daotipd.delete(obj);
        if(res==true){
            response.sendRedirect("TipoDocumentoServlet");
        }
    }

    private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod=Integer.parseInt(request.getParameter("id"));
        TipoDocumento obj=new TipoDocumento();
        obj.setCodigo(cod);
        boolean res=daotipd.enable(obj);
        if(res==true){
            response.sendRedirect("TipoDocumentoServlet?accion=habilita");
        }
    }

    private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod=Integer.parseInt(request.getParameter("id"));
        TipoDocumento obj=new TipoDocumento();
        obj.setCodigo(cod);
        boolean res=daotipd.disable(obj);
        if(res==true){
            response.sendRedirect("TipoDocumentoServlet?accion=habilita");
        }
    }

}
