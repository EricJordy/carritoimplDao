package util;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Clase de utilidad para gestionar la conexión a la base de datos MySQL
 * Proporciona un método estático getConnection() para obtener
 * una conexión y un main para probar la conexión
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBDD {

    // URL de la base de datos MySQL (nombre de la BD: sistemaventas)
    private static String url = "jdbc:mysql://localhost:3306/sistemaventas?serverTimezone=UTC";

    // Usuario y contraseña para la conexión
    private static String username = "root";
    private static String password = "";

    /*
     * Método estático que intenta obtener una conexión a la base de datos.
     * Si la conexión es exitosa, se devuelve el objeto Connection.
     * Si falla, devuelve null y muestra el error en consola.
     */
    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Conexión exitosa a la base de datos.");
            return connection;
        } catch (SQLException e) {
            System.out.println("No se pudo establecer la conexión a la base de datos.");
            e.printStackTrace();
            return null;
        }
    }

    /*
     * Método principal para probar la conexión de forma rápida.
     * Llama a getConnection() y permite verificar si la conexión es válida.
     */
    public static void main(String[] args) {
        getConnection();
    }
}
