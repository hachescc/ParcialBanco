/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author hugo_ale.chavarro
 */
public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(String numero, String nombreDueño, Fecha fechaApertura) {
        super(numero, nombreDueño, fechaApertura);
    }

    @Override
    public boolean retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso de $" + monto + ". Saldo restante: $" + this.saldo);
            return true;
        } else {
            System.out.println("Fondos insuficientes o monto inválido para retirar.");
            return false;
        }
    }

    @Override
    public String toString() {
        return "--- CUENTA DE AHORROS ---\n" + 
               super.toString();
    }
}