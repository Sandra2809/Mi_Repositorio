using System;
using System.Collections.Generic; // <--- IMPORTANTE: Necesario para ICollection
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace pe.com.mascotify.pe.Models
{
    [Table("Pedido")]
    public class Pedido
    {
        [Key]
        [Column("IdPedido")]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Código")]
        public int Codigo { get; set; }

        [StringLength(50)]
        [Display(Name = "Número Pedido Web")]
        [Column("NumeroPedidoWeb")]
        public string NumeroPedidoWeb { get; set; } = string.Empty;

        public int IdCliente { get; set; }
        [ForeignKey("IdCliente")]
        public virtual Cliente Cliente { get; set; }

        public DateTime FechaPedido { get; set; } = DateTime.Now;

        [StringLength(20)]
        public string Estado { get; set; } = "Pendiente";

        [StringLength(20)]
        [Display(Name = "Canal Venta")]
        [Column("CanalVenta")]
        public string CanalVenta { get; set; } = string.Empty;

        public decimal Total { get; set; }

        [StringLength(50)]
        [Display(Name = "Método Pago")]
        [Column("MetodoPago")]
        public string MetodoPago { get; set; } = string.Empty;

        // --- AGREGA ESTO AL FINAL ---
        // Esta es la lista que te faltaba para que funcione la vista
        public virtual ICollection<DetallePedido> DetallePedidos { get; set; }
    }
}