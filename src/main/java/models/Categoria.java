package models;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Modelo que representa una categoría de producto.
 * Incluye atributos básicos como id, nombre, descripción y estado.
 */

public class Categoria {

    // Atributos que identifican y describen la categoría
    private Long id;
    private String nombre;
    private String descripcion;
    private int estado;

    // Constructor vacío requerido para inicializaciones simples o frameworks
    public Categoria() {
    }

    // Constructor completo para crear una instancia con datos iniciales
    public Categoria(Long id, String nombre, String descripcion, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    // Métodos Getter y Setter para acceder y modificar los valores privados

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
}
