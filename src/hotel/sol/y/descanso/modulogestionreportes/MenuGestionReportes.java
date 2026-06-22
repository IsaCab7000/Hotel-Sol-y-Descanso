/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author icaba
 */
package hotel.sol.y.descanso.modulogestionreportes;

import java.util.Scanner;

public class MenuGestionReportes {

    private GestorReportes gestor;

    public MenuGestionReportes(GestorReportes gestor) {
        this.gestor = gestor;
    }

    public void iniciarMenu() {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("""
                ====================================
                📊 MÓDULO DE REPORTES
                ====================================
                1. Reservas activas
                2. Facturas generadas
                3. Ingresos totales
                4. Clientes frecuentes
                5. Volver
                ====================================
            """);

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1 -> mostrar(gestor.generarReporteReservasActivas());
                case 2 -> mostrar(gestor.generarReporteFacturas());
                case 3 -> mostrar(gestor.generarReporteIngresos());
                case 4 -> mostrar(gestor.generarReporteClientesFrecuentes());

                case 5 -> System.out.println("🔙 Volviendo...");

                default -> System.out.println("❌ Opción inválida");
            }

        } while (opcion != 5);
    }

    private void mostrar(Reporte r) {
        System.out.println(r.generarVista());
    }
}