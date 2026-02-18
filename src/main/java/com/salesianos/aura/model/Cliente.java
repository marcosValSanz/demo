package com.salesianos.aura.model;

import jakarta.persistence.*;

@Entity
public class Cliente {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    private String nombre; 
    private int edad; 
    private String genero; 
    private boolean intolerancia; 
    private String detalleIntolerancia; 

    public Cliente() {}

    public Cliente(Long id, String nombre, int edad, String genero, boolean intolerancia, String detalleIntolerancia) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.intolerancia = intolerancia;
        this.detalleIntolerancia = detalleIntolerancia;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public boolean isIntolerancia() { return intolerancia; }
    public void setIntolerancia(boolean intolerancia) { this.intolerancia = intolerancia; }
    public String getDetalleIntolerancia() { return detalleIntolerancia; }
    public void setDetalleIntolerancia(String detalleIntolerancia) { this.detalleIntolerancia = detalleIntolerancia; }
}