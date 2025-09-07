package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    final private ArrayList<ProductoElectrodomestico> listaDeProductos;
    
    public TiendaElectronica() {
        listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado: " + producto.getnombre());
    }

    public void mostrarProductos(){
        if (listaDeProductos.isEmpty()){
            System.out.println("No hay productos disponibles en la tienda.");
        } else {
            System.out.println("Productos disponibles en la tienda:");
            for (ProductoElectrodomestico producto : listaDeProductos) {
                ProductoElectrodomestico.mostrarInfo(producto);
                System.out.println("-----------------------");
            }
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombre){
        for (ProductoElectrodomestico producto : listaDeProductos){
            if (producto.getnombre().equalsIgnoreCase(nombre)){
                return producto;
            }
        }
        System.out.println("Producto no encontrado: " + nombre);
        return null;
    }

    public void realizarVenta(String nombreProducto){
        for (ProductoElectrodomestico producto: listaDeProductos){
            if (producto.getnombre().equalsIgnoreCase(nombreProducto)){
                if (producto.getcantidadDisponible() > 0){
                    producto.setcantidadDisponible(producto.getcantidadDisponible() - 1);
                    System.out.println("Venta realizada: " + producto.getnombre());
                } else {
                    System.out.println("Producto agotado: " + producto.getnombre());
                }
                return;
            }
        }
    }
}