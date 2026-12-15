package Tests;

import Exceptions.OutOfStockException;
import org.junit.jupiter.api.Test;
import uebung7.Product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Testet die Klasse Product, vor allem das Reduzieren vom Lagerbestand
 *
 * @author Fenja und Thorben
 */
public class ProductTest {

    /**
     * Testet, ob reduceStock den Bestand um die richtige Menge verringert
     *
     * Bei einem Bestand von 4 und bei abzug um 1 muss der Bestand danach 3 sein
     *
     */
    @Test
    void reduceStock() {
        Product p1 = new Product(2, "Hose",2.0,4);
        p1.reduceStock(1);
        assertEquals(3, p1.getStockQuantity());

    }

    /**
     * Testet, ob eine OutOfStockException geworfen wird,wenn mehr reduziert werden soll als auf Lager ist
     *
     */
    @Test
    void OutStock(){
        assertThrows(OutOfStockException.class,() ->{
            Product p1=new Product(2, "Hose",2.0,2);
            p1.reduceStock(3);
        });
    }
}