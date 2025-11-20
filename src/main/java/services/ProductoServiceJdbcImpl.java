package services;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Implementación de ProductoServices usando JDBC y repositorio.
 * Se encarga de la lógica de negocio al momento de listar  y obtener productos
 * por ID desde la base de datos
 */

import models.Producto;
import repositorio.ProductoRepositoryJdbcImplement;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductoServiceJdbcImpl implements ProductoServices {

    // Repositorio JDBC que realiza las operaciones contra la base de datos
    private ProductoRepositoryJdbcImplement repositoryJdbc;

    // Constructor que recibe una conexión y construye el repositorio
    public ProductoServiceJdbcImpl(Connection connection) {
        this.repositoryJdbc = new ProductoRepositoryJdbcImplement(connection);
    }

    /*
     * Retorna la lista de productos desde el repositorio.
     * Maneja SQLException envolviéndola en ServiceJdbcException.
     */
    @Override
    public List<Producto> listar() {
        try {
            return repositoryJdbc.listar();
        } catch(SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    /*
     * Busca un producto por su ID y lo envuelve en un Optional.
     * En caso de error SQL se lanza ServiceJdbcException.
     */
    @Override
    public Optional<Producto> porId(Long id) {
        try {
            return Optional.ofNullable(repositoryJdbc.porId(id));
        } catch(SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }
}
