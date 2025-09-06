/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

import java.util.Scanner;

/**
 *
 * @author segundo
 */
public class GestionBiblioteca 
{
    private Libro libro;
    private Usuario usuario;
    private Prestamo prestamo;
    private Scanner scanner;
    private int opcion;
    
    public GestionBiblioteca()
    {
        scanner = new Scanner(System.in);
    }
    
    public void menu()
    {
        do{
            System.out.println("====== Menu Biblioteca =========");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Realizar prestamo");
            System.out.println("4. Informacion de prestamos");
            System.out.println("5. Devolver prestamo");
            System.out.println("6. Salir");
            
            System.out.println("Seleccione una opcion");
            opcion = scanner.nextInt();
            
            scanner.nextLine();
            
            switch(opcion){
                case 1 -> registrarLibro();
                case 2 -> registrarUsuario();
                case 3 -> realizarPrestamo();
                case 4 -> mostrarPrestamo();
                case 5 -> devolverPrestamo();
                case 6 -> System.out.println("Saliendo del sistema");
                default -> System.out.println("Ingrese una opcion valida");
            }
            
        }while(opcion != 6);
    }
    
    private void registrarLibro()
    {
        System.out.println("Ingrese el titulo del libro: ");
        String titulo = scanner.nextLine();
        System.out.println("Ingrese el autor del libro: ");
        String autor = scanner.nextLine();
        libro = new Libro(titulo, autor);
        System.out.println("Se ha registrado el libro " + libro.getTitulo());
    }
    
    private void registrarUsuario()
    {
        System.out.println("Ingrese el nombre del usuario: ");
        String nombre = scanner.nextLine();
        System.out.println("Ingrese el rut del usuario: ");
        String rut = scanner.nextLine();
        usuario = new Usuario(nombre, rut);
        System.out.println("Se ha registrado al usuario " + usuario.getNombre());
    }
    
    private void realizarPrestamo()
    {
        if(libro == null || usuario == null){
            System.out.println("Debe registrar el libro y el usuario");
            return;
        }
        
        if(prestamo != null && prestamo.estaActivo()){
            System.out.println("Este libro ya ha sido prestado");
            return;
        }
        
        prestamo = new Prestamo(usuario, libro);
        System.out.println("el prestamo se ha realizado correctamente");
        System.out.println("Libro: " + prestamo.getLibro().getTitulo());
        System.out.println("Usuario: " + prestamo.getUsuario().getNombre());
        System.out.println("Fecha prestamo: " + prestamo.getFechaPrestamo());
    }
    
    public void mostrarPrestamo()
    {
        if(prestamo == null){
            System.out.println("No hay prestamos vigentes");
            return;
        }
        
        System.out.println("Libro: " + prestamo.getLibro().getTitulo());
        System.out.println("Usuario: " + prestamo.getUsuario().getNombre());
        System.out.println("Fecha prestamo: " + prestamo.getFechaPrestamo());
        
        if(prestamo.getFechaDevolucion() == null){
            System.out.println("El libro aun no se ha devuelto");
        }else{
            System.out.println("Fecha de devolucion: "  + prestamo.getFechaDevolucion());
        }
    }
    
    public void devolverPrestamo()
    {
        if(prestamo == null){
            System.out.println("No hay prestamo registrado");
            return;
        }
        
        if(prestamo.getFechaDevolucion() != null){
            System.out.println("El libro se ha devuelto el " 
                    + prestamo.getFechaDevolucion());
            return;
        }
        
        prestamo.devolver();
        System.out.println("El libro se ha devuelto correctamente");
        System.out.println("Libro: " + prestamo.getLibro().getTitulo());
        System.out.println("Usuario: " + prestamo.getUsuario().getNombre());
        System.out.println("Fecha prestamo: " + prestamo.getFechaPrestamo());
        System.out.println("Fecha devolucion: " + prestamo.getFechaDevolucion());
    }
}
