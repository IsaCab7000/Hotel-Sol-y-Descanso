/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author icaba
 */
package hotel.sol.y.descanso.modulogestionclientes;

import java.util.ArrayList;
import java.util.List;

public class GestorClientes {

    private List<Cliente> listaClientes;

    public GestorClientes() {
        this.listaClientes = new ArrayList<>();
    }

    public Cliente registrarCliente(String cedula, String nombres, String apellidos, String telefono, String correo) {

        Cliente cliente = new Cliente(cedula, nombres, apellidos, telefono, correo);
        listaClientes.add(cliente);

        return cliente;
    }


    public void editarCliente(String cedula, String nuevosNombres, String nuevosApellidos, String nuevoCorreo, String telefono) {

        Cliente cliente = buscarPorCedula(cedula);    
        cliente.setNombres(nuevosNombres);
        cliente.setApellidos(nuevosApellidos);
        cliente.setCorreo(nuevoCorreo);
        cliente.setTelefono(telefono);
    }

    public List<Cliente> listarClientes() {
        return listaClientes;
    }

    // ================= VALIDACIONES =================

    public void validarTelefono(String telefono) {
        if (!telefono.matches("\\+\\d{3}\\s\\d{10}")) {
            throw new IllegalArgumentException(
                    "Teléfono inválido. Formato: +599 9999999999"
            );
        }
    }

    public void validarCorreo(String correo) {
        if (!correo.contains("@") || !correo.contains(".")) {
            throw new IllegalArgumentException("Correo inválido");
        }
    }
    
    public boolean existeClientePorCedula(String cedula) {
        return listaClientes.stream()
                .anyMatch(c -> c.getCedula().equals(cedula));
    }

    public Cliente buscarPorCedula(String cedula) {
        return listaClientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst()
                .orElse(null);
    }
    
    public void validarCedula(String cedula) {
        if (!cedula.matches("\\d{10}")) {
            throw new IllegalArgumentException( "La cédula debe tener exactamente 10 dígitos");
        }
    }
}
