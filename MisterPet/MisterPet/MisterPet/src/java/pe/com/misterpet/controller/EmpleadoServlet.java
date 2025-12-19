package pe.com.misterpet.controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import pe.com.misterpet.dao.EmpleadoDAO;
import pe.com.misterpet.dao.DistritoDAO;
import pe.com.misterpet.dao.RolDAO;
import pe.com.misterpet.dao.SexoDAO;
import pe.com.misterpet.dao.TipoDocumentoDAO;

import pe.com.misterpet.dao.impl.EmpleadoDAOImpl;
import pe.com.misterpet.dao.impl.DistritoDAOImpl;
import pe.com.misterpet.dao.impl.RolDAOImpl;
import pe.com.misterpet.dao.impl.SexoDAOImpl;
import pe.com.misterpet.dao.impl.TipoDocumentoDAOImpl;

import pe.com.misterpet.model.Empleado;
import pe.com.misterpet.model.Distrito;
import pe.com.misterpet.model.Rol;
import pe.com.misterpet.model.Sexo;
import pe.com.misterpet.model.TipoDocumento;
import pe.com.misterpet.util.StringManager;

@WebServlet(name = "EmpleadoServlet", urlPatterns = {"/EmpleadoServlet"})
public class EmpleadoServlet extends HttpServlet {

    private EmpleadoDAO daoemp;
    private DistritoDAO daodis;
    private RolDAO daorol;
    private SexoDAO daosex;
    private TipoDocumentoDAO daotipd;

    // variables
    private int cod = 0, coddis = 0, codrol = 0, codsex = 0, codtipd = 0;
    private String nom = "", apep = "", apem = "", doc = "", dir = "", tel = "", cel = "", cor = "", usu = "", cla = "";
    private Date fec;
    private boolean est = false;

    @Override
    public void init() throws ServletException {
        super.init();
        daoemp = new EmpleadoDAOImpl();
        daodis = new DistritoDAOImpl();
        daorol = new RolDAOImpl();
        daosex = new SexoDAOImpl();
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
                    List<Distrito> distritos = daodis.findAllCustom();
                    List<Rol> roles = daorol.findAllCustom();
                    List<Sexo> sexos = daosex.findAllCustom();
                    List<TipoDocumento> documentos = daotipd.findAllCustom();

                    request.setAttribute("distritos", distritos);
                    request.setAttribute("roles", roles);
                    request.setAttribute("sexos", sexos);
                    request.setAttribute("tipodocumentos", documentos);

                    request.getRequestDispatcher("/empleado/frmRegistrarEmpleado.jsp")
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
                case "regresar":
                    findAllCustom(request, response);
                    break;
                case "cerrarsesion":
                    HttpSession sesion=request.getSession(false);
                    if(sesion!=null){
                        sesion.invalidate();
                        response.sendRedirect("index.jsp");
                    }                   
                    break;
                case "menu":
                    request.getRequestDispatcher("frmMenuPrincipal.jsp")
                            .forward(request, response);
                    break;
                default:
                    findAllCustom(request, response);
                    break;
            }

        } catch (ServletException | IOException e) {
            System.out.println("Error: " + e.toString());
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
                case "validar":
                    ValidarUsuario(request, response);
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
            java.util.logging.Logger.getLogger(EmpleadoServlet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }


    private void findAllCustom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Empleado> empleados = daoemp.findAllCustom();
        request.setAttribute("empleados", empleados);
        request.getRequestDispatcher("/empleado/frmListarEmpleado.jsp").forward(request, response);
    }

    private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Empleado> empleados = daoemp.findAll();
        request.setAttribute("empleados", empleados);
        request.getRequestDispatcher("/empleado/frmHabilitarEmpleado.jsp").forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");

        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        apep = StringManager.convertUTF8(request.getParameter("txtApep"));
        apem = StringManager.convertUTF8(request.getParameter("txtApem"));
        doc = request.getParameter("txtDoc");

        String fecha = request.getParameter("txtFec");
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        fec = formato.parse(fecha);

        dir = StringManager.convertUTF8(request.getParameter("txtDir"));
        tel = request.getParameter("txtTel");
        cel = request.getParameter("txtCel");
        cor = StringManager.convertUTF8(request.getParameter("txtCor"));
        usu = request.getParameter("txtUsu");
        cla = request.getParameter("txtCla");

        coddis = Integer.parseInt(request.getParameter("cboDistrito"));
        codrol = Integer.parseInt(request.getParameter("cboRol"));
        codsex = Integer.parseInt(request.getParameter("cboSexo"));
        codtipd = Integer.parseInt(request.getParameter("cboDocumento"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));

        Empleado obj = new Empleado();
        Distrito objdis = new Distrito();
        Rol objrol = new Rol();
        Sexo objsex = new Sexo();
        TipoDocumento objtipd = new TipoDocumento();

        obj.setNombre(nom);
        obj.setApellidopaterno(apep);
        obj.setApellidomaterno(apem);
        obj.setDocumento(doc);
        obj.setFecha(fec);
        obj.setDireccion(dir);
        obj.setTelefono(tel);
        obj.setCelular(cel);
        obj.setCorreo(cor);
        obj.setUsuario(usu);
        obj.setClave(cla);
        obj.setEstado(est);

        objdis.setCodigo(coddis);
        obj.setDistrito(objdis);

        objrol.setCodigo(codrol);
        obj.setRol(objrol);

        objsex.setCodigo(codsex);
        obj.setSexo(objsex);

        objtipd.setCodigo(codtipd);
        obj.setTipodocumento(objtipd);

        boolean res = daoemp.add(obj);

        if (res == true) {
            response.sendRedirect("EmpleadoServlet");
        } else {
            response.sendRedirect("EmpleadoServlet?accion=registro");
        }
    }

    private void find(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        List<Distrito> distritos = daodis.findAllCustom();
        List<Rol> roles = daorol.findAllCustom();
        List<Sexo> sexos = daosex.findAllCustom();
        List<TipoDocumento> documentos = daotipd.findAllCustom();
        Empleado obj = daoemp.findById(id);
        //enviamos los datos por una variable
        request.setAttribute("empleado", obj);
        request.setAttribute("distritos", distritos);
        request.setAttribute("roles", roles);
        request.setAttribute("sexos", sexos);
        request.setAttribute("documentos", documentos);
        //redireccionamos al formulario de actualizar
        request.getRequestDispatcher("/empleado/frmActualizarEmpleado.jsp").forward(request, response);
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws Exception {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF8");
        //capturamos valores
        cod = Integer.parseInt(request.getParameter("txtCod"));
        nom = StringManager.convertUTF8(request.getParameter("txtNom"));
        apep = StringManager.convertUTF8(request.getParameter("txtApep"));
        apem = StringManager.convertUTF8(request.getParameter("txtApem"));
        doc = request.getParameter("txtDoc");
        String fecha = request.getParameter("txtFec");
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        fec = formato.parse(fecha);
        dir = StringManager.convertUTF8(request.getParameter("txtDir"));
        tel = request.getParameter("txtTel");
        cel = request.getParameter("txtCel");
        cor = StringManager.convertUTF8(request.getParameter("txtCor"));
        usu = request.getParameter("txtUsu");
        cla = request.getParameter("txtCla");

        coddis = Integer.parseInt(request.getParameter("cboDistrito"));
        codrol = Integer.parseInt(request.getParameter("cboRol"));
        codsex = Integer.parseInt(request.getParameter("cboSexo"));
        codtipd = Integer.parseInt(request.getParameter("cboDocumento"));
        est = Boolean.parseBoolean(request.getParameter("chkEst"));

        //creamos un objetos de las clases
        Empleado obj = new Empleado();
        Distrito objdis = new Distrito();
        Rol objrol = new Rol();
        Sexo objsex = new Sexo();
        TipoDocumento objtipd = new TipoDocumento();
        //le asignamos los valores al objeto
        obj.setCodigo(cod);
        obj.setNombre(nom);
        obj.setApellidopaterno(apep);
        obj.setApellidomaterno(apem);
        obj.setDocumento(doc);
        obj.setFecha(fec);
        obj.setDireccion(dir);
        obj.setTelefono(tel);
        obj.setCelular(cel);
        obj.setCorreo(cor);
        obj.setUsuario(usu);
        obj.setClave(cla);
        obj.setEstado(est);

        objdis.setCodigo(coddis);
        obj.setDistrito(objdis);

        objrol.setCodigo(codrol);
        obj.setRol(objrol);

        objsex.setCodigo(codsex);
        obj.setSexo(objsex);

        objtipd.setCodigo(codtipd);
        obj.setTipodocumento(objtipd);

        boolean res = daoemp.update(obj);

        if (res == true) {
            response.sendRedirect("EmpleadoServlet");
        } else {
            response.sendRedirect("EmpleadoServlet?accion=actualiza&="+cod);
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Empleado obj = new Empleado();
        obj.setCodigo(cod);
        boolean res = daoemp.delete(obj);
        if (res == true) {
            response.sendRedirect("EmpleadoServlet");
        }
    }

    private void enable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Empleado obj = new Empleado();
        obj.setCodigo(cod);
        boolean res = daoemp.enable(obj);

        if (res == true) {
            response.sendRedirect("EmpleadoServlet?accion=habilita");
        }
    }

    private void disable(HttpServletRequest request, HttpServletResponse response) throws IOException {
        cod = Integer.parseInt(request.getParameter("id"));
        Empleado obj = new Empleado();
        obj.setCodigo(cod);
        boolean res = daoemp.delete(obj);
        if (res == true) {
            response.sendRedirect("EmpleadoServlet?accion=habilita");
        }
    }
    
     //procedimiento para validar el usuario
    public void ValidarUsuario(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //creamos un objeto de Empleado
        Empleado objemp = new Empleado();
        //capturamos valores
        usu = request.getParameter("txtUsu");
        cla = request.getParameter("txtCla");
        //enviamos los valores a la clase
        objemp.setUsuario(usu);
        objemp.setClave(cla);
        //validamos el usuario
        List<Empleado> empleados = daoemp.login(objemp);
        PrintWriter out = response.getWriter();
//        out.print(objemp.getUsuario());
//        out.print(objemp.getClave());
//        out.print(empleados.size());
        boolean res = false;
        //validando el usuario y la clave correcta
        res = empleados.size() == 1; //validando que el empleado este activo
//        out.print(empleados.size());
//        out.print(res);
//        out.print(empleados.get(0).getUsuario());
        //evaluando el resultado de la validacion
        if (res) {
            //creamos una sesion
            HttpSession session = request.getSession();
            //asignamos valores a la sesion
            session.setAttribute("empleados", empleados);
            response.sendRedirect("frmMenuPrincipal.jsp");
        } else {
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
