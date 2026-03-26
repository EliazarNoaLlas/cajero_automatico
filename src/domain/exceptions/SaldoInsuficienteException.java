package domain.exceptions;

/**
 * Se lanza cuando no hay suficiente saldo en la cuenta para realizar el retiro
 */
public class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}