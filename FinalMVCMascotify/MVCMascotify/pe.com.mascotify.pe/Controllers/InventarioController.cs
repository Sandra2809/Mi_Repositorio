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
    public class InventarioController : Controller
    {
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: Inventario
        public ActionResult Index()
        {
            var inventario = db.inventario.Include(i => i.Producto);
            return View(inventario.ToList());
        }

        // GET: Inventario/Details/5
        public ActionResult Details(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var inventario = db.inventario.Find(id);
            if (inventario == null) return HttpNotFound();
            return View(inventario);
        }

        // GET: Inventario/Create
        public ActionResult Create()
        {
            ViewBag.IdProducto = new SelectList(db.producto, "Codigo", "Nombre");
            return View(new Inventario());
        }

        // POST: Inventario/Create
        [HttpPost]
        public ActionResult Create([Bind(Include = "stockActual,stockMinimo,ubicacion,IdProducto")] Inventario obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    db.inventario.Add(obj);
                    db.SaveChanges();
                    return RedirectToAction("Index");
                }

                ViewBag.IdProducto = new SelectList(db.producto, "Codigo", "Nombre", obj.IdProducto);
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                ViewBag.IdProducto = new SelectList(db.producto, "Codigo", "Nombre", obj.IdProducto);
                return View(obj);
            }
        }

        // GET: Inventario/Edit/5
        public ActionResult Edit(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var inventario = db.inventario.Find(id);
            if (inventario == null) return HttpNotFound();

            ViewBag.IdProducto = new SelectList(db.producto, "Codigo", "Nombre", inventario.IdProducto);
            return View(inventario);
        }

        // POST: Inventario/Edit/5
        [HttpPost]
        public ActionResult Edit([Bind(Include = "codigo,stockActual,stockMinimo,ubicacion,IdProducto")] Inventario obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    db.Entry(obj).State = EntityState.Modified;
                    db.SaveChanges();
                    return RedirectToAction("Index");
                }
                ViewBag.IdProducto = new SelectList(db.producto, "Codigo", "Nombre", obj.IdProducto);
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                return View(obj);
            }
        }

        // GET: Inventario/Delete/5
        public ActionResult Delete(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var inventario = db.inventario.Find(id);
            if (inventario == null) return HttpNotFound();
            return View(inventario);
        }

        // POST: Inventario/Delete/5
        [HttpPost]
        public ActionResult Delete(int id)
        {
            try
            {
                var inventario = db.inventario.Find(id);
                if (inventario != null)
                {
                    // Eliminación física (el modelo no tiene campo 'Estado'/'Activo')
                    db.inventario.Remove(inventario);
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