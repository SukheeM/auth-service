package com.avisus.auth_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Timestamp;

@Entity
@Table(name = "usuarios")
public class Usuario {

    // id_usuario INT -> autoincrement
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private int id;

    // nombre VARCHAR(100)
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    // correo VARCHAR(150)
    @Column(name = "correo", length = 150, nullable = false, unique = true)
    private String correo;

    // contrasena VARCHAR(255)
    @Column(name = "contrasena", length = 255, nullable = false)
    private String contrasena;

    // rol ENUM(...)
    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false)
    private Rol rol;

    // fecha_registro TIMESTAMP
    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private Timestamp fechaRegistro;

    public Usuario() {
    }

    // ---- getters y setters ----

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    // Enum de roles
    public enum Rol {
        ADMIN,
        EDITOR,
        USUARIO,
        admin,
        editor,
        usuario
    }
}