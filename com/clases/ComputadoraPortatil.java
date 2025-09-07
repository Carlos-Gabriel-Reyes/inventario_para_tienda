package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico{
    String marca;
    int memoriaram;
    int numeroSerie; 

    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaram, int numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaram = memoriaram;
        this.numeroSerie = numeroSerie;
    }

    public String getmarca() {
        return marca;
    }

    public void setmarca(String marca) {
        this.marca = marca;
    }

    public int getmemoriaRam() {
        return memoriaram;
    }

    public void setRam(int memoriaram) {
        this.memoriaram = memoriaram;
    }

    public int getnumeroSerie() {
        return numeroSerie;
    }

    public void setnumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public static void mostrarInfo(ComputadoraPortatil computadoraPortatil){
        System.out.println("Nombre: " + computadoraPortatil.getnombre());
        System.out.println("Precio: " + computadoraPortatil.getprecio());
        System.out.println("Cantidad Disponible: " + computadoraPortatil.getcantidadDisponible());
        System.out.println("Marca: " + computadoraPortatil.getmarca());
        System.out.println("MemoriaRAM: " + computadoraPortatil.getmemoriaRam() + " GB");
        System.out.println("numeroSerie: " + computadoraPortatil.getnumeroSerie());
    }
    
}