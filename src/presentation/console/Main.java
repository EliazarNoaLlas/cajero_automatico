package presentation.console;

import application.service.CajeroService;
import domain.exceptions.TarjetaBloqueadaException;

import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        CajeroService cajero = new CajeroService();
        String numeroTarjeta = "1234-5678-0000-1111";

        try {
            if (cajero.autenticar(numeroTarjeta, "1234")) {
                logger.log(Level.INFO, "Autenticación exitosa!");
                logger.log(Level.INFO, "Saldo inicial: {0}", cajero.consultarSaldo());

                cajero.depositar(2000);
                logger.log(Level.INFO, "Saldo después de depósito: {0}", cajero.consultarSaldo());

                cajero.retirar(1500);
                logger.log(Level.INFO, "Saldo después de retiro: {0}", cajero.consultarSaldo());

                cajero.cambiarPin("5678");
                logger.log(Level.INFO, "PIN cambiado exitosamente");

                logger.log(Level.INFO, "Historial de transacciones:");
                cajero.mostrarHistorial();

            } else {
                logger.log(Level.WARNING, "PIN incorrecto para la tarjeta {0}", numeroTarjeta);
            }
        } catch (TarjetaBloqueadaException e) {
            logger.log(Level.SEVERE, "Error: {0}", e.getMessage());
        }
    }
}