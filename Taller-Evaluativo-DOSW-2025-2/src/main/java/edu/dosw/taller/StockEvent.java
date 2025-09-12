package edu.dosw.taller;

public class StockEvent implements Event {

    private String type;
    private String productOfEvent;
    private int productStock;

    public StockEvent(String type, String productOfEvent, int productStock) {
        this.type = type;
        this.productOfEvent = productOfEvent;
        this.productStock = productStock;
    }

    @Override
    public String getEventType() {
        return type;
    }

    public String getProductOfEvent() {
        return productOfEvent;
    }

    public int getProductStock() {
        return productStock;
    }
}
