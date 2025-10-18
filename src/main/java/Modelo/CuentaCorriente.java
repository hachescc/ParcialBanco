/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author hugo_ale.chavarro
 */
public class CuentaCorriente extends Cuenta {
    private double cupoSobregiro;

    public CuentaCorriente(String numero, String nombreDueño, Fecha fechaApertura, double cupoSobregiro) {
        super(numero, nombreDueño, fechaApertura);
        this.cupoSobregiro = cupoSobregiro;
    }
    
    public double getCupoSobregiro() {
        return cupoSobregiro;
    }
    
    @Override
    public boolean retirar(double monto) {
        if (monto > 0) {
            if (this.saldo >= monto) {
                this.saldo -= monto;
                System.out.println("Retiro exitoso de $" + monto + ". Saldo restante: $" + this.saldo);
                return true;
            } else {
                double saldoDisponibleTotal = this.saldo + this.cupoSobregiro;
                if (saldoDisponibleTotal >= monto) {
                    this.saldo -= monto; // El saldo quedará negativo
                    System.out.println("Retiro exitoso con sobregiro de $" + monto + ". Nuevo saldo: $" + this.saldo);
                    return true;
                } else {
                    System.out.println("Fondos insuficientes, incluso con sobregiro.");
                    return false;
                }
            }
        } else {
            System.out.println("El monto a retirar debe ser positivo.");
            return false;
        }
    }
    
    @Override
    public String toString() {
        return "--- CUENTA CORRIENTE ---\n" + 
               super.toString() + "\nCupo de Sobregiro: $" + String.format("%.2f", cupoSobregiro);
    }
}