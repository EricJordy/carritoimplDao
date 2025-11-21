package models;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Contiene la lista de productos añadidos al carrito.
 * Gestiona cantidades, subtotales, IVA y totales generales
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetalleCarro {

    // Lista que contiene los ítems añadidos al carrito de compras
    private List<ItemCarro> items;

    // Constructor que inicializa la lista vacía
    public DetalleCarro() {

        this.items = new ArrayList<>();
    }

    /*
     * Método que agrega un ítem al carrito.
     * Si el producto ya existe, incrementa la cantidad.
     * Caso contrario, añade un nuevo ítem a la lista.
     */
    public void addItemCarro(ItemCarro itemCarro) {
        if (items.contains(itemCarro)) {

            // Se busca el ítem ya existente usando stream + filter
            Optional<ItemCarro> optionalItemCarro = items.stream()
                    .filter(i -> i.equals(itemCarro))
                    .findAny();

            // Si se encuentra, se incrementa la cantidad
            if (optionalItemCarro.isPresent()) {
                ItemCarro i = optionalItemCarro.get();
                i.setCantidad(i.getCantidad() + 1);
            }
        } else {
            // Si no existe, se agrega a la lista
            this.items.add(itemCarro);
        }
    }

    // Retorna la lista completa de productos del carrito
    public List<ItemCarro> getItems() {
        return items;
    }

    // Suma los subtotales de todos los ítems
    public double getTotal() {
        return items.stream().mapToDouble(ItemCarro::getSubTotal).sum();
    }

    // Calcula el total de IVA sumando el IVA de cada ítem
    public double getTotalIva() {
        return items.stream().mapToDouble(ItemCarro::getIva).sum();
    }

    // Calcula el total final -Subtotal + IVA
    public double getTotalConIva() {
        return getTotal() + getTotalIva();
    }
}
