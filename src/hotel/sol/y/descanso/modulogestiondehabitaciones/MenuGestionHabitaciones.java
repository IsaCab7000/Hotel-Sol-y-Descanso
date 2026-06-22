/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.sol.y.descanso.modulogestiondehabitaciones;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MenuGestionHabitaciones {

    private GestorHabitaciones gestor;
    private Scanner scanner;
    private boolean salir = false;;

    public MenuGestionHabitaciones(GestorHabitaciones gestor) {
        this.gestor = gestor;
        this.scanner = new Scanner(System.in);
        this.salir = false;
    }

    public void iniciarMenu() {

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("👉 Seleccione una opción: ");

            switch (opcion) {
                case 1 -> registrarHabitacion();
                case 2 -> listarHabitaciones();
                case 3 -> buscarHabitacionPorNumero();
                case 4 -> buscarHabitacionesPorTipo();
                case 5 -> cambiarEstadoHabitacion();
                case 6 -> ajustarTarifaPorTipo();
                case 7 -> volverMenuPrincipal();
                default -> mostrarError("Opción inválida");
            }
        }
    }

    // ================= UI =================

    private void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println(" 🏨 SISTEMA HOTEL SOL Y DESCANSO");
        System.out.println("========================================");
        System.out.println(" 1. Registrar habitación");
        System.out.println(" 2. Listar habitaciones");
        System.out.println(" 3. Buscar por número");
        System.out.println(" 4. Buscar por tipo");
        System.out.println(" 5. Cambiar estado");
        System.out.println(" 6. Ajustar tarifa");        
        System.out.println(" 7. Volver al menú principal");
        System.out.println("========================================");
    }

    private void mostrarError(String mensaje) {
        System.out.println("❌ " + mensaje);
    }

    private void mostrarExito(String mensaje) {
        System.out.println("✅ " + mensaje);
    }

    // ================= INPUT SEGURO =================
    private void volverMenuPrincipal() {
        salir = true;
        System.out.println("\n🔙 Volviendo al menú principal...");
    }
    
    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (Exception e) {
                mostrarError("Ingrese un número válido");
            }
        }
    }

    private BigDecimal leerDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String input = scanner.nextLine();
                return new BigDecimal(input);
            } catch (Exception e) {
                mostrarError("Ingrese un número decimal válido");
            }
        }
    }

    // ================= FUNCIONES =================

    private void registrarHabitacion() {
       try {
           System.out.println("\n--- REGISTRAR HABITACIÓN ---");

           // Número de habitación
           int numero = leerEntero("Número (1-20): ");
           if (numero <= 0 || numero > 20) {
            throw new IllegalArgumentException("El número debe estar entre 1 y 20");
           }
           
            if (gestor.buscarHabitacionPorNumero(numero) != null) {
            throw new IllegalArgumentException(
                "La habitación H" + String.format("%03d", numero) + " ya está registrada");
            }

           // 🔹 Selección de tipo
           System.out.println("Tipo:");
           System.out.println("1. INDIVIDUAL ($" + TipoHabitacion.INDIVIDUAL.getTarifaBase() + ")");
           System.out.println("2. DOBLE ($" + TipoHabitacion.DOBLE.getTarifaBase() + ")");
           System.out.println("3. FAMILIAR ($" + TipoHabitacion.FAMILIAR.getTarifaBase() + ")");

           TipoHabitacion tipo = obtenerTipoHabitacion(leerEntero("Seleccione: "));

           // Tarifa automática desde el enum
           BigDecimal tarifa = tipo.getTarifaBase();

           // Estado automático
           EstadoHabitacion estado = EstadoHabitacion.DISPONIBLE;

           // Crear habitación consistente con tu constructor actual
           Habitacion habitacion = new Habitacion(numero, tipo, estado, tarifa);

           // Mostrar info al usuario
           System.out.println("\n📌 Detalles:");
           System.out.println("Código: " + habitacion.getCodigo());
           System.out.println("Tipo: " + tipo);
           System.out.println("Estado: " + estado);
           System.out.println("Tarifa asignada: $" + tarifa);
           
            // Registrar en el gestor
           gestor.registrarHabitacion(habitacion);

           mostrarExito("Habitación registrada correctamente");

       } catch (Exception e) {
           mostrarError(e.getMessage());
       }
   }

    public void mostrarHabitacionesEnTabla(List<Habitacion> habitaciones) {
        System.out.println("\n------------- LISTA DE HABITACIONES -------------");
        // Encabezado
        System.out.printf("%-8s %-10s %-15s %-10s%n", 
                "CODIGO", "TIPO", "ESTADO", "TARIFA");

        System.out.println("--------------------------------------------------");

        // Filas
        for (Habitacion h : habitaciones) {
            System.out.printf("%-8s %-10s %-15s $%-10.2f%n",
                    h.getCodigo(),
                    h.getTipo(),
                    h.getEstado(),
                    h.getTarifaBase());
        }
    }    
    
    private void listarHabitaciones() {
        List<Habitacion> lista = gestor.listarHabitaciones();

        if (lista.isEmpty()) {
            System.out.println("⚠️ No hay habitaciones registradas");
        } else {
            mostrarHabitacionesEnTabla(gestor.listarHabitaciones());
        }
    }

    private void buscarHabitacionPorNumero() {
        try {
            System.out.println("\n--- BUSCAR HABITACIÓN ---");

            int numero = leerEntero("Número: ");
            Habitacion h = gestor.buscarHabitacionPorNumero(numero);

            if (h == null) {
                System.out.println("⚠️ Habitación no registrada o no encontrada");
            } else {
                System.out.println("🔍 Resultado:");
                System.out.println("\n------------- LISTA DE HABITACIONES -------------");
                // Encabezado
                System.out.printf("%-8s %-10s %-15s %-10s%n","CODIGO", "TIPO", "ESTADO", "TARIFA");
                System.out.println("--------------------------------------------------");
                System.out.printf("%-8s %-10s %-15s $%-10.2f%n",h.getCodigo(),h.getTipo(), h.getEstado(), h.getTarifaBase()); 
            }

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void buscarHabitacionesPorTipo() {
        try {
            System.out.println("\n--- BUSCAR POR TIPO ---");

            System.out.println("1. INDIVIDUAL");
            System.out.println("2. DOBLE");
            System.out.println("3. FAMILIAR");

            TipoHabitacion tipo = obtenerTipoHabitacion(leerEntero("Seleccione: "));
            List<Habitacion> lista = gestor.buscarHabitacionesPorTipo(tipo);

            if (lista.isEmpty()) {
                System.out.println("⚠️ No hay habitaciones de ese tipo");
            } else {
                mostrarHabitacionesEnTabla(lista); // ✅ consistente
            }

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void cambiarEstadoHabitacion() {
    try {
        int numero = leerEntero("Número de habitación: ");
        if (gestor.buscarHabitacionPorNumero(numero) == null) {
            throw new IllegalArgumentException(
                "La habitación H" + String.format("%03d", numero) + " no está registrada");
            }

        System.out.println("1. DISPONIBLE");
        System.out.println("2. OCUPADA");
        System.out.println("3. MANTENIMIENTO");

        int opcion = leerEntero("Seleccione estado: ");

        EstadoHabitacion estado = switch (opcion) {
            case 1 -> EstadoHabitacion.DISPONIBLE;
            case 2 -> EstadoHabitacion.OCUPADA;
            case 3 -> EstadoHabitacion.MANTENIMIENTO;
            default -> throw new IllegalArgumentException("Opción inválida");
        };

        gestor.cambiarEstadoHabitacion(numero, estado);

        System.out.println("Estado actualizado");

    } catch (Exception e) {
        mostrarError(e.getMessage());
    }
}
    
    private void ajustarTarifaPorTipo() {
        try {
            System.out.println("\n--- AJUSTAR TARIFA ---");

            TipoHabitacion[] tipos = TipoHabitacion.values();

            for (int i = 0; i < tipos.length; i++) {
                System.out.println((i + 1) + ". " + tipos[i] +
                        " ($" + tipos[i].getTarifaBase() + ")");
            }

            int opcion = leerEntero("Seleccione tipo: ");

            if (opcion < 1 || opcion > tipos.length) {
                System.out.println("Opción inválida");
                return;
            }

            TipoHabitacion tipo = tipos[opcion - 1];

            BigDecimal nuevaTarifa = leerDecimal("Nueva tarifa: ");

            gestor.actualizarTarifaPorTipo(tipo, nuevaTarifa);

            System.out.println("Tarifa actualizada correctamente");

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    // ================= ENUM HELPERS =================

    private TipoHabitacion obtenerTipoHabitacion(int opcion) {
        return switch (opcion) {
            case 1 -> TipoHabitacion.INDIVIDUAL;
            case 2 -> TipoHabitacion.DOBLE;
            case 3 -> TipoHabitacion.FAMILIAR;
            default -> throw new IllegalArgumentException("Tipo inválido");
        };
    }

    /*private EstadoHabitacion obtenerEstadoHabitacion(int opcion) {
        return switch (opcion) {
            case 1 -> EstadoHabitacion.DISPONIBLE;
            case 2 -> EstadoHabitacion.MANTENIMIENTO;
            default -> throw new IllegalArgumentException("Estado inválido");
        };
    }*/
}