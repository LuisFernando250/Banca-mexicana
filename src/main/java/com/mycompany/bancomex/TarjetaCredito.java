package com.mycompany.bancomex;

public class TarjetaCredito extends Cuenta {

    public TarjetaCredito(double apertura) {
        super(apertura);
    }

    public void sumarInteres() {
        double interes = getMontoActual() * 0.15;
        setMontoActual(getMontoActual() + interes);
        System.out.println("Interés agregado (15%). Deuda actual: $" + getMontoActual());
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Tipo de cuenta: Tarjeta de Crédito");
        System.out.println("Monto actual (deuda): $" + getMontoActual());
    }
}
