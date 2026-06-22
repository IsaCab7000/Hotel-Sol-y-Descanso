/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotel.sol.y.descanso.modulodecontroldelsistema;

/**
 *
 * @author icaba
 */
import java.util.Scanner;
// IMPORTAR MÓDULOS DEL SISTEMA
import hotel.sol.y.descanso.modulogestiondehabitaciones.*;
import hotel.sol.y.descanso.modulogestiondereservas.*;
import hotel.sol.y.descanso.modulogestionclientes.*;
import hotel.sol.y.descanso.modulogestionfacturacion.*;
import hotel.sol.y.descanso.modulogestionreportes.*;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {

        System.setOut(new PrintStream(System.out, true, "UTF-8"));
        // ==============================
        //   INICIALIZACIÓN DE GESTORES
        // ==============================
        GestorHabitaciones gestorHabitaciones = new GestorHabitaciones();
        GestorClientes gestorClientes = new GestorClientes();
        GestorReservas gestorReservas = new GestorReservas(gestorHabitaciones, gestorClientes );
        GestorFacturas gestorFacturas = new GestorFacturas(gestorReservas, gestorClientes);
        GestorReportes gestorReportes = new GestorReportes(gestorReservas,gestorFacturas,gestorClientes);

        // ==============================
        //        MENÚ PRINCIPAL
        // ==============================
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            
            // ==============================
            // 🔹 INICIALIZACIÓN DE MENÚS
            // ==============================
            MenuGestionHabitaciones menuHabitaciones = new MenuGestionHabitaciones(gestorHabitaciones);

            MenuGestionReservas menuReservas =new MenuGestionReservas(gestorReservas, gestorHabitaciones, gestorClientes);
            MenuGestionFacturacion menuFacturacion = new MenuGestionFacturacion(gestorFacturas, gestorReservas, gestorClientes);
            
            MenuGestionClientes menuClientes =new MenuGestionClientes(gestorClientes);
            MenuGestionReportes menuReportes = new MenuGestionReportes(gestorReportes);
            
            mostrarMenuPrincipal();

            opcion = leerEntero(scanner, "👉 Seleccione una opción: ");

            switch (opcion) {

                case 1 -> {
                    // 🔹 MÓDULO HABITACIONES
                    menuHabitaciones.iniciarMenu();
                }

                case 2 -> {
                    // 🔹 MÓDULO RESERVAS
                    menuReservas.iniciarMenu();
                }

                case 3 -> {
                    // 🔹 MÓDULO Clientes
                    menuClientes.iniciarMenu();
                }
                
                case 4 -> {
                    menuFacturacion.iniciarMenu();
                }
                
                case 5 -> {
                    menuReportes.iniciarMenu();
                }

                case 6 -> {
                    System.out.println("👋 Saliendo...");
                }

                default -> {
                    System.out.println("❌ Opción inválida");
                }
            }

        } while (opcion != 6);
    }

    // ==============================
    // 🔹 MÉTODOS AUXILIARES (UI)
    // ==============================

    private static void mostrarMenuPrincipal() {
        System.out.println("\n====================================");
        System.out.println(" 🏨 SISTEMA HOTEL SOL Y DESCANSO");
        System.out.println("====================================");
        System.out.println(" 1. Gestión de Habitaciones");
        System.out.println(" 2. Gestión de Reservas");
        System.out.println(" 3. Gestión de Clientes");
        System.out.println(" 4. Gestión de Facturación");
        System.out.println(" 5. Reportes");
        System.out.println(" 6. Salir del sistema");
        System.out.println("====================================");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Ingrese un número válido");
            }
        }
    }
}
