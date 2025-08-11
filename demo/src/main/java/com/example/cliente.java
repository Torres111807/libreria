package com.example;

import java.time.LocalDate;
import java.util.UUID;

public class cliente {
    private String idCliente;
    private String nombre;
    private String cedula;
    private String direccion;
    private String telefono;
    private LocalDate fechaRegistro;
    private ReferenciaPersonal referencia;

    // Constructor
    public cliente(String nombre, String cedula, String direccion, String telefono, ReferenciaPersonal referencia) {
        this.idCliente = generarIdUnico();
        this.nombre = nombre;
        this.cedula = cedula;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaRegistro = LocalDate.now();
        this.referencia = referencia;
    }

    // Método para generar ID único
    private String generarIdUnico() {
        return UUID.randomUUID().toString();
    }

    // Método para validar cédula
    public boolean validarCedula() {
        return cedula != null && cedula.matches("\\d{6,10}");
    }

    // Método para mostrar resumen del cliente
    public String resumenCliente() {
        return "Cliente: " + nombre + " | Cédula: " + cedula + " | Tel: " + telefono;
    }

    // Getters y Setters
    public String getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public ReferenciaPersonal getReferencia() {
        return referencia;
    }

    public void setReferencia(ReferenciaPersonal referencia) {
        this.referencia = referencia;
    }
}

