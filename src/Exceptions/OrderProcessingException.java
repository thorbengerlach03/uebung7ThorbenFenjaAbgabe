package Exceptions;

/**
 * Wird geworfen wenn bei der Verarbeitung einer Bestellung ein Fehler kommt
 *
 * Es ist eine Unchecked Exception erbt von RuntimeException
 * also mit throws in der Methodensignatur angeben
 *
 * @author Fenja und Thorben
 */
public class OrderProcessingException extends RuntimeException {

    /**
     * Erzeugt eine neue OrderProcessingException mit einer Fehlermeldung
     *
     * @param message die Beschreibung vom Fehler
     */
    public OrderProcessingException(String message) {
        super(message);
    }
}