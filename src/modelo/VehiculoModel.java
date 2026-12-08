package modelo;

import javax.swing.JOptionPane;

/**
 * Representa un vehiculo de la empresa Car-REnt.
 */
public class VehiculoModel {

    // Atributos
    private String patente;
    private char condicion;

    // Constructor sin parametros
    public VehiculoModel() {
        this.condicion = 'D';
    }

    // Constructor con parametros
    public VehiculoModel(String patente, char condicion) {
        setPatente(patente);
        setCondicion(condicion);
    }

    // Getters y Setters
    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (!validarPatente(patente)) {
            throw new IllegalArgumentException("La patente no es valida.");
        }
        this.patente = patente.trim().toUpperCase();
    }

    public char getCondicion() {
        return condicion;
    }

    public void setCondicion(char condicion) {
        if (!validarCondicion(condicion)) {
            throw new IllegalArgumentException("La condicion no es valida.");
        }
        this.condicion = Character.toUpperCase(condicion);
    }

    // Validaciones
    public boolean validarPatente(String patente) {
        return patente != null
                && !patente.trim().isEmpty();
    }

    public boolean validarCondicion(char condicion) {
        char c = Character.toUpperCase(condicion);
        return c == 'D' || c == 'A';
    }

    // Mensajes del sistema
    public void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, "Car-REnt", tipo);
    }

    // Representacion del vehiculo
    @Override
    public String toString() {
        return patente + " - " + (condicion == 'D' ? "Disponible" : "Arrendado");
    }
}