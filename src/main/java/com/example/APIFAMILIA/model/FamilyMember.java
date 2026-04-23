package com.example.APIFAMILIA.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "integrantes")
public class FamilyMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(name = "fecha_nac", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "signo_zod")
    private String signoZod;

    @Column
    private String telefono;

    @Column
    private String direccion;

    @Column
    private String parentesco;

    @Column
    private String sexo;

    @Column
    private String nacionalidad;

    @Column
    private String foto;

    // Constructores
    public FamilyMember() {
    }

    public FamilyMember(String nombre, String apellido, LocalDate fechaNacimiento,
                       String signoZod, String telefono, String direccion, String parentesco,
                       String sexo, String nacionalidad, String foto) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.signoZod = signoZod;
        this.telefono = telefono;
        this.direccion = direccion;
        this.parentesco = parentesco;
        this.sexo = sexo;
        this.nacionalidad = nacionalidad;
        this.foto = foto;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSignoZod() {
        return signoZod;
    }

    public void setSignoZod(String signoZod) {
        this.signoZod = signoZod;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    @Override
    public String toString() {
        return "FamilyMember{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", signoZod='" + signoZod + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                ", parentesco='" + parentesco + '\'' +
                ", sexo='" + sexo + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", foto='" + foto + '\'' +
                '}';
    }
}
