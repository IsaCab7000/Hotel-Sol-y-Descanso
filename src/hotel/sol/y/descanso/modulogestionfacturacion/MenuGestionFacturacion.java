/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author icaba
 */

package hotel.sol.y.descanso.modulogestionfacturacion;

import hotel.sol.y.descanso.modulogestionclientes.*;
import hotel.sol.y.descanso.modulogestiondereservas.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MenuGestionFacturacion {

    private GestorFacturas gestorFacturas;
    private GestorReservas gestorReservas;
    private GestorClientes gestorClientes;

    private Scanner sc = new Scanner(System.in);
    private boolean salir = false;

    public MenuGestionFacturacion(GestorFacturas gf,
                                 GestorReservas gr,
                                 GestorClientes gc) {
        this.gestorFacturas = gf;
        this.gestorReservas = gr;
        this.gestorClientes = gc;
    }

    public void iniciarMenu() {

        while (!salir) {

            System.out.println("\n====== FACTURACIÓN ======");
            System.out.println("1. Emitir factura");
            System.out.println("2. Ajustar IVA");
            System.out.println("3. Ajustar descuento");
            System.out.println("4. Volver");

            int op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> emitirFactura();
                case 2 -> ajustarIVA();
                case 3 -> ajustarDescuento();
                case 4 -> salir = true;
            }
        }
    }

    private void emitirFactura() {

        try {
            String cedula = leer("Cédula del cliente: ");
            gestorClientes.validarCedula(cedula);

            Cliente cliente = gestorClientes.buscarPorCedula(cedula);

            if (cliente == null) {
                throw new IllegalArgumentException("Cliente no existe");
            }

            List<Reserva> reservas =
                    gestorFacturas.obtenerReservasDelDia(
                            gestorReservas.listarReservaPorCliente(cliente.getNombreCompleto()), cliente.getNombreCompleto());

            if (reservas.isEmpty()) {
                System.out.println("❌ No hay reservas ACTIVAS para hoy");
                return;
            }

            reservas.forEach(System.out::println);

            Factura f = gestorFacturas.emitirFactura(cliente, reservas);

            System.out.println(f.generarVistaFactura());

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void ajustarIVA() {
        gestorFacturas.ajustarIVA(new BigDecimal(leer("Nuevo IVA: ")));
    }

    private void ajustarDescuento() {
        gestorFacturas.ajustarDescuento(new BigDecimal(leer("Nuevo descuento: ")));
    }

    private String leer(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}