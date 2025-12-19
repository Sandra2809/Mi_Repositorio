using System;
using System.Collections.Generic;
using System.Data.Entity;
using System.Linq;
using System.Web;

namespace pe.com.mascotify.pe.Models.db
{
    public class ApplicationDbContext:DbContext
    {
        public ApplicationDbContext() : base("DefaultConnection") { }
        public DbSet<Categoria> categoria { get; set; }
        public DbSet<Marca> marca { get; set; }
        public DbSet<Distrito> distrito { get; set; }
        public DbSet<Rol> rol { get; set; }
        public DbSet<TipoDocumento> tipodocumento { get; set; }
        public DbSet<EstadoPedido> estadopedido { get; set; }
        public DbSet<Empleado> empleado { get; set; }
        public DbSet<Cliente> cliente { get; set; }
        public DbSet<Producto> producto { get; set; }
        public DbSet<Inventario> inventario { get; set; }
        public DbSet<Pedido> pedido { get; set; }
        public DbSet<DetallePedido> detallePedido { get; set; }
        public DbSet<MovimientoInventario> movimientoinventario { get; set; }
    }
}