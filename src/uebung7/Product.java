package uebung7;

import Exceptions.OutOfStockException;

/**
 * Stellt ein Produkt mit Preis und Lagerbestand dar
 *
 * @author Fenja und Thorben
 */
public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    /**
     * Erzeugt ein neues Produkt
     *
     * @param id die ID des Produkts darf nicht negativ sein
     * @param name der Name des Produkts darf nicht null oder leer sein
     * @param price der Preis des Produkts muss größer als 0 sein
     * @param stockQuantity der Lagerbestand muss größer als 0 sein
     * @throws IllegalArgumentException wenn der Name leer ist, die ID negativ ist
     *                                  oder der Preis kleiner oder gleich 0 ist
     * @throws OutOfStockException wenn der Lagerbestand kleiner oder gleich 0 ist
     */
    public Product(int id, String name, double price, int stockQuantity){
        if(name ==null || name.isBlank()){
            throw new IllegalArgumentException("Name darf nicht leer sein");
        }
        if(id < 0 || price <=0) {
            throw new IllegalArgumentException(" Die  Id darf nicht kleiner als 0 sein");
        }
        if(stockQuantity <=0){
            throw new OutOfStockException("Der Artikel ist nicht mehr erhältlich");
        }

        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * Gibt den Namen des Produkts zurück
     *
     * @return der Name
     */
    public String getName(){return name;}

    /**
     * Gibt die ID des Produkts zurück
     *
     * @return die ID
     */
    public int getId(){return id;}

    /**
     * Gibt den Preis des Produkts zurück
     *
     * @return der Preis
     */
    public double getPrice(){return price;}

    /**
     * Gibt den aktuellen Lagerbestand zurück
     *
     * @return der Lagerbestand
     */
    public int getStockQuantity(){return stockQuantity;}

    /**
     * Reduziert den Lagerbestand um die angegebene Menge
     *
     * Die Methode ist synchronized, damit mehrere Threads
     * den Bestand nicht gleichzeitig ändern können
     *
     * @param amount die Menge, um die der Bestand reduziert wird
     * @throws OutOfStockException wenn nicht genug Bestand vorhanden ist
     */
    public synchronized void reduceStock(int amount){
        if(getStockQuantity() <= 0 || getStockQuantity() < amount){
            throw new OutOfStockException("Es sind nur noch " + getStockQuantity() + "  stück auf Lager pass die bestellung an");
        }
        stockQuantity = stockQuantity - amount;
    }

}