package domain.exceptions;

/**
 * Se lanza cuando la tarjeta está bloqueada tras 3 intentos fallidos
 */
public class TarjetaBloqueadaException extends RuntimeException {
    public TarjetaBloqueadaException(String mensaje) {
        super(mensaje);
    }
}