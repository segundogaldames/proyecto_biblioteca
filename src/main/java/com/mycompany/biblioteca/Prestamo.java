/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

import java.util.Date;

/**
 *
 * @author segundo
 */
public class Prestamo {
    private Usuario usuario;
    private Libro libro;
    private Date fechaPrestamo;
    private Date fechaDevolucion;
    
    public Prestamo(Usuario usuario, Libro libro)
    {
        if(!libro.isDisponible()){
            throw new IllegalStateException("El libro ya esta prestado");
        }
        
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = new Date();
        this.fechaDevolucion = null;
        libro.setPrestado();
    }
    
    public void devolver()
    {
        if(fechaDevolucion != null){
            throw new IllegalStateException("El libro ya se ha devuelto");
        }
        
        this.fechaDevolucion = new Date();
        libro.setDisponible();
    }
    
    public Usuario getUsuario()
    {
        return this.usuario;
    }
    
    public Libro getLibro()
    {
        return this.libro;
    }
    
    public Date getFechaPrestamo()
    {
        return this.fechaPrestamo;
    }
    
    public Date getFechaDevolucion()
    {
        return this.fechaDevolucion;
    }
    
    public boolean estaActivo()
    {
        return fechaDevolucion == null; //esta es otra expresion condicional que devuelve true o falseá
    }
}
