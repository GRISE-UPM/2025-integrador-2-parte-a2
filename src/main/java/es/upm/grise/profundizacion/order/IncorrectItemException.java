package es.upm.grise.profundizacion.order;

/**
 * Excepción para indicar que un item tiene datos incorrectos.
 */
public class IncorrectItemException extends Exception {
    public IncorrectItemException(String message) {
        super(message);
    }
}
