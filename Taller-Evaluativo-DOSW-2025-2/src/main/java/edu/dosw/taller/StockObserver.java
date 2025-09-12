package edu.dosw.taller;

public class StockObserver implements Observer {

    private final Agent logAgent = new LogAgent();
    private final Agent warningAgent = new WarningAgent();
    private Event actualEvent;

    @Override
    public void update(Event event) {
        actualEvent = event;
        switch (event.getEventType()){
            case "PRODUCT_LOWSTOCK":
                notify(warningAgent);
                break;
            case "PRODUCT_MODIFIED":
                notify(logAgent);
                break;
            case "ADDED_PRODUCT":
                break;
            default:
                break;
        }
    }
    public void notify(Agent agent){
        agent.printAgentNotification(actualEvent);
    }

    public Event getActualEvent() {
        return actualEvent;
    }
}
