
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace pe.com.mascotify.pe.Models
{
    [Table("Producto")]
    public class Producto
    {
        [Key]
        [Column("IdProducto")]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Código")]
        public int Codigo { get; set; }

        [Required]
        [StringLength(50)]
        [Display(Name = "SKU")]
        [Column("SKU")]
        public string SKU { get; set; } = string.Empty;

        [StringLength(50)]
        [Display(Name = "Código de Barras")]
        [Column("CodigoBarras")]
        public string CodigoBarras { get; set; } = string.Empty;

        [Required]
        [StringLength(200)]
        [Display(Name = "Nombre")]
        [Column("Nombre")]
        public string Nombre { get; set; } = string.Empty;

        [StringLength(500)]
        [Display(Name = "Descripción")]
        [Column("Descripcion")]
        public string Descripcion { get; set; } = string.Empty;

        [Display(Name = "Precio Costo")]
        [Column("PrecioCosto")]
        public decimal PrecioCosto { get; set; }

        [Required]
        [Display(Name = "Precio Venta")]
        [Column("PrecioVenta")]
        public decimal PrecioVenta { get; set; }

        [StringLength(500)]
        [Display(Name = "Imagen")]
        [Column("ImagenUrl")]
        public string ImagenUrl { get; set; } = string.Empty;

        [Display(Name = "Estado")]
        [Column("Activo")]
        public bool Estado { get; set; }

        public int IdMarca { get; set; }
        [ForeignKey("IdMarca")]
        public virtual Marca Marca { get; set; }

        public int IdCategoria { get; set; }
        [ForeignKey("IdCategoria")]
        public virtual Categoria Categoria { get; set; }
    }
}