using pe.com.mascotify.pe.Models;
using pe.com.mascotify.pe.Models.db;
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
    public class PedidoController : Controller
    {
        private ApplicationDbContext db = new ApplicationDbContext();

        // GET: Pedido
        public ActionResult Index()
        {
            var pedidos = db.pedido.Include(p => p.Cliente);
            return View(pedidos.ToList());
        }

        // GET: Pedido/Create
        public ActionResult Create()
        {
            ViewBag.IdCliente = new SelectList(db.cliente.Where(c => c.estado), "codigo", "nombre");



            var misProductos = db.producto.Where(p => p.Estado).ToList();


            ViewBag.Productos = misProductos.Select(p => new SelectListItem
            {
                Value = p.Codigo.ToString(), 
                Text = p.Nombre + " - S/." + p.PrecioVenta 
            }).ToList();

 
            var metodos = new List<string> { "Efectivo", "Tarjeta", "Yape", "Plin" };
            ViewBag.MetodoPago = new SelectList(metodos);

            return View();
        }

        // POST: Pedido/Create
        [HttpPost]
        public ActionResult Create(PedidoViewModel viewmodel)
        {
            using (var transaction = db.Database.BeginTransaction())
            {
                try
                {
                    
                    if (viewmodel.Detalles == null || viewmodel.Detalles.Count == 0)
                    {
                        throw new Exception("Debe agregar al menos un producto al pedido.");
                    }

                    
                    var pedido = new Pedido
                    {
                        IdCliente = viewmodel.IdCliente,
                        FechaPedido = DateTime.Now,
                        Estado = "Pendiente",
                        CanalVenta = "WebAdmin",
                        MetodoPago = viewmodel.MetodoPago,
                        NumeroPedidoWeb = "INT-" + DateTime.Now.Ticks.ToString().Substring(10),
                        Total = 0 // Lo calcularemos sumando los detalles
                    };

                    db.pedido.Add(pedido);
                    db.SaveChanges(); 

                    decimal totalAcumulado = 0;

                    
                    foreach (var item in viewmodel.Detalles)
                    {
                        // A. Buscar el Inventario de ese producto
                        var inventario = db.inventario.FirstOrDefault(i => i.IdProducto == item.IdProducto);
                        var producto = db.producto.Find(item.IdProducto);

                        if (inventario == null)
                            throw new Exception($"El producto '{producto.Nombre}' no tiene registro en inventario.");

                        // B. Validar Stock suficiente
                        if (inventario.StockActual < item.Cantidad)
                        {
                            throw new Exception($"Stock insuficiente para '{producto.Nombre}'. Disponible: {inventario.StockActual}");
                        }

                        // C. Descontar Stock
                        inventario.StockActual -= item.Cantidad;
                        
                        var detalle = new DetallePedido
                        {
                            IdPedido = pedido.Codigo, 
                            IdProducto = item.IdProducto,
                            Cantidad = item.Cantidad,
                            PrecioUnitario = item.PrecioUnitario
                        };

                        totalAcumulado += (detalle.Cantidad * detalle.PrecioUnitario);
                        db.detallePedido.Add(detalle);
                    }

                    
                    pedido.Total = totalAcumulado;
                    db.Entry(pedido).State = EntityState.Modified;

                    db.SaveChanges();
                    transaction.Commit(); 

                    return Json(new { exito = true, mensaje = "Venta registrada correctamente." });
                }
                catch (Exception ex)
                {
                    transaction.Rollback();

                    var mensajeError = ex.InnerException != null ?
                                       ex.InnerException.Message :
                                       ex.Message;

                    if (ex.InnerException != null && ex.InnerException.InnerException != null)
                    {
                        mensajeError = ex.InnerException.InnerException.Message;
                    }

                    return Json(new { exito = false, mensaje = "Error BD: " + mensajeError });
                }
            }
        }

        // GET: Pedido/Details/5
        public ActionResult Details(int? id)
        {
            if (id == null)
            {
                return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            }

           
            var pedido = db.pedido
                .Include(p => p.Cliente)
                .Include(p => p.DetallePedidos.Select(d => d.Producto))
                .FirstOrDefault(p => p.Codigo == id);

            if (pedido == null)
            {
                return HttpNotFound();
            }

            return View(pedido);
        }

        // GET: Pedido/Edit/5
        public ActionResult Edit(int? id)
        {
            if (id == null)
            {
                return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            }

            var pedido = db.pedido.Include(p => p.Cliente).FirstOrDefault(p => p.Codigo == id);

            if (pedido == null)
            {
                return HttpNotFound();
            }

           
            var estados = new List<string> { "Pendiente", "Completado", "Entregado", "Anulado" };
            ViewBag.Estado = new SelectList(estados, pedido.Estado);

          
            var metodos = new List<string> { "Efectivo", "Tarjeta", "Yape", "Plin" };
            ViewBag.MetodoPago = new SelectList(metodos, pedido.MetodoPago);

            return View(pedido);
        }

        // POST: Pedido/Edit/5
        [HttpPost]
        [ValidateAntiForgeryToken]
        public ActionResult Edit(Pedido pedido)
        {
            if (ModelState.IsValid)
            {
                

                var pedidoEnBaseDatos = db.pedido.Find(pedido.Codigo);

                if (pedidoEnBaseDatos != null)
                {
                    pedidoEnBaseDatos.Estado = pedido.Estado;
                    pedidoEnBaseDatos.MetodoPago = pedido.MetodoPago;

                    db.SaveChanges();
                    return RedirectToAction("Index");
                }
            }

            var estados = new List<string> { "Pendiente", "Completado", "Entregado", "Anulado" };
            ViewBag.Estado = new SelectList(estados, pedido.Estado);

            var metodos = new List<string> { "Efectivo", "Tarjeta", "Yape", "Plin" };
            ViewBag.MetodoPago = new SelectList(metodos, pedido.MetodoPago);

            return View(pedido);
        }

        [HttpGet]
        public ActionResult GetProductoData(int idProducto)
        {
            var producto = db.producto.Find(idProducto);
            var inventario = db.inventario.FirstOrDefault(i => i.IdProducto == idProducto);

            decimal stock = inventario != null ? inventario.StockActual : 0;

            return Json(new
            {
                precio = producto.PrecioVenta,
                stock = stock,
                nombre = producto.Nombre
            }, JsonRequestBehavior.AllowGet);
        }
    }
}