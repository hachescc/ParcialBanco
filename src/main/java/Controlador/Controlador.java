/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;
import Modelo.Cuenta;
import Modelo.CuentaAhorros;
import Modelo.CuentaCorriente;
import Modelo.Fecha;
import Vista.Vista;
import java.util.ArrayList;

/**
 *
 * @author hugo_ale.chavarro
 */
public class Controlador {

    public static void main(String[] args) {
        Vista vista = new Vista();
        
        Fecha fecha1 = new Fecha(10, 5, 2023);
        CuentaAhorros cuentaAhorro = new CuentaAhorros("AH-001", "Sofia Pérez", fecha1);
        
        Fecha fecha2 = new Fecha(15, 8, 2022);
        CuentaCorriente cuentaCorriente = new CuentaCorriente("CC-002", "Juan Ramirez", fecha2, 500000);
        
        
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        cuentas.add(cuentaAhorro);
        cuentas.add(cuentaCorriente);
        
        vista.mostrarMensaje(">>> Realizando operaciones iniciales...");
        
        cuentaAhorro.consignar(200000);
        cuentaCorriente.consignar(100000, "Bogotá");
        
        vista.mostrarSeparador();
        
        for (Cuenta c : cuentas) {
            vista.mostrarMensaje(c.toString());
            vista.mostrarMensaje("\nIntentando retirar $150.000...");
            c.retirar(150000);
            vista.mostrarSeparador();
        }
    }
}