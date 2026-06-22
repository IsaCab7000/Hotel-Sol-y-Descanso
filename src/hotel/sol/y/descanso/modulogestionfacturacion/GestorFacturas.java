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

import java.io.FileWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;




public class GestorFacturas {
    private List<Factura> facturas = new ArrayList<>();
    private BigDecimal iva = new BigDecimal("0.12");
    private BigDecimal descuento = BigDecimal.ZERO;

    // 🔥 REFERENCIAS A OTROS MÓDULOS
    private GestorReservas gestorReservas;
    private GestorClientes gestorClientes;

    // 🔥 CONSTRUCTOR NECESARIO
    public GestorFacturas(GestorReservas gestorReservas, GestorClientes gestorClientes) {
        this.facturas = new ArrayList<>();
        this.gestorReservas = gestorReservas;
        this.gestorClientes = gestorClientes;
    }

    
    // 🔧 CONFIGURACIÓN DINÁMICA
    public void ajustarIVA(BigDecimal nuevoIVA) {
        this.iva = nuevoIVA;
    }

    public void ajustarDescuento(BigDecimal nuevoDesc) {
        this.descuento = nuevoDesc;
    }

    // 🔥 FACTURA POR MÚLTIPLES RESERVAS (MISMO DÍA)
    public Factura emitirFactura(Cliente cliente, List<Reserva> reservas) {

        if (reservas.isEmpty()) {
            throw new IllegalArgumentException("No hay reservas para facturar");
        }

        // 📊 SUBTOTAL
        BigDecimal subtotal = reservas.stream()
                .map(Reserva::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal valorIVA = subtotal.multiply(iva);
        BigDecimal valorDesc = subtotal.multiply(descuento);

        BigDecimal total = subtotal
                .add(valorIVA)
                .subtract(valorDesc)
                .setScale(2, RoundingMode.HALF_UP);

        Factura factura = new Factura(
                UUID.randomUUID().toString(),
                cliente,
                reservas,
                subtotal,
                valorIVA,
                valorDesc,
                total
        );

        facturas.add(factura);

        guardarCSV(factura);
        //generarPDF(factura);

        // 🔄 CAMBIO DE ESTADOS
        for (Reserva r : reservas) {
            r.finalizar();
        }

        return factura;
    }

    // 📅 FILTRAR RESERVAS DEL MISMO DÍA
    public List<Reserva> obtenerReservasDelDia(List<Reserva> todas, String cliente) {

        LocalDate hoy = LocalDate.now();

        return todas.stream()
                .filter(r -> r.getCliente().equals(cliente))
                .filter(r -> r.getFechaEntrada().equals(hoy))
                .filter(r -> r.getEstado() == EstadoReserva.ACTIVA)
                .toList();
    }

    // 📁 CSV
    private void guardarCSV(Factura f) {
        try (FileWriter fw = new FileWriter("facturas.csv", true)) {
            fw.write(f.toCSV() + "\n");
        } catch (Exception e) {
            System.out.println("❌ Error CSV");
        }
    }
    
    public List<Factura> obtenerFacturas() {
    return facturas;
}

    // 📄 PDF REAL CON ITEXT
    /*private void generarPDF(Factura f) {

        try {
            Document doc = new Document();
            PdfWriter.getInstance(doc,
                    new java.io.FileOutputStream("factura_" + f.getIdFactura() + ".pdf"));

            doc.open();

            doc.add(new Paragraph("FACTURA HOTEL SOL Y DESCANSO\n\n"));

            doc.add(new Paragraph("Factura: " + f.getIdFactura()));
            doc.add(new Paragraph("Fecha: " + f.getFecha()));

            doc.add(new Paragraph("\nCliente: " + f.getCliente().getNombreCompleto()));
            doc.add(new Paragraph("Cédula: " + f.getCliente().getCedula()));
            doc.add(new Paragraph("Teléfono: " + f.getCliente().getTelefono()));
            doc.add(new Paragraph("Correo: " + f.getCliente().getCorreo()));

            doc.add(new Paragraph("\nDETALLE:\n"));

            for (Reserva r : f.getReservas()) {
                doc.add(new Paragraph(
                        "Reserva: " + r.getIdReserva() +
                        " | Hab: " + r.getNumeroHabitacion() +
                        " | Total: $" + r.getTotal()
                ));
            }

            doc.add(new Paragraph("\nSubtotal: $" + f.getSubtotal()));
            doc.add(new Paragraph("IVA: $" + f.getIva()));
            doc.add(new Paragraph("Descuento: $" + f.getDescuento()));
            doc.add(new Paragraph("TOTAL: $" + f.getTotal()));

            doc.close();

        } catch (Exception e) {
            System.out.println("❌ Error generando PDF real");
        }
    }*/
}