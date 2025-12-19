package pe.com.misterpet.model;

import java.util.Date;

public class Empleado {

          private int codigo;
          private String nombre;
          private String apellidopaterno;
          private String apellidomaterno;
          private String documento;
          private Date fecha;
          private String direccion;
          private String telefono;
          private String celular;
          private String correo;
          private String usuario;
          private String clave;
          private Boolean estado;
          private Distrito distrito;
          private Rol rol;
          private Sexo sexo;
          private TipoDocumento tipodocumento;

          public Empleado() {
          }

          public Empleado(int codigo, String nombre, String apellidopaterno, String apellidomaterno, String documento, Date fecha, String direccion, String telefono, String celular, String correo, String usuario, String clave, Boolean estado, Distrito distrito, Rol rol, Sexo sexo, TipoDocumento tipodocumento) {
                    this.codigo = codigo;
                    this.nombre = nombre;
                    this.apellidopaterno = apellidopaterno;
                    this.apellidomaterno = apellidomaterno;
                    this.documento = documento;
                    this.fecha = fecha;
                    this.direccion = direccion;
                    this.telefono = telefono;
                    this.celular = celular;
                    this.correo = correo;
                    this.usuario = usuario;
                    this.clave = clave;
                    this.estado = estado;
                    this.distrito = distrito;
                    this.rol = rol;
                    this.sexo = sexo;
                    this.tipodocumento = tipodocumento;
          }

          public int getCodigo() {
                    return codigo;
          }

          public void setCodigo(int codigo) {
                    this.codigo = codigo;
          }

          public String getNombre() {
                    return nombre;
          }

          public void setNombre(String nombre) {
                    this.nombre = nombre;
          }

          public String getApellidopaterno() {
                    return apellidopaterno;
          }

          public void setApellidopaterno(String apellidopaterno) {
                    this.apellidopaterno = apellidopaterno;
          }

          public String getApellidomaterno() {
                    return apellidomaterno;
          }

          public void setApellidomaterno(String apellidomaterno) {
                    this.apellidomaterno = apellidomaterno;
          }

          public String getDocumento() {
                    return documento;
          }

          public void setDocumento(String documento) {
                    this.documento = documento;
          }

          public Date getFecha() {
                    return fecha;
          }

          public void setFecha(Date fecha) {
                    this.fecha = fecha;
          }

          public String getDireccion() {
                    return direccion;
          }

          public void setDireccion(String direccion) {
                    this.direccion = direccion;
          }

          public String getTelefono() {
                    return telefono;
          }

          public void setTelefono(String telefono) {
                    this.telefono = telefono;
          }

          public String getCelular() {
                    return celular;
          }

          public void setCelular(String celular) {
                    this.celular = celular;
          }

          public String getCorreo() {
                    return correo;
          }

          public void setCorreo(String correo) {
                    this.correo = correo;
          }

          public String getUsuario() {
                    return usuario;
          }

          public void setUsuario(String usuario) {
                    this.usuario = usuario;
          }

          public String getClave() {
                    return clave;
          }

          public void setClave(String clave) {
                    this.clave = clave;
          }

          public Boolean getEstado() {
                    return estado;
          }

          public void setEstado(Boolean estado) {
                    this.estado = estado;
          }

          public Distrito getDistrito() {
                    return distrito;
          }

          public void setDistrito(Distrito distrito) {
                    this.distrito = distrito;
          }

          public Rol getRol() {
                    return rol;
          }

          public void setRol(Rol rol) {
                    this.rol = rol;
          }

          public Sexo getSexo() {
                    return sexo;
          }

          public void setSexo(Sexo sexo) {
                    this.sexo = sexo;
          }

          public TipoDocumento getTipodocumento() {
                    return tipodocumento;
          }

          public void setTipodocumento(TipoDocumento tipodocumento) {
                    this.tipodocumento = tipodocumento;
          }

}
