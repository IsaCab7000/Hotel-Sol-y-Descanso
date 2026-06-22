/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author icaba
 */
package hotel.sol.y.descanso.modulogestionreportes;

public class Reporte {

    private String titulo;
    private String contenido;

    public Reporte(String titulo, String contenido) {
        this.titulo = titulo;
        this.contenido = contenido;
    }

    public String generarVista() {
        return """
               ====================================
               📊 REPORTE: %s
               ====================================
               %s
               ====================================
               """.formatted(titulo, contenido);
    }
}
