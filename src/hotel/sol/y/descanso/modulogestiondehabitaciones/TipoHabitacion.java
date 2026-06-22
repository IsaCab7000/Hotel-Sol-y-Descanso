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


public enum TipoHabitacion {

    INDIVIDUAL(new BigDecimal("20.00")),
    DOBLE(new BigDecimal("35.00")),
    FAMILIAR(new BigDecimal("80.00"));

    private BigDecimal tarifaBase;

    TipoHabitacion(BigDecimal tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public BigDecimal getTarifaBase() {
        return tarifaBase;
    }

    // 🔥 CLAVE: permitir modificar tarifa
    public void setTarifaBase(BigDecimal nuevaTarifa) {
        if (nuevaTarifa == null || nuevaTarifa.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Tarifa inválida");
        }
        this.tarifaBase = nuevaTarifa.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}