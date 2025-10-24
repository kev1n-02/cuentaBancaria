package org.example;
/*
autor: Aaron Lopez y Kevin Yalama
fecha: 23/10/2025 version: 1.0
descripcion: Implementacion de la clase Cuenta que va a tener los siguientes atributos: saldo tipo flotante
se inicia en 0, numero de consignaciones tipo enter, numero de retiros tipo entero, tasa anual tipo flotante
 */
public class Cuenta {
    // Atributo saldo
    protected float saldo;
    // Atributo numero de deposito
    protected int numeroDepositos = 0;
    // Atributo numero de retiros
    protected int numeroRetiros = 0;
    // Atributo tasa anual
    protected float tasaAnual;
    // Atributo comision mensual
    protected float comisionMensual = 0;


    /*
     * Constructor de la clase Cuenta
     * @param saldo parametro que define el sado la cuenta
     * @param tasaAnual parametro que define la tasa anual de interes de la cuenta
     * */

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    /*
     * El metodo depositar recibe una cantidad de dinero a depositar y actualiza el saldo
     * @param cantidad parametro que depositar el usuario
     * */
    public void depositar(float cantidad) {
        //Actualizar el saldo
        saldo = cantidad + saldo;
        //Actualizo el numero de despositos
        numeroDepositos += 1;
    }

    /*
     * El  metodo retirar recibe una cantidad de dinero a retirar y actualiza el saldo
     * @param resive cantidad parametro que retirar el usuario
     * */

    public void retirar(float cantidad) {
        //Actualizar el saldo
        float nuevoSaldo = saldo - cantidad;
        //hago una condicion para verificar el saldo de la cuenta
        if (nuevoSaldo >= 0) {
            // Actualizo el saldo
            saldo = nuevoSaldo;
            // Sumamos el numero de retiros
            numeroRetiros = numeroRetiros + 1;
        } else {
            System.out.print("El saldo es insuficiente, deposite mas plata");
        }

    }
    /*
     * calcular el interes mensual de la cueta y actualizar el saldo
     * */

    public void calcularInteresMensual(){
        // Calculo el interes mensual
        float intereMensual = tasaAnual / 12;
        // Calculo el interes mensual del saldo
        float interesMensualSaldo = saldo * (intereMensual / 100);
        //Actualizamos el saldo
        saldo = saldo + interesMensualSaldo;
    }

    /*
     * Metodo para generar el extracto mensual
     * */

    public void extractoMensual(){
        //Resto la comision mensual al saldo
        saldo = saldo - comisionMensual;
        //Calculo el interes mensual
        calcularInteresMensual();
        //Reinicio el numero de depositos y retiros
        numeroDepositos = 0;
        numeroRetiros = 0;
        //Reinicio la comision mensual
        comisionMensual = 0;
    }

}