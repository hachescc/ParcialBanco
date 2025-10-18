/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author hugo_ale.chavarro
 */
public abstract class Cuenta {
    protected String numero;
    protected String nombreDueño;
    protected Fecha fechaApertura;
    protected double saldo;

    public Cuenta(String numero, String nombreDueño, Fecha fechaApertura) {
        this.numero = numero;
        this.nombreDueño = nombreDueño;
        this.fechaApertura = fechaApertura;
        this.saldo = 0.0;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public String getNumero() {
        return numero;
    }

    public String getNombreDueño() {
        return nombreDueño;
    }

    public void consignar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Consignación exitosa de $" + monto + ". Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("El monto a consignar debe ser positivo.");
        }
    }

    public void consignar(double monto, String ciudad) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Consignación de $" + monto + " realizada desde " + ciudad + ". Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("El monto a consignar debe ser positivo.");
        }
    }

    public abstract boolean retirar(double monto);
    
    
    @Override
    public String toString() {
        return "Número de cuenta: " + numero + 
               "\nDueño: " + nombreDueño + 
               "\nFecha de apertura: " + fechaApertura.toString() +
               "\nSaldo: $" + String.format("%.2f", saldo);
    }
}