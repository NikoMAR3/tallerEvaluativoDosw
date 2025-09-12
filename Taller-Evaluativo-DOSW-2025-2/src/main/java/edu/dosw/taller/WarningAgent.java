package edu.dosw.taller;

public class WarningAgent extends Agent{
    @Override
    public void printAgentNotification(Event event) {
        if (event instanceof StockEvent stockEvent) {
            System.out.printf("Alerta!!!: El stock del Producto %s es muy bajo, solo quedan %d unidades",
                    stockEvent.getProductOfEvent(),
                    stockEvent.getProductStock());
        }
    }

}
