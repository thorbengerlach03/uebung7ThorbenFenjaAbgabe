package uebung7;

/**
 * Gibt an, in welchem Zustand sich eine Bestellung befindet
 *
 * @author Fenja und Thorben
 */
public enum Status {
    /** Bestellung wurde angelegt */
    NEW,
    /** Bestellung wird gerade verarbeitet */
    PROCESSING,
    /** Bestellung wurde abgeschlossen */
    COMPLETED,
    /** Bei der Verarbeitung der Bestellung gibts einen Fehler */
    FAILED

}