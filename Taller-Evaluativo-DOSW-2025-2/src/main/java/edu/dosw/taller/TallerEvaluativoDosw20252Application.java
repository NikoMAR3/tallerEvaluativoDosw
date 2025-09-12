package edu.dosw.taller;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class TallerEvaluativoDosw20252Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(TallerEvaluativoDosw20252Application.class, args);
    }

    @Override
    public void run(String... args) {
        StockSystem system = new StockSystem();
        ProductsFactory factory = new GenericProductFactory();
        system.setProductsFactory(factory);
        StockObserver observer = new StockObserver();
        system.addObserver(observer);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== MENÚ DE STOCK =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Modificar stock");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    system.addProduct(system.createProduct());
                    break;
                case 2:
                    System.out.print("Nombre del producto a modificar: ");
                    String name = scanner.nextLine();
                    System.out.print("Nuevo stock: ");
                    int newStock = scanner.nextInt();
                    scanner.nextLine();
                    system.modifyProductStock(name, newStock);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    break;
            }
        }
    }
}
