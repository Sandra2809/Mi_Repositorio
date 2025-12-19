package pe.com.misterpet.model;

import java.time.LocalDateTime;
public class RegistroCompra {

    private int numero;
    private LocalDateTime fecha;
    private boolean estado;
    private Empleado empleado;
    private Proveedor proveedor;
    private double total;

    public RegistroCompra() {
    }

    public RegistroCompra(int numero, LocalDateTime fecha, boolean estado, Empleado empleado, Proveedor proveedor, double total) {
        this.numero = numero;
        this.fecha = fecha;
        this.estado = estado;
        this.empleado = empleado;
        this.proveedor = proveedor;
        this.total = total;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

   
}
