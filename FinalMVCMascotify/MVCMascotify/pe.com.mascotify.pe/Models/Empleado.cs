
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace pe.com.mascotify.pe.Models
{
    [Table("Empleado")]
    public class Empleado
    {
        [Key]
        [Column("IdEmpleado")]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        [Display(Name = "Código")]
        public int Codigo { get; set; }

        [Required]
        [StringLength(80)]
        [Display(Name = "Nombres")]
        [Column("Nombres")]
        public string Nombres { get; set; } = string.Empty;

        [Required]
        [StringLength(30)]
        [Display(Name = "Apellido Paterno")]
        [Column("ApellidoPaterno")]
        public string ApellidoPaterno { get; set; } = string.Empty;

        [Required]
        [StringLength(30)]
        [Display(Name = "Apellido Materno")]
        [Column("ApellidoMaterno")]
        public string ApellidoMaterno { get; set; } = string.Empty;

        [Required]
        [StringLength(20)]
        [Display(Name = "Número Documento")]
        [Column("NumeroDocumento")]
        public string NumeroDocumento { get; set; } = string.Empty;

        [StringLength(150)]
        [Display(Name = "Dirección")]
        [Column("Direccion")]
        public string Direccion { get; set; } = string.Empty;

        [StringLength(15)]
        [Display(Name = "Teléfono")]
        [Column("Telefono")]
        public string Telefono { get; set; } = string.Empty;

        [Required]
        [StringLength(15)]
        [Display(Name = "Celular")]
        [Column("Celular")]
        public string Celular { get; set; } = string.Empty;

        [Required]
        [StringLength(100)]
        [Display(Name = "Correo")]
        [Column("Correo")]
        public string Correo { get; set; } = string.Empty;

        [Required]
        [StringLength(30)]
        [Display(Name = "Usuario")]
        [Column("Usuario")]
        public string Usuario { get; set; } = string.Empty;

        [Required]
        [StringLength(255)]
        [Display(Name = "Clave")]
        [Column("PasswordHash")]
        public string Clave { get; set; } = string.Empty;

        [Display(Name = "Estado")]
        [Column("Activo")]
        public bool Estado { get; set; }

        [Required]
        public int IdTipoDocumento { get; set; }
        [ForeignKey("IdTipoDocumento")]
        public virtual TipoDocumento TipoDocumento { get; set; }

        [Required]
        public int IdDistrito { get; set; }
        [ForeignKey("IdDistrito")]
        public virtual Distrito Distrito { get; set; }

        [Required]
        public int IdRol { get; set; }
        [ForeignKey("IdRol")]
        public virtual Rol Rol { get; set; }
    }
}