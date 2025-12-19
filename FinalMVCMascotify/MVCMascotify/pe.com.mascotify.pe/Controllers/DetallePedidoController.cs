using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.Mvc;

namespace pe.com.mascotify.pe.Controllers
{
    public class DetallePedidoController : Controller
    {
        // GET: DetallePedido
        public ActionResult Index()
        {
            return View();
        }

        // GET: DetallePedido/Details/5
        public ActionResult Details(int id)
        {
            return View();
        }

        // GET: DetallePedido/Create
        public ActionResult Create()
        {
            return View();
        }

        // POST: DetallePedido/Create
        [HttpPost]
        public ActionResult Create(FormCollection collection)
        {
            try
            {
                // TODO: Add insert logic here

                return RedirectToAction("Index");
            }
            catch
            {
                return View();
            }
        }

        // GET: DetallePedido/Edit/5
        public ActionResult Edit(int id)
        {
            return View();
        }

        // POST: DetallePedido/Edit/5
        [HttpPost]
        public ActionResult Edit(int id, FormCollection collection)
        {
            try
            {
                // TODO: Add update logic here

                return RedirectToAction("Index");
            }
            catch
            {
                return View();
            }
        }

        // GET: DetallePedido/Delete/5
        public ActionResult Delete(int id)
        {
            return View();
        }

        // POST: DetallePedido/Delete/5
        [HttpPost]
        public ActionResult Delete(int id, FormCollection collection)
        {
            try
            {
                // TODO: Add delete logic here

                return RedirectToAction("Index");
            }
            catch
            {
                return View();
            }
        }
    }
}
