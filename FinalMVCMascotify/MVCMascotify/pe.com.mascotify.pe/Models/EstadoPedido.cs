using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using System.Linq;
using System.Web;

namespace pe.com.mascotify.pe.Models
{
    [Table("EstadoPedido")]
    public class EstadoPedido
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Codigo")]
        [Column("IdEstadoPedido")]
        public int codigo { get; set; }
        [Required]
        [StringLength(30)]
        [Display(Name = "Nombre")]
        [Column("Nombre")]
        public string nombre { get; set; }
        [Required]
    
        [Display(Name = "Estado")]
        [Column("Activo")]
        public bool estado { get; set; }
    }
}