package models;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Representa un ítem dentro del carrito
 * Contiene el producto y la cantidad seleccionada.
 * Calcula subtotal, IVA y total con IVA.
 */

import java.util.Objects;

public class ItemCarro {

    // Cantidad del producto en el carrito
    private int cantidad;

    // Objeto producto asociado al ítem
    private Producto producto;

    // Constructor que inicializa el ítem con su producto y cantidad
    public ItemCarro(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
    }

    // Métodos Getter y Setter básicos
    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    /*
     * Método equals que permite comparar ítems por el ID del producto.
     * Esto evita duplicados del mismo producto dentro del carrito.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ItemCarro itemCarro = (ItemCarro) o;

        // Se compara exclusivamente por ID del producto
        return Objects.equals(producto.getIdProducto(), itemCarro.producto.getIdProducto());
    }

    // hashCode consistente con equals()
    @Override
    public int hashCode() {
        return Objects.hash(producto.getIdProducto());
    }

    // Subtotal = cantidad × precio unitario
    public double getSubTotal() {
        return cantidad * producto.getPrecio();
    }

    // Cálculo del IVA
    public double getIva() {
        return getSubTotal() * 0.15;
    }

    // Total final del ítem (subtotal + IVA)
    public double getTotalConIva() {
        return getSubTotal() + getIva();
    }
}
