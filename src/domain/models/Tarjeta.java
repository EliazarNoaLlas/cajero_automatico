package domain.models;

public class Tarjeta {
    private final String numero;
    private String pinHash;
    private int intentosFallidos = 0;
    private boolean bloqueada = false;

    public Tarjeta(String numero, String pin) {
        this.numero = numero;
        this.pinHash = pin;
    }

    public String getNumero() {
        return numero;
    }

    public String getPinHash() {
        return pinHash;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void incrementarIntentos() {
        intentosFallidos++;
    }

    public void resetIntentos() {
        intentosFallidos = 0;
    }

    public boolean isBloqueada() {
        return bloqueada;
    }

    public void bloquear() {
        bloqueada = true;
    }

    public void setPinHash(String nuevoPinHash) {
        this.pinHash = nuevoPinHash;
    }
}