/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author icaba
 */
package hotel.sol.y.descanso.modulogestionfacturacion;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

import hotel.sol.y.descanso.modulogestiondereservas.*;
import hotel.sol.y.descanso.modulogestionclientes.*;

public class Factura {

    private String idFactura;
    private Cliente cliente;
    private List<Reserva> reservas;
    
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal descuento;
    private BigDecimal total;

    private LocalDate fecha;

    public Factura(String idFactura,
                   Cliente cliente,
                   List<Reserva> reservas,
                   BigDecimal subtotal,
                   BigDecimal iva,
                   BigDecimal descuento,
                   BigDecimal total) {

        this.idFactura = idFactura;
        this.cliente = cliente;
        this.reservas = reservas;
        this.subtotal = subtotal;
        this.iva = iva;
        this.descuento = descuento;
        this.total = total.setScale(2, RoundingMode.HALF_UP);
        this.fecha = LocalDate.now();
    }

    // 🧾 VISTA DE FACTURA (FORMATO PROFESIONAL)
    public String generarVistaFactura() {

        StringBuilder sb = new StringBuilder();

        sb.append("\n========================================\n");
        sb.append("           FACTURA HOTEL\n");
        sb.append("========================================\n");
        sb.append("Factura: ").append(idFactura).append("\n");
        sb.append("Fecha: ").append(fecha).append("\n\n");

        sb.append("Cliente: ").append(cliente.getNombreCompleto()).append("\n");
        sb.append("Cédula: ").append(cliente.getCedula()).append("\n");
        sb.append("Teléfono: ").append(cliente.getTelefono()).append("\n");
        sb.append("Correo: ").append(cliente.getCorreo()).append("\n\n");

        sb.append("------------- DETALLE ------------------\n");

        for (Reserva r : reservas) {
            sb.append("Reserva ID: ").append(r.getIdReserva())
              .append(" | Habitación: ").append(r.getNumeroHabitacion())
              .append(" | Desde: ").append(r.getFechaEntrada())
              .append(" | Hasta: ").append(r.getFechaSalida())
              .append(" | Total: $").append(r.getTotal())
              .append("\n");
        }

        sb.append("----------------------------------------\n");

        sb.append(String.format("Subtotal: $%.2f\n", subtotal));
        sb.append(String.format("IVA: $%.2f\n", iva));
        sb.append(String.format("Descuento: $%.2f\n", descuento));
        sb.append(String.format("TOTAL: $%.2f\n", total));

        sb.append("========================================\n");

        return sb.toString();
    }

    // 📁 EXPORTAR A CSV
    public String toCSV() {
        return idFactura + "," +
               cliente.getCedula() + "," +
               cliente.getNombreCompleto() + "," +
               subtotal + "," +
               iva + "," +
               descuento + "," +
               total + "," +
               fecha;
    }

    // 🔓 GETTERS NECESARIOS (para GestorFacturas y PDF)

    public String getIdFactura() {
        return idFactura;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}