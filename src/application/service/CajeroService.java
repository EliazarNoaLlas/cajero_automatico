package application.service;

import domain.models.Tarjeta;
import domain.models.CuentaBancaria;
import domain.exceptions.TarjetaBloqueadaException;
import domain.exceptions.LimiteDiarioExcedidoException;
import domain.exceptions.SaldoInsuficienteException;
import infrastructure.utils.HashUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

public class CajeroService {

    private static final Logger logger = Logger.getLogger(CajeroService.class.getName());

    private Tarjeta tarjetaActual;
    private CuentaBancaria cuentaActual;
    private static final double LIMITE_DIARIO = 5000;
    private double retiradoHoy = 0;

    // Simulación de base de datos de tarjetas y cuentas
    private final Map<String, Tarjeta> tarjetas = new HashMap<>();
    private final Map<String, CuentaBancaria> cuentas = new HashMap<>();

    public CajeroService() {
        // Crear datos de ejemplo
        Tarjeta tarjeta1 = new Tarjeta("1234-5678-0000-1111", HashUtils.hash("1234"));
        CuentaBancaria cuenta1 = new CuentaBancaria(10000);
        tarjetas.put(tarjeta1.getNumero(), tarjeta1);
        cuentas.put(tarjeta1.getNumero(), cuenta1);
    }

    public boolean autenticar(String numeroTarjeta, String pin) {
        Tarjeta tarjeta = tarjetas.get(numeroTarjeta);
        if (tarjeta == null) {
            logger.log(Level.WARNING, "Tarjeta no encontrada: {0}", numeroTarjeta);
            return false;
        }
        if (tarjeta.isBloqueada()) throw new TarjetaBloqueadaException("Tarjeta bloqueada");
        if (tarjeta.getPinHash().equals(HashUtils.hash(pin))) {
            tarjeta.resetIntentos();
            this.tarjetaActual = tarjeta;
            this.cuentaActual = cuentas.get(numeroTarjeta);
            logger.log(Level.INFO, "Autenticación exitosa para tarjeta: {0}", numeroTarjeta);
            return true;
        } else {
            tarjeta.incrementarIntentos();
            logger.log(Level.WARNING, "PIN incorrecto para tarjeta: {0} (Intentos: {1})",
                    new Object[]{numeroTarjeta, tarjeta.getIntentosFallidos()});
            if (tarjeta.getIntentosFallidos() >= 3) {
                tarjeta.bloquear();
                logger.log(Level.SEVERE, "Tarjeta bloqueada tras 3 intentos fallidos: {0}", numeroTarjeta);
            }
            return false;
        }
    }

    public void depositar(double cantidad) {
        cuentaActual.depositar(cantidad);
        logger.log(Level.INFO, "Depósito realizado: {0} | Nuevo saldo: {1}",
                new Object[]{cantidad, cuentaActual.getSaldo()});
    }

    public void retirar(double cantidad) {
        if (cantidad > LIMITE_DIARIO - retiradoHoy) {
            logger.log(Level.WARNING, "Intento de retiro excede límite diario: {0}", cantidad);
            throw new LimiteDiarioExcedidoException("Excede límite diario");
        }
        if (cantidad > cuentaActual.getSaldo()) {
            logger.log(Level.WARNING, "Intento de retiro con saldo insuficiente: {0}", cantidad);
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        cuentaActual.retirar(cantidad);
        retiradoHoy += cantidad;
        logger.log(Level.INFO, "Retiro realizado: {0} | Retirado hoy: {1} | Nuevo saldo: {2}",
                new Object[]{cantidad, retiradoHoy, cuentaActual.getSaldo()});
    }

    public double consultarSaldo() {
        logger.log(Level.INFO, "Consulta de saldo: {0}", cuentaActual.getSaldo());
        return cuentaActual.getSaldo();
    }

    public void cambiarPin(String nuevoPin) {
        tarjetaActual.setPinHash(HashUtils.hash(nuevoPin));
        logger.log(Level.INFO, "PIN cambiado exitosamente para tarjeta: {0}", tarjetaActual.getNumero());
    }

    public void mostrarHistorial() {
        for (String op : cuentaActual.getHistorial()) {
            logger.log(Level.INFO, "Historial: {0}", op);
        }
    }
}