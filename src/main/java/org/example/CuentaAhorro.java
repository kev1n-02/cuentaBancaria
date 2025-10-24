package org.example;
/*
Autor: Kevin Yalama
Fecha: 23/10/2025 version: 1.0
Descripcion: Esta clase denominada CuentaAhorro modela una cuenta
que es un subclase de la clase Cuenta. Tiene un nuevo atributo activa
 */
public class CuentaAhorro extends Cuenta {
    /*
    * Atributo que identifica si una cuenta esta activa, lo esta
    * si el saldo es superior a 18 dolares
    * */
    private boolean activa;
    /*
    * Constructor de la clase Cuenta Ahorros
    * @param saldo parametro que define el sado la cuenta
    * @param tas Parametro que define la tasa anual de interes de la cuenta de ahorro
    * */
    public  CuentaAhorro(float saldo, float tasa) {
        super(saldo, tasa);
        if(saldo < 10){
            activa = false;
        }
        else
            activa = true;
    }
    /*
    * Metodo que recibe una cantidad de dinero a consignar o depositar y actualiza
    * el saldo de la cuenta
    * @param saldo parametro que define la cantidad a consignar en una cuenta de ahorros
    * */
    public void depositar(float cantidad){
        if(activa){
            super.depositar(cantidad);
        }
    }
    /*
    * Metodo que recibe una cantiidad de dinero a retirar y actualiza el saldo de la cuenta
    * @param saldo parametro que define la cantidad a retirar de una cuenta de ahorros
    * */
    public void  retirar(float cantidad){
        if (activa)
            super.retirar(cantidad);
    }
    /*
    * Metodo que genera el extracto mensual de una cuenta de ahorros
    * */
    public void extractoMensual(){
        if(numeroRetiros>4){
            comisionMensual = numeroRetiros+((numeroRetiros - 4) * 1);
        }
        super.extractoMensual();
        if(saldo < 10)
            activa = false;
    }
    /*
     * Metodo que muestra en la pantallla los datos de una cuenta de ahorros
     * */
    public void imprimir(){
        System.out.println("Saldo = $ " + saldo);
                System.out.println("Comision mensual = $ " + comisionMensual);
                System.out.println("Numero de transacciones = $ " +(numeroDepositos + numeroRetiros));
        System.out.println();
    }
}

