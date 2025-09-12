package edu.dosw.taller;

import java.util.Scanner;

public class GenericProductFactory implements ProductsFactory{
    @Override
    public Product createProduct() {
        Scanner sc = new Scanner(System.in);

        // Pedimos los datos al usuario
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el precio del producto: ");
        Float precio = sc.nextFloat();

        System.out.print("Ingrese la cantidad en stock: ");
        int cantidadStock = sc.nextInt();
        sc.nextLine(); // limpiar el buffer del scanner

        System.out.print("Ingrese la categoría del producto: ");
        String categoria = sc.nextLine();

        // Crear el objeto
        return new GenericProduct(nombre, precio, cantidadStock,categoria);
    }
}
