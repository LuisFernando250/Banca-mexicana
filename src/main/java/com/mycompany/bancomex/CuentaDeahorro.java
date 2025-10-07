package com.mycompany.bancomex;

public class CuentaDeahorro extends Cuenta {

    public CuentaDeahorro(double apertura) {
        super(apertura);
    }

  
    public void invertir() {
        double ganancia = getMontoActual() * 0.10;
        setMontoActual(getMontoActual() + ganancia);
        System.out.println("Inversión realizada (+10%). Nuevo saldo: $" + getMontoActual());
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Tipo de cuenta: Cuenta de Ahorro");
        System.out.println("Monto actual: $" + getMontoActual());
    }
}
