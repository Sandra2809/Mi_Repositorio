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
    public class ClienteController : Controller
    {
        // Instancia del contexto de base de datos
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: Cliente
        public ActionResult Index()
        {
            var clientes = db.cliente.Include(c => c.Distrito).Include(c => c.TipoDocumento);
            return View(clientes.ToList());
        }

        // GET: Cliente/Details/5
        public ActionResult Details(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var cliente = db.cliente.Find(id);
            if (cliente == null) return HttpNotFound();
            return View(cliente);
        }

        // GET: Cliente/Create
        public ActionResult Create()
        {
            // Cargar listas desplegables (ComboBox)
            ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
            ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
            return View(new Cliente());
        }

        // POST: Cliente/Create
        [HttpPost]
        public ActionResult Create([Bind(Include = "nombre,apellidoPaterno,apellidoMaterno,numeroDocumento,direccion,telefono,celular,correo,estado,IdTipoDocumento,IdDistrito")] Cliente obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    obj.estado = true; 
                    db.cliente.Add(obj);
                    db.SaveChanges();
                    return RedirectToAction("Index");
                }

                
                ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
                ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
                ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
                return View(obj);
            }
        }

        // GET: Cliente/Edit/5
        public ActionResult Edit(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var cliente = db.cliente.Find(id);
            if (cliente == null) return HttpNotFound();

            ViewBag.IdDistrito = new SelectList(db.distrito, "Codigo", "Nombre");
            ViewBag.IdTipoDocumento = new SelectList(db.tipodocumento, "Codigo", "Nombre");
            return View(cliente);
        }

        // POST: Cliente/Edit/5
        [HttpPost]
        public ActionResult Edit([Bind(Include = "codigo,nombre,apellidoPaterno,apellidoMaterno,numeroDocumento,direccion,telefono,celular,correo,estado,IdTipoDocumento,IdDistrito")] Cliente obj)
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
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                return View(obj);
            }
        }

        // GET: Cliente/Delete/5
        public ActionResult Delete(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var cliente = db.cliente.Find(id);
            if (cliente == null) return HttpNotFound();
            return View(cliente);
        }

        // POST: Cliente/Delete/5 (Eliminación Lógica)
        [HttpPost]
        public ActionResult Delete(int id)
        {
            try
            {
                var cliente = db.cliente.Find(id);
                if (cliente != null)
                {
                    cliente.estado = false; 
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

        // GET: Cliente/Enable/5 (Habilitar Lógico)
        public ActionResult Enable(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var cliente = db.cliente.Find(id);
            if (cliente == null) return HttpNotFound();
            return View(cliente);
        }

        // POST: Cliente/Enable/5
        [HttpPost]
        public ActionResult Enable(int id)
        {
            try
            {
                var cliente = db.cliente.Find(id);
                if (cliente != null)
                {
                    cliente.estado = true; // Reactivar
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