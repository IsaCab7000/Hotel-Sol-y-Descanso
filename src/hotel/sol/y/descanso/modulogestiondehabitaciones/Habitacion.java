/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.sol.y.descanso.modulogestiondehabitaciones;

/**
 *
 * @author icaba
 */
/**
 * @author icaba
 */
import java.math.BigDecimal;
import java.util.Objects;

public class Habitacion {

    private int numero;
    private TipoHabitacion tipo;
    private EstadoHabitacion estado;

    public Habitacion(int numero, TipoHabitacion tipo, EstadoHabitacion estado, BigDecimal tarifa) {


        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de habitación no puede ser nulo");
        }

        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }

        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
    }

    public int getNumero() {
        return numero;  
    }

    public String getCodigo() {
        return String.format("H%03d", numero);
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public EstadoHabitacion getEstado() {
        return estado;
    }

    public BigDecimal getTarifaBase() {
        return tipo.getTarifaBase();
    }

    public void cambiarEstado(EstadoHabitacion nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }
        this.estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "Habitacion{" +
                "codigo='" + getCodigo() + '\'' +
                ", tipo=" + tipo +
                ", estado=" + estado +
                ", tarifaBase=$" + getTarifaBase() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Habitacion)) return false;
        Habitacion that = (Habitacion) o;
        return numero == that.numero;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

}