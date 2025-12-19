using pe.com.mascotify.pe.Models.db;
using System.Linq;
using System.Web.Mvc;
using System.Web.Security;
using pe.com.mascotify.pe.Models;

namespace pe.com.mascotify.pe.Controllers
{
    public class InicioController : Controller
    {
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: /Inicio/Login → muestra el formulario de login (Login.cshtml)
        [AllowAnonymous]
        public ActionResult Login()
        {
            return View();
        }

        // POST: /Inicio/ValidarUsuario
        [HttpPost]
        [AllowAnonymous]
        [ValidateAntiForgeryToken]
        public ActionResult ValidarUsuario(string usuario, string clave)
        {
            if (string.IsNullOrEmpty(usuario) || string.IsNullOrEmpty(clave))
            {
                ViewBag.mensaje = "Debe ingresar usuario y contraseña.";
                return View("Login");
            }

            
            var empleado = db.empleado
                             .FirstOrDefault(e => e.Usuario == usuario
                                               && e.Clave == clave   
                                               && e.Estado == true);

            if (empleado != null)
            {
                FormsAuthentication.SetAuthCookie(empleado.Usuario, false);

                Session["NombreCompleto"] = $"{empleado.Nombres} {empleado.ApellidoPaterno} {empleado.ApellidoMaterno}";
                Session["IdEmpleado"] = empleado.Codigo;
                Session["IdRol"] = empleado.IdRol;

                return RedirectToAction("Index", "Home");
            }
            else
            {
                ViewBag.mensaje = "Usuario o contraseña incorrectos, o la cuenta está inactiva.";
                return View("Login");
            }
        }

        // Cerrar sesión
        [Authorize]
        public ActionResult Logout()
        {
            FormsAuthentication.SignOut();
            Session.Clear();
            Session.Abandon();
            return RedirectToAction("Login");  // vuelve a la página de login
        }
    }
}