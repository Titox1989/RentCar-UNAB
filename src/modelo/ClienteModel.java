package modelo;

import javax.swing.JOptionPane;

/**
 * Representa a un cliente de la empresa Car-REnt.
 */
public class ClienteModel {

    // Atributos
    private String cedula;
    private String nombre;
    private boolean vigente;

    // Constructor sin parametros
    public ClienteModel() {}

    // Constructor con parametros
    public ClienteModel(String cedula, String nombre, boolean vigente) {
        setCedula(cedula);
        setNombre(nombre);
        this.vigente = vigente;
    }

    // Getters y Setters
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (validarCedula(cedula)) {
            this.cedula = cedula.trim();
        } else {
            mostrarMensaje("Cedula invalida.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (validarNombre(nombre)) {
            this.nombre = nombre.trim();
        } else {
            mostrarMensaje("Nombre invalido.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    // Validaciones publicas reutilizables
    public boolean validarCedula(String cedula) {
        return cedula != null && !cedula.trim().isEmpty();
    }

    public boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    public void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, "Car-REnt", tipo);
    }

    // Representacion del cliente
    @Override
    public String toString() {
        return cedula + " - " + nombre;
    }
}