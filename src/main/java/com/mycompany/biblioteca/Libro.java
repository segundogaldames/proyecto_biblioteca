/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

/**
 *
 * @author segundo
 */
public class Libro 
{
    private String titulo;
    private String autor;
    private boolean disponible;
    
    public Libro(String titulo, String autor)
    {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }
    
    public String getTitulo()
    {
        return this.titulo;
    }
    
    public String getAutor()
    {
        return this.autor;
    }
    
    public boolean isDisponible()
    {
        return this.disponible;
    }
    
    public void setPrestado()
    {
        this.disponible = false;
    }
    
    public void setDisponible()
    {
        this.disponible = true;
    }
    
    @Override
    public String toString()
    {
        return this.titulo + " (" + this.autor + ") " + (disponible ? "Disponible" : "Prestado");
    }
}
