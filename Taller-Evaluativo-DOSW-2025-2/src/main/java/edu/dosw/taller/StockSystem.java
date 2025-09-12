package edu.dosw.taller;

import java.util.ArrayList;
import java.util.List;

public class StockSystem {
    private ProductsFactory productsFactory;
    private List<Observer> observers = new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    public void setProductsFactory(ProductsFactory productsFactory) {
        this.productsFactory = productsFactory;

    }
    public Product createProduct(){
        return productsFactory.createProduct();
    }

    public void addObserver(Observer observer){
        observers.add(observer);
    }
    public void notifyObservers(Event event){
        observers.forEach(o -> o.update(event));
    }
    public void delObserver(Observer observer){
        observers.remove(observer);
    }
    public void modifyProductStock(String productName,int newStock){
        products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(productName))
                .findFirst()
                .ifPresent(p -> {
                    p.setStock(newStock);
                    if (p.getStock() < 5) {
                        notifyObservers(new StockEvent("PRODUCT_LOWSTOCK",p.getName(),p.getStock()));
                    }else{
                        notifyObservers(new StockEvent("PRODUCT_MODIFIED",p.getName(),p.getStock()));
                    }
                });
    }
    public void addProduct(Product product) {
        products.add(product);
        notifyObservers(new StockEvent("ADDED_PRODUCT",product.getName(),product.getStock()));
    }
}
