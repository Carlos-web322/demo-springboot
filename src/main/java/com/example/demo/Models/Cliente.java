package com.example.demo.Models;
public class Cliente {
    private String nombre;
    private String email;
    private int edad;
    private int telefono;

    // Constructor
    public Cliente(String nombre, String email, int edad, int telefono) {
        this.nombre = nombre;
        this.email = email;
        this.edad = edad;
        this.telefono = telefono;   
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public int getTelefono() { return telefono; }
    public void setTelefono(int telefono) { this.telefono = telefono; }

}