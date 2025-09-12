package edu.dosw.taller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


class TallerEvaluativoDosw20252ApplicationTests {
    private StockSystem system;
    private StockObserver observer;
    private GenericProduct laptop;

    @BeforeEach
    void setup() {
        system = new StockSystem();
        observer = new StockObserver();
        system.addObserver(observer);

        laptop = new GenericProduct("Laptop", 2500f, 10, "Electronics");
        system.addProduct(laptop);
    }

    @Test
    void testAddProductGeneratesEvent() {
        assertEquals("ADDED_PRODUCT", observer.getActualEvent().getEventType());
        assertEquals("LAPTOP", ((StockEvent)observer.getActualEvent()).getProductOfEvent());
    }

    @Test
    void testModifyProductStockGeneratesModifiedEvent() {
        system.modifyProductStock("Laptop", 5);

        assertEquals("PRODUCT_MODIFIED", observer.getActualEvent().getEventType());
        assertEquals(5, ((StockEvent)observer.getActualEvent()).getProductStock());
    }

    @Test
    void testLowStockGeneratesWarningEvent() {
        system.modifyProductStock("Laptop", 1);

        assertEquals("PRODUCT_LOWSTOCK", observer.getActualEvent().getEventType());
        assertEquals(1, ((StockEvent)observer.getActualEvent()).getProductStock());
    }

    @Test
    void testAddLowStockProductGeneratesWarningEvent() {
        GenericProduct phone = new GenericProduct("Phone", 999f, 2, "Electronics");
        system.addProduct(phone);

        assertEquals("ADDED_PRODUCT", observer.getActualEvent().getEventType());
        assertEquals("PHONE", ((StockEvent)observer.getActualEvent()).getProductOfEvent());

        system.modifyProductStock("Phone", 1);

        assertEquals("PRODUCT_LOWSTOCK", observer.getActualEvent().getEventType());
        assertEquals(1, ((StockEvent)observer.getActualEvent()).getProductStock());
    }

    @Test
    void testObserverRemovedNoLongerGetsEvents() {
        system.delObserver(observer);

        system.modifyProductStock("Laptop", 3);

        assertEquals("ADDED_PRODUCT", observer.getActualEvent().getEventType());
    }

    @Test
    void testMultipleObserversReceiveEvents() {
        StockObserver secondObserver = new StockObserver();
        system.addObserver(secondObserver);

        system.modifyProductStock("Laptop", 4);

        assertEquals("PRODUCT_LOWSTOCK", observer.getActualEvent().getEventType());
        assertEquals("PRODUCT_LOWSTOCK", secondObserver.getActualEvent().getEventType());
    }


    @Test
    void testModifyNonExistingProductDoesNothing() {
        system.modifyProductStock("Tablet", 5);
        assertEquals("ADDED_PRODUCT", observer.getActualEvent().getEventType());
    }

    @Test
    void testAGenericFactoryActuallyCreatesAProduct(){
        String simulatedInput = "Laptop\n2500\n10\nElectronics\n";
        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);

        GenericProductFactory factory = new GenericProductFactory();
        Product product = factory.createProduct();

        assertNotNull(product);
        assertEquals("LAPTOP", product.getName());
        assertEquals(2500f, product.getPrecio());
        assertEquals(10, product.getStock());
        assertEquals("ELECTRONICS", product.getCategoria());
    }
}

