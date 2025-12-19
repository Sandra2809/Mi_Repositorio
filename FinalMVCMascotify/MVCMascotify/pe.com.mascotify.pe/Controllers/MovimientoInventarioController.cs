using pe.com.mascotify.pe.Models;
using pe.com.mascotify.pe.Models.db;
using System;
using System.Data.Entity;
using System.Linq;
using System.Web.Mvc;

namespace pe.com.mascotify.pe.Controllers
{
    public class MovimientoInventarioController : Controller
    {
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: MovimientoInventario
        public ActionResult Index()
        {
            var movimientos = db.movimientoinventario
                                .Include(m => m.Producto)
                                .Include(m => m.Empleado)
                                .OrderByDescending(m => m.FechaMovimiento);
            return View(movimientos.ToList());
        }

        // GET: MovimientoInventario/Create
        public ActionResult Create()
        {
            // 1. CARGAR PRODUCTOS
            var listaProductos = db.producto
                .Where(p => p.Estado)
                .Select(p => new SelectListItem
                {
                    Value = p.Codigo.ToString(),
                    Text = p.Nombre
                }).ToList();

            ViewBag.IdProducto = listaProductos;

            // 2. CARGAR EMPLEADOS
            var listaEmpleados = db.empleado
                .Where(e => e.Estado)
                .Select(e => new SelectListItem
                {
                    Value = e.Codigo.ToString(),
                    Text = e.Nombres + " " + e.ApellidoPaterno
                }).ToList();

            ViewBag.IdEmpleado = listaEmpleados;

            return View();
        }

        // POST: MovimientoInventario/Create
        [HttpPost]
        [ValidateAntiForgeryToken]
        public ActionResult Create(MovimientoInventario movimiento)
        {
            using (var transaction = db.Database.BeginTransaction())
            {
                try
                {
                    if (ModelState.IsValid)
                    {
                        if (movimiento.Cantidad <= 0)
                        {
                            ModelState.AddModelError("Cantidad", "La cantidad debe ser mayor a 0.");
                            throw new Exception("Cantidad inválida");
                        }

                        var inventario = db.inventario.FirstOrDefault(i => i.IdProducto == movimiento.IdProducto);

                        if (inventario == null)
                        {
                            ModelState.AddModelError("", "El producto no está inicializado en el Inventario. Vaya al módulo Inventario y créelo primero.");
                            throw new Exception("Inventario no encontrado");
                        }

                        if (movimiento.TipoMovimiento == "Entrada")
                        {
                            inventario.StockActual += movimiento.Cantidad;
                        }
                        else if (movimiento.TipoMovimiento == "Salida")
                        {
                            if (inventario.StockActual < movimiento.Cantidad)
                            {
                                ModelState.AddModelError("Cantidad", $"Stock insuficiente. Disponible: {inventario.StockActual}");
                                throw new Exception("Stock insuficiente");
                            }
                            inventario.StockActual -= movimiento.Cantidad;
                        }

                        movimiento.FechaMovimiento = DateTime.Now;
                        movimiento.StockResultante = inventario.StockActual; 

                        db.movimientoinventario.Add(movimiento);     
                        db.Entry(inventario).State = EntityState.Modified; 

                        db.SaveChanges();
                        transaction.Commit(); 

                        return RedirectToAction("Index");
                    }
                }
                catch (Exception)
                {
                    transaction.Rollback(); 
                }
            }



            ViewBag.IdProducto = new SelectList(db.producto.Where(p => p.Estado), "Codigo", "Nombre", movimiento.IdProducto);

            var empleados = db.empleado.Where(e => e.Estado).Select(e => new {
                Codigo = e.Codigo,
                NombreCompleto = e.Nombres + " " + e.ApellidoPaterno
            }).ToList();
            ViewBag.IdEmpleado = new SelectList(empleados, "Codigo", "NombreCompleto", movimiento.IdEmpleado);

            return View(movimiento);
        }

        // GET: MovimientoInventario/GetStock/5
        [HttpGet]
        public ActionResult GetStock(int idProducto)
        {
            var inventario = db.inventario.FirstOrDefault(i => i.IdProducto == idProducto);

            // Si no tiene registro en Inventario, el stock es 0
            int stock = inventario != null ? inventario.StockActual : 0;

            return Json(new { StockActual = stock }, JsonRequestBehavior.AllowGet);
        }
    }
}