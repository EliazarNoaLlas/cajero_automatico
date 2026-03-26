package domain.exceptions;

/**
 * Se lanza cuando el retiro excede el límite diario permitido
 */
public class LimiteDiarioExcedidoException extends RuntimeException {
    public LimiteDiarioExcedidoException(String mensaje) {
        super(mensaje);
    }
}