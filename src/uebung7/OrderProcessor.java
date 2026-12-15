package uebung7;

import Exceptions.OrderProcessingException;
import Exceptions.OutOfStockException;

/**
 * Verarbeitet eine Bestellung in einem eigenen Thread
 *
 * Setzt den Status der Bestellung während der Verarbeitung
 * auf PROCESSING, danach auf COMPLETED oder bei einem Fehler auf FAILED
 *
 * @author Fenja und Thorben
 */
public class OrderProcessor extends Thread{

    private Order order;

    /**
     * Erzeugt einen neuen OrderProcessor für eine Bestellung
     *
     * @param order die zu verarbeitende Bestellung, darf nicht null sein
     * @throws IllegalArgumentException wenn die Bestellung null ist
     */
    public OrderProcessor(Order order){
        if(order == null){
            throw new IllegalArgumentException("Order kann nicht null sein");
        }
        this.order = order;
    }

    /**
     * Startpunkt des Threads, wird über start() aufgerufen
     *
     * Verarbeitet die Bestellung und setzt bei einem Fehler
     * den Status auf FAILED und gibt die Fehlermeldung aus
     */
    @Override
    public void run(){
        try{processingOrder();
        } catch (OrderProcessingException e){

            order.changeStatus(Status.FAILED);
            System.out.println(e.getMessage());
        }
    }

    /**
     * Führt die eigentliche Verarbeitung der Bestellung aus
     *
     * Setzt den Status auf PROCESSING, wartet 2 Sekunden,
     * reduziert den Lagerbestand des Produkts und setzt den Status auf COMPLETED
     *
     * @throws OrderProcessingException wenn der Thread unterbrochen wird,
     *                                  die Menge ungültig ist oder das Produkt nicht auf Lager ist
     */
    protected void processingOrder(){
        order.changeStatus(Status.PROCESSING);
        try {
            Thread.sleep(2000);
            Product product= order.getProduct();
            product.reduceStock(order.getQuantity());
            order.changeStatus(Status.COMPLETED);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(e.getMessage());
            throw new OrderProcessingException( "Die Bestellung fehlgeschlagen");

        } catch (IllegalArgumentException | OutOfStockException e){
            System.out.println(e.getMessage());
            throw new OrderProcessingException("Die Bestellung fehlgeschlagen");
        }


    }

}