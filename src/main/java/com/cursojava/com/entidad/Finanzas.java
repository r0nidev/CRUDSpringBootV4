package com.cursojava.com.entidad;

import jakarta.persistence.*;

@Entity
@Table(name = "finanzas")
public class Finanzas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;



}
