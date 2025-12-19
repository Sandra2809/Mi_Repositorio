package pe.com.misterpet.model;

import java.util.Date;


public class Producto {
    private int codigo;
    private String nombre;
    private String descripcion;
    private Double precio;
    private int cantidad;
    private Date fechaingreso;
    private Boolean estado;
    private Marca marca;
    private Categoria categoria;
    private TipoMascota tipomascota;

    public Producto() {
    }

    public Producto(int codigo, String nombre, String descripcion, Double precio, int cantidad, Date fechaingreso, Boolean estado, Marca marca, Categoria categoria, TipoMascota tipomascota) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
        this.fechaingreso = fechaingreso;
        this.estado = estado;
        this.marca = marca;
        this.categoria = categoria;
        this.tipomascota = tipomascota;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFechaingreso() {
        return fechaingreso;
    }

    public void setFechaingreso(Date fechaingreso) {
        this.fechaingreso = fechaingreso;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public TipoMascota getTipomascota() {
        return tipomascota;
    }

    public void setTipomascota(TipoMascota tipomascota) {
        this.tipomascota = tipomascota;
    }
    
    
}
