package repositorio;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Implementación JDBC del repositorio de productos.
 * Permite listar, buscar por id, guardar y eliminar productos usando
 * consultas SQL hacia la base de datos
 */

import models.Categoria;
import models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryJdbcImplement implements Repository<Producto> {

    // Conexión activa a la base de datos
    private Connection conn;

    // Constructor que recibe la conexión a la base de datos
    public ProductoRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    /*
     * Método que retorna una lista de todos los productos.
     * Ejecuta una consulta SQL y mapea cada fila a un objeto Producto.
     */
    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("select p.* , c.nombreCategoria as categoria FROM producto as p " +
                     "INNER JOIN categoria as c ON (p.categoria=c.id) order by pd.id ASC")) {

            while (rs.next()) {
                Producto p = getProducto(rs);
                productos.add(p);
            }
        }
        return productos;
    }

    /*
     * Método que busca un producto por su ID.
     * Si lo encuentra, lo mapea a un objeto Producto.
     */
    @Override
    public Producto porId(Long id) throws SQLException {
        Producto producto = null;
        try (PreparedStatement stmt = conn.prepareStatement("select p.*, c.nombreCategoria as categoria from producto as p " +
                " inner join categoria as c ON (p.categoria=c.id) where id = ?")) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = getProducto(rs);
                }
            }
        }
        return producto;
    }

    /*
     * Método para guardar un producto.
     * Si el producto ya tiene ID, se actualiza.
     * Si no tiene ID, se inserta un nuevo registro.
     */
    @Override
    public void guardar(Producto producto) throws SQLException {
        String sql;
        if(producto.getIdProducto() != null && producto.getIdProducto() > 0) {
            sql = "update producto set nombreCategoria=?, idCategoria=?, stock=?, precio=?, descripcion=?, codigo=? " +
                    " fecha_elaboracion=?, fecha_caducidad=? where id=?";
        } else {
            sql = "insert into producto (nombreCategoria, idCategoria, stock, precio, descripcion, codigo" +
                    ", fecha_elaboracion, fecha_caducida, condicion) values (?, ?, ?, ?, ?, ?, ?, ?, 1)";
        }
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Asignación de parámetros del producto
            stmt.setString(1, producto.getNombre());
            stmt.setInt(2, producto.getStock());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setString(4, producto.getDescripcion());
            stmt.setLong(5, producto.getCondicion());
            stmt.setLong(6, producto.getCategoria().getId());

            if(producto.getIdProducto() != null && producto.getIdProducto() > 0) {
                // Actualización: se usa el ID existente
                stmt.setLong(7, producto.getIdProducto());
            } else {
                // Inserción: se envían las fechas de elaboración y caducidad
                stmt.setDate(7, Date.valueOf(producto.getFechaElaboracion()));
                stmt.setDate(8, Date.valueOf(producto.getFechaCaducidad()));
            }
            stmt.executeUpdate();
        }
    }

    /*
     * Método que elimina un producto de la base de datos por su ID.
     */
    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "delete from producto where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    /*
     * Método auxiliar que construye un objeto Producto a partir de un ResultSet.
     * Extrae los campos del registro actual y los asigna al modelo.
     */
    private static Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getLong("id"));
        p.setNombre(rs.getString("nombreProducto"));
        p.setStock(rs.getInt("stock"));
        p.setPrecio(rs.getDouble("precio"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setCondicion(rs.getInt("condicion"));
        p.setFechaElaboracion(rs.getDate("fecha_elaboracion").toLocalDate());
        p.setFechaCaducidad(rs.getDate("fecha_caducidad").toLocalDate());

        // Se crea la categoría asociada al producto
        Categoria c = new Categoria();
        c.setId(rs.getLong("id"));
        c.setNombre(rs.getString("nombreCategoria"));
        p.setCategoria(c);

        return p;
    }
}
