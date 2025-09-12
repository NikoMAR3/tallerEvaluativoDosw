package edu.dosw.taller;

public class GenericProduct implements Product{

    private String nombre;
    private Float precio ;
    private int cantidadStock;
    private String categoria;

    public GenericProduct(String nombre,Float precio,int cantidadStock, String categoria){
        this.nombre = nombre.toUpperCase();
        this.precio = precio;
        this.cantidadStock = cantidadStock;
        this.categoria = categoria.toUpperCase();
    }


    @Override
    public int getStock() {
        return cantidadStock;
    }

    @Override
    public void setStock(int stock) {
        this.cantidadStock = stock;
    }

    @Override
    public String getName() {
        return nombre;
    }

    @Override
    public Float getPrecio() {
        return precio;
    }

    @Override
    public String getCategoria() {
        return categoria;
    }
}
