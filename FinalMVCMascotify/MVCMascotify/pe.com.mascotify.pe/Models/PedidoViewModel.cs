using System.Collections.Generic;

namespace pe.com.mascotify.pe.Models
{
    public class PedidoViewModel
    {
        public int IdCliente { get; set; }
        public string MetodoPago { get; set; }

        public List<DetallePedidoViewModel> Detalles { get; set; }
    }

    public class DetallePedidoViewModel
    {
        public int IdProducto { get; set; }
        public int Cantidad { get; set; }
        public decimal PrecioUnitario { get; set; }
    }
}