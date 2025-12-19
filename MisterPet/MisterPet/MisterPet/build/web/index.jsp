<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <title>Mister Pet - Ingreso al Sistema</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

    <!-- Fuentes -->
    <link href="https://fonts.googleapis.com/css?family=Lato:300,400,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">

    <!-- Bootstrap -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

    <!-- Estilos personalizados -->
    <style>
        body{
            font-family: 'Lato', sans-serif;
            min-height: 100vh;
            background: linear-gradient(135deg, #7fd6c2, #4facfe);
        }
        .login-card{
            border: none;
            border-radius: 18px;
            box-shadow: 0 15px 40px rgba(0,0,0,.2);
        }
        .login-icon{
            width: 90px;
            height: 90px;
            border-radius: 50%;
            background: linear-gradient(135deg, #4facfe, #00f2fe);
            color: #fff;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 36px;
            margin: -65px auto 20px;
            box-shadow: 0 8px 20px rgba(0,0,0,.25);
        }
        .form-control{
            height: 48px;
            border-radius: 10px;
        }
        .btn-login{
            border-radius: 30px;
            padding: 12px;
            font-weight: 700;
            background: linear-gradient(135deg, #4facfe, #00f2fe);
            border: none;
        }
        .btn-login:hover{
            opacity: .9;
        }
        .brand{
            font-weight: 700;
            letter-spacing: 1px;
        }
    </style>
</head>
<body>

<div class="container d-flex align-items-center justify-content-center" style="min-height:100vh;">
    <div class="col-md-6 col-lg-4">
        <div class="card login-card p-4">

            <div class="login-icon">
                <i class="fa fa-paw"></i>
            </div>

            <h3 class="text-center brand mb-1">MISTER PET</h3>
            <p class="text-center text-muted mb-4">Ingreso al sistema</p>

            <!-- MENSAJE DE ERROR -->
            <%
                String error = request.getParameter("error");
                if (error != null) {
            %>
            <div class="alert alert-danger text-center" role="alert">
                Usuario o contraseña incorrectos
            </div>
            <% } %>

            <!-- FORMULARIO -->
            <form action="EmpleadoServlet?accion=validar" method="post">

                <div class="form-group">
                    <label>Usuario</label>
                    <input type="text" name="txtUsu" class="form-control" placeholder="Ingrese su usuario" required>
                </div>

                <div class="form-group">
                    <label>Contraseña</label>
                    <input type="password" name="txtCla" class="form-control" placeholder="Ingrese su contraseña" required>
                </div>

                <div class="form-group d-flex justify-content-between align-items-center">
                    <div class="form-check">
                        <input class="form-check-input" type="checkbox" id="recordar">
                        <label class="form-check-label" for="recordar">Recordarme</label>
                    </div>
                    <a href="#" class="small">¿Olvidaste tu clave?</a>
                </div>

                <button type="submit" class="btn btn-login btn-block text-white">Ingresar</button>
            </form>

            <p class="text-center text-muted mt-4 mb-0 small">© 2025 Mister Pet</p>
        </div>
    </div>
</div>

<!-- Scripts -->
<script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>
