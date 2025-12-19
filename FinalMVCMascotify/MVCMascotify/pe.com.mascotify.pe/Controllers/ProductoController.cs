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
    public class ProductoController : Controller
    {
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: Producto
        public ActionResult Index()
        {
            var productos = db.producto.Include(p => p.Marca).Include(p => p.Categoria);
            return View(productos.ToList());
        }

        // GET: Producto/Details/5
        public ActionResult Details(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var producto = db.producto.Find(id);
            if (producto == null) return HttpNotFound();
            return View(producto);
        }

        // GET: Producto/Create
        public ActionResult Create()
        {
            ViewBag.IdMarca = new SelectList(db.marca.Where(m => m.Estado), "Codigo", "Nombre");
            ViewBag.IdCategoria = new SelectList(db.categoria.Where(c => c.Estado), "Codigo", "Nombre");
            return View(new Producto());
        }

        // POST: Producto/Create
        [HttpPost]
        public ActionResult Create([Bind(Include = "SKU,CodigoBarras,Nombre,Descripcion,PrecioCosto,PrecioVenta,ImagenUrl,IdMarca,IdCategoria,Activo")] Producto obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    obj.Estado = true; 
                    db.producto.Add(obj);
                    db.SaveChanges();

                    
                    var inventario = new Inventario { IdProducto = obj.Codigo, StockActual = 3, StockMinimo = 5, UbicacionPasillo = "REC" };
                    db.inventario.Add(inventario);
                    db.SaveChanges();
                   

                    return RedirectToAction("Index");
                }

                ViewBag.IdMarca = new SelectList(db.marca.Where(m => m.Estado), "Codigo", "Nombre");
                ViewBag.IdCategoria = new SelectList(db.categoria.Where(c => c.Estado), "Codigo", "Nombre");
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                ViewBag.IdMarca = new SelectList(db.marca.Where(m => m.Estado), "Codigo", "Nombre");
                ViewBag.IdCategoria = new SelectList(db.categoria.Where(c => c.Estado), "Codigo", "Nombre");
                return View(obj);
            }
        }

        // GET: Producto/Edit/5
        public ActionResult Edit(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var producto = db.producto.Find(id);
            if (producto == null) return HttpNotFound();

            ViewBag.IdMarca = new SelectList(db.marca.Where(m => m.Estado), "Codigo", "Nombre");
            ViewBag.IdCategoria = new SelectList(db.categoria.Where(c => c.Estado), "Codigo", "Nombre");
            return View(producto);
        }

        // POST: Producto/Edit/5
        [HttpPost]
        public ActionResult Edit([Bind(Include = "IdProducto,SKU,CodigoBarras,Nombre,Descripcion,PrecioCosto,PrecioVenta,ImagenUrl,IdMarca,IdCategoria,Activo")] Producto obj)
        {
            try
            {
                if (ModelState.IsValid)
                {
                    db.Entry(obj).State = EntityState.Modified;
                    db.SaveChanges();
                    return RedirectToAction("Index");
                }
                ViewBag.IdMarca = new SelectList(db.marca.Where(m => m.Estado), "Codigo", "Nombre");
                ViewBag.IdCategoria = new SelectList(db.categoria.Where(c => c.Estado), "Codigo", "Nombre");
                return View(obj);
            }
            catch (Exception ex)
            {
                Debug.WriteLine(ex.ToString());
                return View(obj);
            }
        }

        // GET: Producto/Delete/5
        public ActionResult Delete(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var producto = db.producto.Find(id);
            if (producto == null) return HttpNotFound();
            return View(producto);
        }

        // POST: Producto/Delete/5
        [HttpPost]
        public ActionResult Delete(int id)
        {
            try
            {
                var producto = db.producto.Find(id);
                if (producto != null)
                {
                    producto.Estado = false;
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

        // GET: Producto/Enable/5
        public ActionResult Enable(int? id)
        {
            if (id == null) return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            var producto = db.producto.Find(id);
            if (producto == null) return HttpNotFound();
            return View(producto);
        }

        // POST: Producto/Enable/5
        [HttpPost]
        public ActionResult Enable(int id)
        {
            try
            {
                var producto = db.producto.Find(id);
                if (producto != null)
                {
                    producto.Estado = true;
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