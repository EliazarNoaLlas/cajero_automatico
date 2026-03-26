package domain.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
    private double saldo;
    private List<String> historial = new ArrayList<>();

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
        historial.add(LocalDateTime.now() + " - Depósito: " + cantidad);
    }

    public void retirar(double cantidad) {
        saldo -= cantidad;
        historial.add(LocalDateTime.now() + " - Retiro: " + cantidad);
    }

    public List<String> getHistorial() {
        return historial;
    }
}