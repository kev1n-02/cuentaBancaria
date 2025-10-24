package org.example;
/*
 * Autor: kevin Yalama
 * Fecha: 23/10/2025
 * Versión: 1.0
 * Descripción: Clase Main para ejecutar el programa de cuentas de ahorro con menú.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        float saldo, tasaAhorros, cantidadDepositar, cantidadRetirar;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== CUENTA DE AHORROS ===");
        System.out.print("Ingrese el saldo inicial: ");
        saldo = Float.parseFloat(br.readLine());

        System.out.print("Ingrese la tasa de interés anual: ");
        tasaAhorros = Float.parseFloat(br.readLine());

        CuentaAhorro cuenta1 = new CuentaAhorro(saldo, tasaAhorros);

        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Depositar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Calcular extracto mensual");
            System.out.println("4. Mostrar información de la cuenta");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(br.readLine());

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la cantidad a depositar: ");
                    cantidadDepositar = Float.parseFloat(br.readLine());
                    cuenta1.depositar(cantidadDepositar);
                    break;

                case 2:
                    System.out.print("Ingrese la cantidad a retirar: ");
                    cantidadRetirar = Float.parseFloat(br.readLine());
                    cuenta1.retirar(cantidadRetirar);
                    break;

                case 3:
                    cuenta1.extractoMensual();
                    System.out.println("Extracto mensual calculado correctamente.");
                    break;

                case 4:
                    cuenta1.imprimir();
                    break;

                case 5:
                    System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción inválida, intente nuevamente.");
            }
        } while (opcion != 5);
    }
}
