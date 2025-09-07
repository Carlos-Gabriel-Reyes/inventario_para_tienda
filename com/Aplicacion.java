package com;
import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tvSamsung = new Televisor("Samsung 55", 4999999.0, 3, 55, "OLED" );
        ComputadoraPortatil asus = new ComputadoraPortatil("Asus ROG", 1000000.0, 9, "Asus", 32, 83672823);
        ComputadoraPortatil canion = new ComputadoraPortatil("Canion Gamer", 5000000.9, 2, "Motitas", 128, 00000001);
        
        tienda.agregarProducto(tvSamsung);
        tienda.agregarProducto(asus);
        tienda.agregarProducto(canion);
        tienda.realizarVenta("canion gamer");
        tienda.realizarVenta("asus rog");
        tienda.mostrarProductos();
        ComputadoraPortatil.mostrarInfo(canion);
        ComputadoraPortatil.mostrarInfo(asus);
        tienda.mostrarProductos();
        
    }
}