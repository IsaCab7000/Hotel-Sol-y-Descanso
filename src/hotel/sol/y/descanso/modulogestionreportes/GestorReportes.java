/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author icaba
 */
package hotel.sol.y.descanso.modulogestionreportes;

import java.util.*;
import java.math.BigDecimal;

import hotel.sol.y.descanso.modulogestiondereservas.*;
import hotel.sol.y.descanso.modulogestionfacturacion.*;
import hotel.sol.y.descanso.modulogestionclientes.*;

public class GestorReportes {

    private GestorReservas gestorReservas;
    private GestorFacturas gestorFacturas;
    private GestorClientes gestorClientes;

    public GestorReportes(GestorReservas reservas,
                          GestorFacturas facturas,
                          GestorClientes clientes) {

        this.gestorReservas = reservas;
        this.gestorFacturas = facturas;
        this.gestorClientes = clientes;
    }

    // 🔥 1. REPORTE RESERVAS ACTIVAS
    public Reporte generarReporteReservasActivas() {

        StringBuilder sb = new StringBuilder();

        List<Reserva> reservas = gestorReservas.listarReservas(); // usa tu método existente

        for (Reserva r : reservas) {
            if (r.getEstado()==EstadoReserva.ACTIVA) { // 🔥 importante
                sb.append("Reserva: ").append(r.getIdReserva())
                  .append(" | Cliente: ").append(r.getCliente())
                  .append(" | Habitación: ").append(r.getNumeroHabitacion())
                  .append("\n");
            }
        }

        return new Reporte("Reservas Activas", sb.toString());
    }

    // 🔥 2. REPORTE FACTURAS
    public Reporte generarReporteFacturas() {

        StringBuilder sb = new StringBuilder();

        for (Factura f : gestorFacturas.obtenerFacturas()) {
            sb.append("Factura: ").append(f.getIdFactura())
              .append(" | Cliente: ").append(f.getCliente().getNombreCompleto())
              .append(" | Total: ").append(f.getTotal())
              .append("\n");
        }

        return new Reporte("Facturas Generadas", sb.toString());
    }

    // 🔥 3. INGRESOS TOTALES (BigDecimal)
    public Reporte generarReporteIngresos() {

        BigDecimal total = BigDecimal.ZERO;

        for (Factura f : gestorFacturas.obtenerFacturas()) {
            total = total.add(f.getTotal());
        }

        return new Reporte("Ingresos Totales", "Total generado: $" + total);
    }

    // 🔥 4. CLIENTES FRECUENTES
    public Reporte generarReporteClientesFrecuentes() {

        Map<String, Integer> contador = new HashMap<>();

        for (Factura f : gestorFacturas.obtenerFacturas()) {

            String cedula = f.getCliente().getCedula();

            contador.put(cedula, contador.getOrDefault(cedula, 0) + 1);
        }

        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, Integer> entry : contador.entrySet()) {
            sb.append("Cliente: ").append(entry.getKey())
              .append(" | Facturas: ").append(entry.getValue())
              .append("\n");
        }

        return new Reporte("Clientes Frecuentes", sb.toString());
    }
}
