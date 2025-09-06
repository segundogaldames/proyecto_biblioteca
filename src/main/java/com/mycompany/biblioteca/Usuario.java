/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

/**
 *
 * @author segundo
 */
public class Usuario 
{
    private String nombre;
    private String rut;
    
    public Usuario(String nombre, String rut)
    {
        this.nombre = nombre;
        this.rut = rut;
    }
    
    public String getNombre()
    {
        return this.nombre;
    }
    
    public String getRut()
    {
        return this.rut;
    }
    
    @Override
    public String toString()
    {
        return this.nombre + " - Rut: " + this.rut;
    }
}
