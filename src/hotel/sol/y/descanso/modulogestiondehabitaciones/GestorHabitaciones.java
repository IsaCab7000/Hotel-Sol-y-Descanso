/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.sol.y.descanso.modulogestiondehabitaciones;

/**
 *
 * @author icaba
 */


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class GestorHabitaciones {
    
    

        private List<Habitacion> habitaciones = new ArrayList<>();

    public GestorHabitaciones() {
        this.habitaciones = new ArrayList<>();
    }

    public void registrarHabitacion(Habitacion habitacion) {
        if (habitacion == null) {
            throw new IllegalArgumentException("La habitación no puede ser nula");
        }

        if (buscarHabitacionPorNumero(habitacion.getNumero()) != null) {
            throw new IllegalArgumentException("Ya existe una habitación con ese número");
        }

        habitaciones.add(habitacion);
    }

    public List<Habitacion> listarHabitaciones() {
        return new ArrayList<>(habitaciones);
    }

    public Habitacion buscarHabitacionPorNumero(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }

    public void cambiarEstadoHabitacion(int numero, EstadoHabitacion nuevoEstado) {
        Habitacion h = buscarHabitacionPorNumero(numero);

        if (h == null) {
            throw new IllegalArgumentException("No existe la habitación");
        }

        h.cambiarEstado(nuevoEstado);
    }

    public void actualizarTarifaPorTipo(TipoHabitacion tipo, BigDecimal nuevaTarifa) {

        if (tipo == null) {
            throw new IllegalArgumentException("Tipo inválido");
        }

        tipo.setTarifaBase(nuevaTarifa);
    }
    
    public List<Habitacion> buscarHabitacionesPorTipo(TipoHabitacion tipo) {

    if (tipo == null) {
        throw new IllegalArgumentException("El tipo no puede ser nulo");
    }

    List<Habitacion> resultado = new ArrayList<>();

    for (Habitacion h : habitaciones) {
        if (h.getTipo() == tipo) {
            resultado.add(h);
        }
    }

    return resultado;
}
}