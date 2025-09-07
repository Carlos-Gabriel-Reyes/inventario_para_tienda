package com.clases; 

public class ProductoElectrodomestico{
    String nombre;
    double precio;
    int cantidadDisponible;

    public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    public void productoElectrodomestico(int cantidadDisponible){
        this.cantidadDisponible = cantidadDisponible;
        cantidadDisponible = 0;
    }
    
    public String getnombre(){
        return nombre;
    }
    public double getprecio(){
        return precio;
    }
    public int getcantidadDisponible(){
        return cantidadDisponible;
    }

    public void setnombre(String nombre){
        this.nombre = nombre;
    }

    public void setprecio(double precio){
        this.precio = precio;
    }

    public void setcantidadDisponible(int cantidadDisponible){
        this.cantidadDisponible = cantidadDisponible;
    }
    public static void mostrarInfo(ProductoElectrodomestico producto){
        System.out.println("Nombre: " + producto.getnombre());
        System.out.println("Precio: " + producto.getprecio());
        System.out.println("Cantidad Disponible: " + producto.getcantidadDisponible());
    }
    
}
