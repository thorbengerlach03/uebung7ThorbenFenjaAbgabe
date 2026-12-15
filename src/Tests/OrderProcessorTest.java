package Tests;

import org.junit.jupiter.api.Test;
import uebung7.*;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static uebung7.Status.COMPLETED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static uebung7.Status.NEW;

/**
 * Testet die Verarbeitung von Bestellungen durch den OrderProcessor
 *
 * @author Fenja und Thorben
 */
public class OrderProcessorTest {

    /**
     * Wie testen ob eine gültige Bestellung nach der Verarbeitung den Status COMPLETED hat
     */
    @Test
    void auftragsbearbeitung(){
        Product product = new Product(23,"Hose", 2.0, 23);
        Order order =new Order(12, product,2, Status.NEW );
        OrderProcessor processor = new OrderProcessor(order);
        processor.start();

        try{
            processor.join();
        } catch (InterruptedException e) {
            System.out.println("Fehler" + e.getMessage());
        }
        assertEquals(Status.COMPLETED, order.getStatus());
    }

    /**
     * Testet, ob zwei Threads gleichzeitig dasselbe Produkt bestellen können
     * und der Lagerbestand danach richtig ist
     *
     * Bei einem Bestand von 4 und zwei Bestellungen mit je 1 Stück muss der Bestand danach 2 sein
     *
     */
    @Test
    void ThreadTest(){
        Product product = new Product(23,"Seife", 2.0, 4);
        Order order = new Order(12,product,1, Status.NEW );
        Order order2 = new Order(13,product,1, Status.NEW);

        OrderProcessor processor = new OrderProcessor(order);
        OrderProcessor processor2 =new OrderProcessor(order2);

        processor.start();
        processor2.start();

        try{
            processor.join();
            processor2.join();
        } catch (InterruptedException e) {
            System.out.println("Fehler" + e.getCause());
        }
        assertTrue(product.getStockQuantity() >= 0);
        assertEquals(2, product.getStockQuantity());
    }

    /**
     * ES wird gestetet ob eine bestellung den Status FAILED bekommt,
     * wenn mehr bestellt wird als auf lager ist
     *
     * Bei einem Bestand von 1 und einer bestellung von 3 Stück muss die verarbeitung fehlschlagen
     *
     */
    @Test
    void statusFailedTest(){
        Product product = new Product(23,"Seife", 2.0, 1);
        Order order = new Order(12,product,3, Status.NEW );

        OrderProcessor processor = new OrderProcessor(order);

        processor.start();

        try{
            processor.join();
        } catch (InterruptedException e) {
            System.out.println("Fehler " + e.getCause());
        }

        assertEquals(Status.FAILED, order.getStatus());

    }

}