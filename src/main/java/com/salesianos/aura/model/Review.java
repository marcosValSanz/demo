package com.salesianos.aura.model;

import jakarta.persistence.*;

@Entity
public class Review {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descripcion;
    private int valoracion;

    @OneToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public Review() {}

    public Review(Long id, String descripcion, int valoracion, Cliente cliente) {
        this.id = id;
        this.descripcion = descripcion;
        this.valoracion = valoracion;
        this.cliente = cliente;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getValoracion() { return valoracion; }
    public void setValoracion(int valoracion) { this.valoracion = valoracion; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}