
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace pe.com.mascotify.pe.Models
{
    [Table("Inventario")]
    public class Inventario
    {
        [Key]
        [Column("IdInventario")]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Código")]
        public int Codigo { get; set; }

        [Required]
        public int StockActual { get; set; }

        public int StockMinimo { get; set; }

        [StringLength(20)]
        [Display(Name = "Ubicación Pasillo")]
        [Column("UbicacionPasillo")]
        public string UbicacionPasillo { get; set; } = string.Empty;

        [Required]
        public int IdProducto { get; set; }
        [ForeignKey("IdProducto")]
        public virtual Producto Producto { get; set; }
    }
}