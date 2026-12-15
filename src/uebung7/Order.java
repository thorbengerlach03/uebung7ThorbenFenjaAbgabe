package uebung7;

import Exceptions.OrderProcessingException;

/**
 * Stellt eine Bestellung dar mit Produkt, Menge und Status
 *
 * @author Fenja und Thorben
 */
public class Order {
    private int orderId;
    private Product product;
    private int quantity;
    private Status status;

    /**
     * Erzeugt eine neue Bestellung
     *
     * @param orderId die ID der Bestellung, darf nicht negativ sein
     * @param product das bestellte Produkt, darf nicht null sein
     * @param quantity die bestellte Menge, muss mindestens 1 sein
     * @param status der Anfangsstatus der Bestellung
     * @throws IllegalArgumentException wenn die ID negativ ist, das Produkt null ist
     *                                  oder die Menge kleiner als 1 ist
     */
    public Order(int orderId, Product product, int quantity, Status status){
        if(orderId < 0 || product ==null){throw new IllegalArgumentException(" ungültige Order Id");}
        if(quantity <=0){throw new IllegalArgumentException("Sie müssen mindestens eine bestellung tätigen bevor sie fortfahren können");}
        this.orderId =orderId;
        this.product=product;
        this.quantity=quantity;
        this.status=status;
    }

    /**
     * Gibt den aktuellen Status der Bestellung zurück
     *
     * @return der aktuelle Status
     */
    public Status getStatus(){return status;}

    /**
     * Berechnet den Gesamtpreis aus Produktpreis mal Menge
     *
     * @return der Gesamtpreis der Bestellung
     */
    public double getTotalPrice(){return product.getPrice()*quantity;}

    /**
     * Gibt das bestellte Produkt zurück
     *
     * @return das Produkt der Bestellung
     */
    public Product getProduct(){return product;}

    /**
     * Gibt die bestellte Menge zurück
     *
     * @return die Menge
     */
    public int getQuantity(){return quantity;}

    /**
     * Ändert den Status der Bestellung
     *
     * @param status der neue Statusdarf nicht null sein
     * @return der neu gesetzte Status
     * @throws IllegalArgumentException wenn der Status null ist
     */
    public Status changeStatus( Status status){
        if(status == null){throw new IllegalArgumentException(" der Status darf nicht null sein");}
        this.status = status;
        return status;
    }
}