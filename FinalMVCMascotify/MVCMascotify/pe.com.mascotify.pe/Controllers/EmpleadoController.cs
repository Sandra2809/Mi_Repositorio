using pe.com.mascotify.pe.Models.db;
using pe.com.mascotify.pe.Models;
using System;
using System.Collections.Generic;
using System.Data.Entity;
using System.Diagnostics;
using System.Linq;
using System.Net;
using System.Web;
using System.Web.Mvc;

namespace pe.com.mascotify.pe.Controllers
{
    public class EmpleadoController : Controller
    {
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: Empleado
        public ActionResult Index()
        {
            var empleados = db.empleado.Include(e => e.Distrito)
                                       .Include(e => e.TipoDocumento)
                                       .Include(e => e.Rol);
            return View(empleados.ToList());
        }

        // GET: Empleado/Details/5
        public ActionResult Details(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var empleado = db.empleado.Find(id);
            if (empleado == null) return HttpNotFound();
            return View(empleado);
        }

        // GET: Empleado/Create
        public ActionResult Create()
        {
            // Cargar listas para los ComboBox
            ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
            ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
            ViewBag.IdRol = new SelectList(db.rol, "Codigo", "Nombre"); 
            return View(new Empleado());
        }

        // POST: Empleado/Create
        [HttpPost]
        public ActionResult Create([Bind(Include = "nombres,apellidoPaterno,apellidoMaterno,numeroDocumento,direccion,telefono,celular,correo,usuario,clave,estado,IdTipoDocumento,IdDistrito,IdRol")] Empleado obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    obj.Estado = true; 
                    db.empleado.Add(obj);
                    db.SaveChanges();
                    return RedirectToAction("Index");
                }

                // Recargar listas si falla la validación
                ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
                ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
                ViewBag.IdRol = new SelectList(db.rol, "Codigo", "Nombre");
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
                ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
                ViewBag.IdRol = new SelectList(db.rol, "Codigo", "Nombre");
                return View(obj);
            }
        }

        // GET: Empleado/Edit/5
        public ActionResult Edit(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var empleado = db.empleado.Find(id);
            if (empleado == null) return HttpNotFound();

            ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
            ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
            ViewBag.IdRol = new SelectList(db.rol, "Codigo", "Nombre");
            return View(empleado);
        }

        // POST: Empleado/Edit/5
        [HttpPost]
        public ActionResult Edit([Bind(Include = "codigo,nombres,apellidoPaterno,apellidoMaterno,numeroDocumento,direccion,telefono,celular,correo,usuario,clave,estado,IdTipoDocumento,IdDistrito,IdRol")] Empleado obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    db.Entry(obj).State = EntityState.Modified;
                    db.SaveChanges();
                    return RedirectToAction("Index");
                }
                ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
                ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
                ViewBag.IdRol = new SelectList(db.rol, "Codigo", "Nombre");
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                return View(obj);
            }
        }

        // GET: Empleado/Delete/5
        public ActionResult Delete(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var empleado = db.empleado.Find(id);
            if (empleado == null) return HttpNotFound();
            return View(empleado);
        }

        // POST: Empleado/Delete/5 (Soft Delete)
        [HttpPost]
        public ActionResult Delete(int id)
        {
            try
            {
                var empleado = db.empleado.Find(id);
                if (empleado != null)
                {
                    empleado.Estado = false; 
                    db.SaveChanges();
                }
                return RedirectToAction("Index");
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                return View();
            }
        }

        // GET: Empleado/Enable/5 (Habilitar)
        public ActionResult Enable(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var empleado = db.empleado.Find(id);
            if (empleado == null) return HttpNotFound();
            return View(empleado);
        }

        // POST: Empleado/Enable/5
        [HttpPost]
        public ActionResult Enable(int id)
        {
            try
            {
                var empleado = db.empleado.Find(id);
                if (empleado != null)
                {
                    empleado.Estado = true; // Reactivación
                    db.SaveChanges();
                }
                return RedirectToAction("Index");
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                return View();
            }
        }
    }
}