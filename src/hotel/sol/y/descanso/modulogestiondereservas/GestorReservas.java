/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.sol.y.descanso.modulogestiondereservas;

import hotel.sol.y.descanso.modulogestiondehabitaciones.*;
import hotel.sol.y.descanso.modulogestionclientes.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class GestorReservas {

    private final List<Reserva> reservas = new ArrayList<>();
    private int contador = 1;
    private final GestorHabitaciones gestorHabitaciones;
    private final GestorClientes gestorClientes; 

    public GestorReservas(GestorHabitaciones gestorHabitaciones, GestorClientes gestorClientes) {
        this.gestorHabitaciones = gestorHabitaciones;
        this.gestorClientes = gestorClientes;
    }

    private String generarId() {
        return String.format("R%03d", contador++);
    }

    public void crearReserva(String cedula, String nombres, String apellidos, String telefono, String correo,
                             int numeroHabitacion, LocalDate entrada, LocalDate salida) {

        Cliente cliente;
        if (gestorClientes.existeClientePorCedula(cedula)) {
            cliente = gestorClientes.buscarPorCedula(cedula);
        } else {
            cliente = gestorClientes.registrarCliente(cedula, nombres, apellidos, telefono, correo);
        }

        if (entrada == null || salida == null)
            throw new IllegalArgumentException("Fechas inválidas");

        if (entrada.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("La fecha de entrada no puede ser pasada");

        if (salida.isBefore(entrada))
            throw new IllegalArgumentException("La fecha de salida no puede ser menor a la entrada");

        Habitacion h = gestorHabitaciones.buscarHabitacionPorNumero(numeroHabitacion);

        if (h == null)
            throw new IllegalArgumentException("La habitación no existe");

        if (h.getEstado() == EstadoHabitacion.OCUPADA || h.getEstado() == EstadoHabitacion.MANTENIMIENTO)
            throw new IllegalArgumentException("La habitación no está disponible");

        for (Reserva r : reservas) {
            if (r.getNumeroHabitacion() == numeroHabitacion &&
                r.getEstado() == EstadoReserva.ACTIVA &&
                r.seSolapa(entrada, salida)) {

                throw new IllegalArgumentException("La habitación ya está reservada en ese rango");
            }
        }

        if (gestorClientes.existeClientePorCedula(cedula)) {
            cliente = gestorClientes.buscarPorCedula(cedula);
        } else {
            cliente = gestorClientes.registrarCliente(cedula, nombres, apellidos, telefono, correo);
        }

        long dias = ChronoUnit.DAYS.between(entrada, salida);

        BigDecimal total = h.getTarifaBase()
                .multiply(BigDecimal.valueOf(dias));

        Reserva nueva = new Reserva(
                generarId(),
                (cliente.getNombres() + " " +cliente.getApellidos()), 
                numeroHabitacion,
                entrada,
                salida,
                total);

        reservas.add(nueva);

        if (entrada.isEqual(LocalDate.now())) {
            gestorHabitaciones.cambiarEstadoHabitacion(
                    numeroHabitacion,
                    EstadoHabitacion.OCUPADA
            );
        } else {
            gestorHabitaciones.cambiarEstadoHabitacion(
                    numeroHabitacion,
                    EstadoHabitacion.RESERVADA
            );
        }
    }

    public List<Reserva> listarReservas() {
        return new ArrayList<>(reservas);
    }

    public List<Reserva> listarReservaPorCliente(String cliente) {

        if (cliente == null || cliente.isBlank())
            throw new IllegalArgumentException("Cliente inválido");

        List<Reserva> lista = new ArrayList<>();

        for (Reserva r : reservas) {
            if (r.getCliente().equals(cliente)) {
                lista.add(r);
            } else {
            }
        }

        return lista;
    }

    public Reserva buscarPorId(String id) {
        return reservas.stream()
                .filter(r -> r.getIdReserva().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    public void cancelarReserva(String id) {
        Reserva r = buscarPorId(id);

        if (r == null)
            throw new IllegalArgumentException("Reserva no encontrada");

        r.cancelar();

        gestorHabitaciones.cambiarEstadoHabitacion(
                r.getNumeroHabitacion(),
                EstadoHabitacion.DISPONIBLE
        );
    }

    public void finalizarReserva(String id) {
        Reserva r = buscarPorId(id);

        if (r == null)
            throw new IllegalArgumentException("Reserva no encontrada");

        r.finalizar();

        gestorHabitaciones.cambiarEstadoHabitacion(
                r.getNumeroHabitacion(),
                EstadoHabitacion.DISPONIBLE
        );
    }
    
    public void actualizarEstadosAutomaticamente() {
        LocalDate hoy = LocalDate.now();
        for (Reserva r : reservas) {

            Habitacion h = gestorHabitaciones
                    .buscarHabitacionPorNumero(r.getNumeroHabitacion());

            if (r.getEstado() == EstadoReserva.ACTIVA) {

                if (!hoy.isBefore(r.getFechaEntrada()) && hoy.isBefore(r.getFechaSalida())) {
                    gestorHabitaciones.cambiarEstadoHabitacion(
                            h.getNumero(),
                            EstadoHabitacion.OCUPADA
                    );
                }

                else if (hoy.isBefore(r.getFechaEntrada())) {
                    gestorHabitaciones.cambiarEstadoHabitacion(
                            h.getNumero(),
                            EstadoHabitacion.RESERVADA
                    );
                }

                else if (hoy.isAfter(r.getFechaSalida())) {
                    gestorHabitaciones.cambiarEstadoHabitacion(
                            h.getNumero(),
                            EstadoHabitacion.DISPONIBLE
                    );
                }
            }
        }
    }
    
    
}