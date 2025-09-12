package edu.dosw.taller;

public class LogAgent extends Agent{
    @Override
    public void printAgentNotification(Event event) {
        if (event instanceof StockEvent stockEvent) {
            System.out.printf("Producto: %s -> %d unidades disponibles",
                    stockEvent.getProductOfEvent(),
                    stockEvent.getProductStock());
        }
    }
}
