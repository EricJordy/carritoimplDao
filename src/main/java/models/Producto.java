package models;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Modelo que representa un producto del sistema.
 * Incluye atributos como nombre, tipo, precio, fechas, categoría y estado
 */

import java.time.LocalDate;

public class Producto {

    // Campos principales del producto
    private Long idProducto;
    private String nombre;
    private Categoria categoria;
    private String tipo;
    private double precio;
    private int stock;
    private String descripcion;
    private LocalDate fechaElaboracion;
    private LocalDate fechaCaducidad;
    private int condicion;

    // Constructor vacío utilizado por frameworks o inicialización manual
    public Producto(){}

    // Constructor completo para inicializar un producto totalmente definido
    public Producto(Long idProducto, String nombre, String tipo, double precio, int stock,
                    String descripcion, LocalDate fechaCaducidad, int condicion, LocalDate fechaElaboracion) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.fechaCaducidad = fechaCaducidad;
        this.condicion = condicion;
        this.fechaElaboracion = fechaElaboracion;

        // Se crea una categoría por defecto basada en el tipo del producto
        Categoria categoria = new Categoria();
        categoria.setNombre(tipo);
    }

    // Métodos Getter y Setter de todos los campos

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public LocalDate getFechaElaboracion() {
        return fechaElaboracion;
    }

    public void setFechaElaboracion(LocalDate fechaElaboracion) {
        this.fechaElaboracion = fechaElaboracion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getCondicion() {
        return condicion;
    }

    public void setCondicion(int condicion) {
        this.condicion = condicion;
    }
}
