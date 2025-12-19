using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using System.Linq;
using System.Web;

namespace pe.com.mascotify.pe.Models
{
    [Table("Cliente")]
    public class Cliente
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Codigo")]
        [Column("IdCliente")]
        public int codigo { get; set; }
        [Required]
        [StringLength(60)]
        [Display(Name = "Nombre")]
        [Column("Nombres")]
        public string nombre { get; set; }
        [Required]
        [StringLength(60)]
        [Display(Name = "ApellidoPaterno")]
        [Column("ApellidoPaterno")]
        public string apellidoPaterno { get; set; }
        [Required]
        [StringLength(60)]
        [Display(Name = "ApellidoMaterno")]
        [Column("ApellidoMaterno")]
        public string apellidoMaterno { get; set; }
        [Required]
        [StringLength(20)]
        [Display(Name = "NumeroDocumento")]
        [Column("NumeroDocumento")]
        public string numeroDocumento { get; set; }
        [Required]
        [StringLength(150)]
        [Display(Name = "Direccion")]
        [Column("Direccion")]
        public string direccion { get; set; }
        [Required]
        [StringLength(15)]
        [Display(Name = "Telefono")]
        [Column("Telefono")]
        public string telefono { get; set; }
        [Required]
        [StringLength(15)]
        [Display(Name = "Celular")]
        [Column("Celular")]
        public string celular { get; set; }
        [Required]
        [StringLength(100)]
        [Display(Name = "Correo")]
        [Column("Correo")]
        public string correo { get; set; }
        
        
        
        [Display(Name = "Estado")]
        [Column("Activo")]
        public bool estado { get; set; }

        [Required]
        public int IdTipoDocumento { get; set; }
        [ForeignKey("IdTipoDocumento")]
        [Display(Name = "TipoDocumento")]
        public virtual TipoDocumento TipoDocumento { get; set; }
        [Required]
        public int IdDistrito { get; set; }
        [ForeignKey("IdDistrito")]
        [Display(Name = "Distrito")]
        public virtual Distrito Distrito { get; set; }

    }
}