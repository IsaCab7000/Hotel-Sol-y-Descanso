/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author icaba
 */
package hotel.sol.y.descanso.modulogestionclientes;

import java.util.Scanner;

public class MenuGestionClientes {

    private GestorClientes gestor;
    private Scanner scanner;
    private boolean salir = false;

    public MenuGestionClientes(GestorClientes gestor) {
        this.gestor = gestor;
        this.scanner = new Scanner(System.in);
    }

    public void iniciarMenu() {

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("👉 Seleccione una opción: ");

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> listarClientes();
                case 3 -> editarCliente();
                case 4 -> volverMenuPrincipal();
                default -> System.out.println("❌ Opción inválida");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n====================================");
        System.out.println(" 👤 GESTIÓN DE CLIENTES");
        System.out.println("====================================");
        System.out.println(" 1. Registrar cliente");
        System.out.println(" 2. Listar clientes");
        System.out.println(" 3. Editar cliente");
        System.out.println(" 4. Volver al menú principal");
        System.out.println("====================================");
    }

    // ================= FUNCIONES =================

    private void registrarCliente() {
        try {
            System.out.println("\n--- REGISTRAR CLIENTE ---");

            String cedula = leerTexto("ID: ");
            gestor.validarCedula(cedula);
            if (gestor.existeClientePorCedula(cedula)) {
                throw new IllegalArgumentException("El cliente ya está registrado");
            }   
            String nombres = leerTexto("Nombres: ");
            String apellidos = leerTexto("Apellidos: ");
            String telefono = leerTexto("Teléfono (+599 9999999999): ");
            gestor.validarTelefono(telefono);
            String correo = leerTexto("Correo: ");
            gestor.validarCorreo(correo);

            gestor.registrarCliente(cedula, nombres, apellidos, telefono, correo);

            System.out.println("✅ Cliente registrado");

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void listarClientes() {
        System.out.println("\n--------------------------------- LISTA DE CLIENTES ---------------------------------");

        if (gestor.listarClientes().isEmpty()) {
            System.out.println("⚠️ No hay clientes registrados");
            return;
        }

        System.out.printf("%-12s %-46s %-15s %-24s%n ",
                "ID", "CLIENTE", "TELEFONO", "CORREO");

        gestor.listarClientes().forEach(System.out::println);
    }

    private void editarCliente() {
        try {
            System.out.println("\n--- EDITAR CLIENTE ---");
            String cedula = leerTexto("ID del cliente: ");
            Cliente cliente = gestor.buscarPorCedula(cedula);        
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente no registrado");
            }
            String telefono = leerTexto("Teléfono del cliente (+599 9999999999) : ");
            gestor.validarTelefono(telefono);
            String nombres = leerTexto("Nuevos nombres: ");
            String apellidos = leerTexto("Nuevos apellidos: ");
            String correo = leerTexto("Nuevo correo: ");
            gestor.validarCorreo(correo);
            gestor.editarCliente(cedula, nombres, apellidos, telefono, correo);

            System.out.println("✅ Cliente actualizado");

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void volverMenuPrincipal() {
        System.out.println("\n🔙 Volviendo al menú principal...");
        salir = true;
    }

    // ================= INPUT =================

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Ingrese un número válido");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private void mostrarError(String mensaje) {
        System.out.println("❌ " + mensaje);
    }
}
