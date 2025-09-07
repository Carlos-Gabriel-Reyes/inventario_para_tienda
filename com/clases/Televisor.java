package com.clases;

public class Televisor extends ProductoElectrodomestico{
    int resolución;
    String tipoDePantalla;

    public Televisor(String nombre, double precio, int cantidadDisponible, int resolución, String tipoDePantalla) {
        super(nombre, precio, cantidadDisponible);
        this.resolución = resolución;
        this.tipoDePantalla = tipoDePantalla;
    }

    public int getresolución() {
        return resolución;
    }

    public void setresolución(int resolución) {
        this.resolución = resolución;
    }

    public String gettipoDePantalla() {
        return tipoDePantalla;
    }

    public void setTipoPantalla(String tipoDePantalla) {
        this.tipoDePantalla = tipoDePantalla;
    }

    public static void mostrarInfo(Televisor televisor){
        System.out.println("Nombre: " + televisor.getnombre());
        System.out.println("Precio: " + televisor.getprecio());
        System.out.println("Cantidad Disponible: " + televisor.getcantidadDisponible());
        System.out.println("resolución: " + televisor.getresolución());
        System.out.println("Tipo de Pantalla': " + televisor.gettipoDePantalla());
    }
    
}
