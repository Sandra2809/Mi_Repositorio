
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace pe.com.mascotify.pe.Models
{
    [Table("TipoDocumento")]
    public class TipoDocumento
    {
        [Key]
        [Column("IdTipoDocumento")]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Código")]
        public int Codigo { get; set; }

        [Required]
        [StringLength(30)]
        [Display(Name = "Nombre")]
        [Column("Nombre")]
        public string Nombre { get; set; } = string.Empty;

        [Display(Name = "Estado")]
        [Column("Activo")]
        public bool Estado { get; set; }
    }
}