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
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import pe.com.misterpet.dao.DistritoDAO;
import pe.com.misterpet.dao.ProveedorDAO;
import pe.com.misterpet.dao.impl.DistritoDAOImpl;
import pe.com.misterpet.dao.impl.ProveedorDAOImpl;
import pe.com.misterpet.model.Distrito;
import pe.com.misterpet.model.Proveedor;
import pe.com.misterpet.util.StringManager;

/**
 *
 * @author PC
 */
@WebServlet(name = "ProveedorServlet", urlPatterns = {"/ProveedorServlet"})
public class ProveedorServlet extends HttpServlet {

    private ProveedorDAO daopro;
    private DistritoDAO daodis;

    private int cod = 0, coddis = 0;
    private String nom = "", rep = "", ruc = "", dir = "", tel = "", cel = "", cor = "";
    private boolean est = false;

    @Override
    public void init() throws ServletException {
        super.init();
        daopro = new ProveedorDAOImpl();
        daodis = new DistritoDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "registro":
                    List<Distrito> distritos = daodis.findAllCustom();
                    request.setAttribute("distritos", distritos);
                    request.getRequestDispatcher("/Proveedor/frmRegistrarProveedor.jsp")
                            .forward(request, response);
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
                default:
                    findAllCustom(request, response);
                    break;
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.toString());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String accion = request.getParameter("accion");
        try {
            switch (accion) {
                case "registrar":
                    add(request, response);
                    break;
                case "actualizar":
                    update(request, response);
                    break;
                default:
                    findAllCustom(request, response);
                    break;
            }
        } catch (Exception ex) {
            Logger.getLogger(ProveedorServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void findAllCustom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Proveedor> proveedores = daopro.findAllCustom();
        request.setAttribute("proveedores", proveedores);
        request.getRequestDispatcher("/Proveedor/frmListarProveedor.jsp")
                .forward(request, response);
    }

    private void findAll(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Proveedor> proveedores = daopro.findAll();
        request.setAttribute("proveedores", proveedores);
        request.getRequestDispatcher("/Proveedor/frmHabilitarProveedor.jsp")
                .forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        rep = StringManager.convertUTF8(request.getParameter("txtRep"));
        ruc = request.getParameter("txtRuc");
        dir = StringManager.convertUTF8(request.getParameter("txtDir"));
        tel = request.getParameter("txtTel");
        cel = request.getParameter("txtCel");
        cor = request.getParameter("txtCor");
        coddis = Integer.parseInt(request.getParameter("cboDistrito"));
        est = "true".equals(request.getParameter("chkEst"));

        Proveedor obj = new Proveedor();
        Distrito dis = new Distrito();

        obj.setNombre(nom);
        obj.setRepresentante(rep);
        obj.setRuc(ruc);
        obj.setDireccion(dir);
        obj.setTelefono(tel);
        obj.setCelular(cel);
        obj.setCorreo(cor);

        dis.setCodigo(coddis);
        obj.setDistrito(dis);

        obj.setEstado(est);

        boolean res = daopro.add(obj);

        if (res) {
            response.sendRedirect("ProveedorServlet");
        } else {
            response.sendRedirect("ProveedorServlet?accion=registro");
        }
    }

    private void find(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Proveedor obj = daopro.findById(cod);
        List<Distrito> distritos = daodis.findAllCustom();

        request.setAttribute("proveedor", obj);
        request.setAttribute("distritos", distritos);
        request.getRequestDispatcher("/Proveedor/frmActualizarProveedor.jsp")
                .forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {
        cod = Integer.parseInt(request.getParameter("txtCod"));
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        rep = StringManager.convertUTF8(request.getParameter("txtRep"));
        ruc = request.getParameter("txtRuc");
        dir = StringManager.convertUTF8(request.getParameter("txtDir"));
        tel = request.getParameter("txtTel");
        cel = request.getParameter("txtCel");
        cor = request.getParameter("txtCor");
        coddis = Integer.parseInt(request.getParameter("cboDistrito"));
        est = "true".equals(request.getParameter("chkEst"));

        Proveedor obj = new Proveedor();
        Distrito dis = new Distrito();

        obj.setCodigo(cod);
        obj.setNombre(nom);
        obj.setRepresentante(rep);
        obj.setRuc(ruc);
        obj.setDireccion(dir);
        obj.setTelefono(tel);
        obj.setCelular(cel);
        obj.setCorreo(cor);

        dis.setCodigo(coddis);
        obj.setDistrito(dis);

        obj.setEstado(est);

        boolean res = daopro.update(obj);

        if (res) {
            response.sendRedirect("ProveedorServlet");
        } else {
            response.sendRedirect("ProveedorServlet?accion=actualiza&id=" + cod);
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Proveedor obj = new Proveedor();
        obj.setCodigo(cod);
        if (daopro.delete(obj)) {
            response.sendRedirect("ProveedorServlet");
        }
    }

    private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Proveedor obj = new Proveedor();
        obj.setCodigo(cod);
        if (daopro.enable(obj)) {
            response.sendRedirect("ProveedorServlet?accion=habilita");
        }
    }

    private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Proveedor obj = new Proveedor();
        obj.setCodigo(cod);
        if (daopro.disable(obj)) {
            response.sendRedirect("ProveedorServlet?accion=habilita");
        }
    }

    @Override
    public String getServletInfo() {
        return "Proveedor Servlet";
    }
}
