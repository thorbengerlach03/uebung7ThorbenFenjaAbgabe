package Exceptions;

/**
 * Wird geworfen, wenn ein Artikel nicht mehr auf Lager ist
 *
 * Es ist eine Unchecked Exception, erbt von RuntimeException,
 * muss also nicht mit throws in der Methodensignatur angegeben werden
 *
 * @author Fenja und Thorben
 */
public class OutOfStockException extends RuntimeException {

    /**
     * Erzeugt eine neue OutOfStockException mit einer Fehlermeldung
     *
     * @param message die Beschreibung vom Fehler
     */
    public OutOfStockException(String message) {
        super(message);
    }
}