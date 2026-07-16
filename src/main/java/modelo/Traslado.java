package modelo;

import java.sql.Date;

public class Traslado {
    private int id;
    private int productoId;
    private int almacenesOrigen;
    private int almacenesDestino;
    private int cantidad;
    private Date fecha;

    public Traslado() {
    }

    public Traslado(int id, int productoId, int almacenesOrigen, int almacenesDestino, int cantidad, Date fecha) {
        this.id = id;
        this.productoId = productoId;
        this.almacenesOrigen = almacenesOrigen;
        this.almacenesDestino = almacenesDestino;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductoId() {
        return productoId;
    }

    public void setProductoId(int productoId) {
        this.productoId = productoId;
    }

    public int getAlmacenesOrigen() {
        return almacenesOrigen;
    }

    public void setAlmacenesOrigen(int almacenesOrigen) {
        this.almacenesOrigen = almacenesOrigen;
    }

    public int getAlmacenesDestino() {
        return almacenesDestino;
    }

    public void setAlmacenesDestino(int almacenesDestino) {
        this.almacenesDestino = almacenesDestino;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}