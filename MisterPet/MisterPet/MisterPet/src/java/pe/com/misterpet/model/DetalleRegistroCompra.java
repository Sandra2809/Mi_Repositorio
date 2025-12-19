package pe.com.misterpet.model;

public class DetalleRegistroCompra {
    private int numerodetalle;
    private double precio;
    private int cantidad;
    private RegistroCompra registrocompra;
    private Producto producto;

    public DetalleRegistroCompra() {
    }

    public DetalleRegistroCompra(int numerodetalle, double precio, int cantidad, RegistroCompra registrocompra, Producto producto) {
        this.numerodetalle = numerodetalle;
        this.precio = precio;
        this.cantidad = cantidad;
        this.registrocompra = registrocompra;
        this.producto = producto;
    }

    public int getNumerodetalle() {
        return numerodetalle;
    }

    public void setNumerodetalle(int numerodetalle) {
        this.numerodetalle = numerodetalle;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public RegistroCompra getRegistrocompra() {
        return registrocompra;
    }

    public void setRegistrocompra(RegistroCompra registrocompra) {
        this.registrocompra = registrocompra;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
