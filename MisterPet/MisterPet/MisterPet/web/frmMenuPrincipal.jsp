<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="pe.com.misterpet.model.Empleado"%>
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
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Menú Principal - Mister Pet</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

        <style>
            /*  HERO / BANNER DE PRESENTACIÓN  */
            .hero {
                background-image: url('img/logo.png');
                background-size: cover;
                background-position: center;
                height: 600px;
                display: flex;
                align-items: center;
                justify-content: flex-start;
                padding-left: 50px;
                padding-top: 300px;
                color: white;
                text-shadow: 2px 2px 8px rgba(0,0,0,0.7);
            }
            .hero h1 {
                font-size: 3.3rem;
                font-weight: bold;
            }
            .hero h3 {
                font-size: 1.7rem;
            }

            .dropdown-menu {
                background-color: #0d6efd;
            }
            .dropdown-item {
                color: white;
            }
            .dropdown-item:hover {
                background-color: #084298;
                color: #fff;
            }
            .navbar-brand {
                margin-right: 388px;
            }

            .navbar-nav .nav-link {
                margin-left: 6px;
                margin-right: 6px;
            }

            html {
                scroll-behavior: smooth;
            }


        </style>
    </head>

    <body>

        <!--     OBTENER USUARIO EN SESIÓN   -->
        <%
            Empleado emp = empleados.get(0); 
            String usuario = emp.getNombre()+ " " 
               + emp.getApellidopaterno() + " " 
               + emp.getApellidomaterno();
            String cargo = emp.getRol().getNombre();
        %>
        <!--             NAVBAR               -->
        <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
            <div class="container-fluid">

                <a class="navbar-brand fw-bold" href="#inicio">Mister Pet</a>

                <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                        data-bs-target="#navbarNavDropdown">
                    <span class="navbar-toggler-icon"></span>
                </button>

                <div class="collapse navbar-collapse" id="navbarNavDropdown">
                    <ul class="navbar-nav">

                        <li class="nav-item">
                            <a class="nav-link active" href="#inicio">Inicio</a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link" href="#sobre-nosotros">Quienes Somos</a>
                        </li>

                        <!-- MANTENIMIENTO SIMPLE -->
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">Catálogos Simples</a>
                            <ul class="dropdown-menu">
                                <li><a class="dropdown-item" href="CategoriaServlet">Catálogo de Categorías</a></li>
                                <li><a class="dropdown-item" href="MarcaServlet">Catálogo de Marcas</a></li>
                                <li><a class="dropdown-item" href="DistritoServlet">Zonas / Distritos</a></li>
                                <li><a class="dropdown-item" href="RolServlet">Gestión de Roles</a></li>
                                <li><a class="dropdown-item" href="SexoServlet">Gestión de Género</a></li>
                                <li><a class="dropdown-item" href="TipoDocumentoServlet">Tipos de Documento</a></li>
                                <li><a class="dropdown-item" href="TipoMascotaServlet">Tipos de Mascota</a></li>
                            </ul>
                        </li>

                        <!-- MANTENIMIENTO DOBLE -->
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">Gestión Comercial Doble</a>
                            <ul class="dropdown-menu">
                                <li><a class="dropdown-item" href="ProductoServlet">Producto</a></li>
                                <li><a class="dropdown-item" href="EmpleadoServlet">Empleado</a></li>
                                <li><a class="dropdown-item" href="ProveedorServlet">Proveedor</a></li>
                            </ul>
                        </li>

                        <!-- PROCESO -->
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">Operaciones</a>
                            <ul class="dropdown-menu">

                                <li><a class="dropdown-item" href="RegistroCompraServlet">Registro de Compra</a></li>
                                

                            </ul>
                        </li>

                        <!-- CUENTA -->
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">Cuenta</a>
                            <ul class="dropdown-menu">
                                <li><a class="dropdown-item">Usuario: <%= empleados.get(0).getUsuario()%></a></li>
                                <li><a class="dropdown-item">Cargo: <%= empleados.get(0).getRol().getNombre()%></a></li>
                                <li><a class="dropdown-item" href="EmpleadoServlet?accion=cerrarsesion">Cerrar Sesión</a></li>
                            </ul>
                        </li>

                    </ul>
                </div>

            </div>
        </nav>

        <!--            HERO BANNER           -->
        <div class="hero" id="inicio">
            <div>
                <h2>Cuidamos a tus mascotas como tú lo haces</h2>
            </div>
        </div>

        <!-- PANEL DE BIENVENIDA -->
        <div class="container mt-4">
            <div class="alert alert-info fs-5">
                Bienvenido <strong><%= usuario%></strong>. Su cargo es: <strong><%= cargo%></strong>.
            </div>
        </div>

        <!--   SECCIÓN SOBRE NOSOTROS        -->

        <div class="container about-section" id="sobre-nosotros">
            <h2 class="text-center mb-4">Sobre Nosotros</h2>

            <div class="about-item">
                <h4>Descripción</h4>
                <p>
                    Mister Pet S.A.C. es una empresa peruana dedicada a la venta de alimentos y accesorios de marcas Super Premium 
                    para mascotas (Perros y Gatos), operando bajo un modelo omnicanal que incluye tienda física y plataforma web.
                </p>
            </div>

            <div class="about-item">
                <h4>Rubro</h4>
                <p>Comercio Minorista (Retail) / Venta de productos y alimentos para mascotas.</p>
            </div>

            <div class="about-item">
                <h4>Reseña Histórica</h4>
                <p>
                    Mister Pet S.A.C. inició sus actividades el 15 de octubre de 2016. Se ha posicionado en el mercado peruano 
                    enfocándose en la alta calidad de sus productos, consolidando operaciones tanto en su local físico en Santiago de Surco 
                    como a través de su canal digital.
                </p>
            </div>

            <div class="about-item">
                <h4>Misión</h4>
                <p>
                    Proporcionar productos de excelente calidad y al mejor precio, logrando la completa satisfacción del cliente 
                    y su mascota.
                </p>
            </div>

            <div class="about-item">
                <h4>Visión</h4>
                <p>
                    Ser la empresa líder en productos saludables e íntegros para mascotas, consolidando confianza y responsabilidad 
                    con todos nuestros clientes.
                </p>
            </div>

            <div class="about-item">
                <h4>Ubicación</h4>
                <p>
                    Sede Principal: Av. Velasco Astete 2404, Santiago de Surco – Lima, Perú. <br>
                    Canal Digital: www.misterpet.pe
                </p>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
