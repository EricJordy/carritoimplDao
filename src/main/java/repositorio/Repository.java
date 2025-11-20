package repositorio;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Interfaz genérica de repositorio.
 * Define operaciones básicas de CRUD para cualquier entidad T
 */

import java.sql.SQLException;
import java.util.List;

public interface Repository<T> {

    // Método para listar todos los registros de la entidad
    List<T> listar() throws SQLException;

    // Método para obtener un registro por su ID
    T porId(Long id) throws SQLException;

    // Método para insertar o actualizar un registro
    void guardar(T t) throws SQLException;

    // Método para eliminar un registro por su ID
    void eliminar(Long id) throws SQLException;
}
