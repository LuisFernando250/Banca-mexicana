package com.mycompany.bancomex;

public class TarjetaDebito extends Cuenta {

    public TarjetaDebito(double apertura) {
        super(apertura);
    }

    public void depositar(double cantidad) {
        setMontoActual(getMontoActual() + cantidad);
        System.out.println("Depósito realizado: $" + cantidad + " | Nuevo saldo: $" + getMontoActual());
    }

    public void retirar(double cantidad) {
        setMontoActual(getMontoActual() - cantidad);
        System.out.println("Retiro realizado: $" + cantidad + " | Nuevo saldo: $" + getMontoActual());
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Tipo de cuenta: Tarjeta de Débito");
        System.out.println("Saldo actual: $" + getMontoActual());
    }
}
