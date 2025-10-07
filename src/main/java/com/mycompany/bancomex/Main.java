package com.mycompany.bancomex;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== BANCO MEXBANK ===\n");

        // Tarjeta de Crédito (saldo negativo permitido)
        TarjetaCredito credito = new TarjetaCredito(-5000);
        credito.mostrarInfo();
        credito.sumarInteres();
        System.out.println();

        // Tarjeta de Débito
        TarjetaDebito debito = new TarjetaDebito(2000);
        debito.mostrarInfo();
        debito.depositar(500);
        debito.retirar(300);
        System.out.println();

        // Cuenta de Ahorro
        CuentaDeahorro ahorro = new CuentaDeahorro(10000);
        ahorro.mostrarInfo();
        ahorro.invertir();

        System.out.println("\n=== Operaciones completadas exitosamente ===");
    }
}
