/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import Vista.Vista;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import Modelo.CuentaAhorros;
import Modelo.CuentaCorriente;
import Modelo.Fecha;

/**
 *
 * @author hugo_ale.chavarro
 */
public class ParcialBancoTest {
    private CuentaAhorros cuentaAhorros;
    private CuentaCorriente cuentaCorriente;

    @BeforeEach
    public void setUp() {
        Fecha fecha = new Fecha(1, 1, 2025);
        cuentaAhorros = new CuentaAhorros("TEST-AH-01", "Tester Ahorro", fecha);
        cuentaCorriente = new CuentaCorriente("TEST-CC-01", "Tester Corriente", fecha, 200.0);
    }


    @Test
    public void testConsignarAhorros() {
        cuentaAhorros.consignar(100.0);
        assertEquals(100.0, cuentaAhorros.getSaldo());
    }

    @Test
    public void testRetirarAhorrosExitoso() {
        cuentaAhorros.consignar(100.0);
        boolean resultado = cuentaAhorros.retirar(50.0);
        assertTrue(resultado);
        assertEquals(50.0, cuentaAhorros.getSaldo());
    }
    
    @Test
    public void testRetirarAhorrosFallido() {
        cuentaAhorros.consignar(50.0);
        boolean resultado = cuentaAhorros.retirar(100.0);
        assertFalse(resultado);
        assertEquals(50.0, cuentaAhorros.getSaldo());
    }
    
    @Test
    public void testRetirarCorrienteConSobregiro() {
        cuentaCorriente.consignar(50.0);
        boolean resultado = cuentaCorriente.retirar(150.0);
        assertTrue(resultado);
        assertEquals(-100.0, cuentaCorriente.getSaldo());
    }

    
    @Test
    public void testTransferenciaEntreCuentas() {

        assertEquals(0.0, cuentaAhorros.getSaldo());
        assertEquals(0.0, cuentaCorriente.getSaldo());
        
        cuentaCorriente.consignar(500.0);
        
        boolean retiroAhorros = cuentaAhorros.retirar(100.0);
        
        assertFalse(retiroAhorros, "No debería poder retirar de ahorros si no tiene saldo.");
        assertEquals(0.0, cuentaAhorros.getSaldo(), "El saldo de ahorros no debió cambiar.");
        assertEquals(500.0, cuentaCorriente.getSaldo(), "El saldo de corriente debe ser el consignado.");
    }

}
