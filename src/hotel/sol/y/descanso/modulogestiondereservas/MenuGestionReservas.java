/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template*/

//autor: @isacaba


package hotel.sol.y.descanso.modulogestiondereservas;

import hotel.sol.y.descanso.modulogestiondehabitaciones.*;
import hotel.sol.y.descanso.modulogestionclientes.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuGestionReservas {

    private GestorReservas gestor;
    private Scanner scanner;
    private boolean salir = false;
    String nombres ;
    String apellidos;
    String telefono;
    String correo;
    

    private final GestorHabitaciones gestorHabitaciones;
    private final GestorClientes gestorClientes;

    public MenuGestionReservas(GestorReservas gestor,
                               GestorHabitaciones gestorHabitaciones,
                               GestorClientes gestorClientes) {

        this.gestor = gestor;
        this.scanner = new Scanner(System.in);
        this.gestorHabitaciones = gestorHabitaciones;
        this.gestorClientes = gestorClientes;
    }

    public void iniciarMenu() {

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("👉 Seleccione una opción: ");

            switch (opcion) {
                case 1 -> crearReserva();
                case 2 -> listarReservasCliente();
                case 3 -> listarTodasReservas(); 
                case 4 -> cancelarReserva();
                case 5 -> finalizarReserva();
                case 6 -> volverMenuPrincipal();
                default -> System.out.println("❌ Opción inválida");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n====================================");
        System.out.println(" 🏨 GESTIÓN DE RESERVAS");
        System.out.println("====================================");
        System.out.println(" 1. Crear reserva");
        System.out.println(" 2. Listar reservas de un cliente");
        System.out.println(" 3. Listar TODAS las reservas"); 
        System.out.println(" 4. Cancelar reserva");
        System.out.println(" 5. Finalizar reserva");
        System.out.println(" 6. Volver al menú principal");
        System.out.println("====================================");
    }

    private void crearReserva() {
        try {
            System.out.println("\n--------------------- CREAR RESERVA -------------------");
            System.out.println("\n-------------- Seleccione una Habitacion --------------");
            int numeroHabitacion = leerEntero("Ingrese el número de la habitación: ");

            Habitacion habitacion = gestorHabitaciones.buscarHabitacionPorNumero(numeroHabitacion);

            if (habitacion == null) {
                System.out.println("❌ La habitación no existe");
                return;
            }

            if (habitacion.getEstado() == EstadoHabitacion.OCUPADA ||
                habitacion.getEstado() == EstadoHabitacion.MANTENIMIENTO ||
                habitacion.getEstado() == EstadoHabitacion.RESERVADA) {

                System.out.println("❌ La habitación no está disponible");
                return;
            }

            /*TipoHabitacion tipo = habitacion.getTipo();
            
            System.out.println("Habitacion de tipo: "+ tipo);
             
            int personas = leerEntero("Ingrese el número de personas a registrar: ");
             
            switch (tipo) {
                case INDIVIDUAL:
                    if (personas != 1) {
                        System.out.println("❌ Exceso de personas en la habitación INDIVIDUAL");
                        return;
                    }
                    break;

                case DOBLE:
                    if (personas != 4) {
                        System.out.println("❌ Exceso de personas en la habitación DOBLE");
                        return;
                    }
                    break;

                case FAMILIAR:
                    if (personas != 6) {
                        System.out.println("❌ Exceso de personas en la habitación FAMILIAR");
                        return;
                    }
                    break;
                }*/ 

            LocalDate entrada = LocalDate.parse(
                    leerTexto("Fecha entrada (YYYY-MM-DD): ")
            );

            if (entrada.isBefore(LocalDate.now())) {
                System.out.println("❌ La fecha de entrada no puede ser pasada");
                return;
            }

            LocalDate salida = LocalDate.parse(
                    leerTexto("Fecha salida (YYYY-MM-DD): ")
            );

            if (salida.isBefore(entrada)) {
                System.out.println("❌ La fecha de salida no puede ser menor a la entrada");
                return;
            }
            System.out.println("\n------------------- Datos del cliente -----------------");
            String cedula = leerTexto("ID: ");
            gestorClientes.validarCedula(cedula);
            Cliente cliente = gestorClientes.buscarPorCedula(cedula);
            if (cliente!=null){
                String nombres = cliente.getNombres();
                String apellidos = cliente.getApellidos();
                String telefono = cliente.getTelefono();
                String correo = cliente.getCorreo();
            }else{
                String nombres = leerTexto("Nombres: ");
                String apellidos = leerTexto("Apellidos: ");
                String telefono = leerTexto("Teléfono (+599 9999999999): ");
                gestorClientes.validarTelefono(telefono);
                String correo = leerTexto("Correo: ");
                gestorClientes.validarCorreo(correo);
                gestorClientes.registrarCliente(cedula, nombres, apellidos, telefono, correo);
            }


            gestor.crearReserva(cedula,
                    nombres,
                    apellidos,
                    telefono,
                    correo,
                    numeroHabitacion,
                    entrada,
                    salida
            );
           
            System.out.println("✅ Reserva creada correctamente");

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void listarReservasCliente() {
        try     {
            System.out.println("\n--- LISTAR RESERVAS POR CLIENTE ---");
            
            String cedula = leerTexto("Ingrese el ID del cliente: ");
            gestorClientes.validarCedula(cedula);
            Cliente cliente = gestorClientes.buscarPorCedula(cedula);
            /*if (cliente!=null){
                throw new IllegalArgumentException("El cliente no está registrado");
            }*/
            
            String nombrecompleto = cliente.getNombreCompleto();
            List<Reserva> lista = gestor.listarReservaPorCliente(nombrecompleto);

            if (lista.isEmpty()) {
                System.out.println("⚠️ Cliente sin reservas");
                return;
            }

            System.out.printf("%-6s %-20s %-5s %-12s %-12s %-10s %-10s%n",
                    "ID", "CLIENTE", "HAB", "ENTRADA", "SALIDA", "ESTADO", "TOTAL");

            lista.forEach(System.out::println);

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }
   
    private void listarTodasReservas() {
        try {
            System.out.println("\n-------------------------------- TODAS LAS RESERVAS --------------------------------");

            List<Reserva> lista = gestor.listarReservas();

            if (lista.isEmpty()) {
                System.out.println("⚠️ No hay reservas registradas");
                return;
            }

            System.out.printf("%-6s %-30s %-5s %-12s %-12s %-10s%n",
                    "ID", "CLIENTE", "HAB", "ENTRADA", "SALIDA", "ESTADO");
            lista.forEach(r -> System.out.printf("%-6s %-30s %-5s %-12s %-12s %-10s%n",
                    r.getIdReserva(), r.getCliente(), "H"+r.getNumeroHabitacion(),
                    r.getFechaEntrada(), r.getFechaSalida(), r.getEstado()));

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void cancelarReserva() {
        try {
            String id = leerTexto("Ingrese ID de reserva: ");
            gestor.cancelarReserva(id);
            System.out.println("✅ Reserva cancelada");
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void finalizarReserva() {
        try {
            String id = leerTexto("Ingrese ID de reserva: ");
            gestor.finalizarReserva(id);
            System.out.println("✅ Reserva finalizada");
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void volverMenuPrincipal() {
        salir = true;
        System.out.println("\n🔙 Volviendo al menú principal...");
    }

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
