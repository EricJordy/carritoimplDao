package services;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Interfaz de servicios para productos.
 */

import models.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoServices {

    // Retorna una lista de todos los productos
    List<Producto> listar();

    // Retorna un producto dentro de un Optional, buscado por su ID
    Optional<Producto> porId(Long id);
}
