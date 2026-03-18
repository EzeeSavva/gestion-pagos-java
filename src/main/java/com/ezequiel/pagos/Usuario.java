package com.ezequiel.pagos;

import jakarta.persistence.*;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private Double saldo;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }

    public Double getSaldo(){
        return saldo;
    }

    public void setSaldo(Double saldo) {
        if(saldo >= 0){
        this.saldo = saldo;
        }
        else{
            System.out.println("Error : El saldo no puede ser negativo");
        }
    }
}
