package com.nttdata.model;

import javax.persistence.*;

@Entity
@Table(name ="clientes")

public class Customer {
    @Column(nullable = false, unique = true)
    private String dni;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;


    public Customer() {
    }

    public Customer(String dni, String name, String lastName, String email) {
        this.dni = dni;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Cliente: {" +
                "correo='" + email + '\'' +
                ", apellido='" + lastName + '\'' +
                ", nombre='" + name + '\'' +
                ", DNI='" + dni + '\'' +
                '}';
    }
}
