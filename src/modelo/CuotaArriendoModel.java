
package modelo;

import javax.swing.JOptionPane;

/**
 * Representa una cuota de un arriendo de vehiculo.
 */
public class CuotaArriendoModel {

    // Atributos
    private int numCuota;
    private int valorCuota;
    private boolean pagada;

    // Constructor sin parametros
    public CuotaArriendoModel() {
        this.pagada = false;
    }

    // Constructor con parametros
    public CuotaArriendoModel(int numCuota, int valorCuota, boolean pagada) {
        setNumCuota(numCuota);
        setValorCuota(valorCuota);
        this.pagada = pagada;
    }

    // Getters y Setters
    public int getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(int numCuota) {
        if (validarNumCuota(numCuota)) {
            this.numCuota = numCuota;
        } else {
            mostrarMensaje("Numero de cuota invalido.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public int getValorCuota() {
        return valorCuota;
    }

    public void setValorCuota(int valorCuota) {
        if (validarValorCuota(valorCuota)) {
            this.valorCuota = valorCuota;
        } else {
            mostrarMensaje("Valor de cuota invalido.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isPagada() {
        return pagada;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }

    // Metodos publicos de validacion
    public boolean validarNumCuota(int numero) {
        return numero >= 1 && numero <= 6;
    }

    public boolean validarValorCuota(int valor) {
        return valor > 0;
    }

    // Registra el pago de la cuota
    public boolean pagarCuota() {
        if (pagada) {
            return false;
        }

        this.pagada = true;
        return true;
    }

    // Mensajes para el usuario
    public void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, "Car-REnt", tipo);
    }

    // Representacion de la cuota
    @Override
    public String toString() {
        return numCuota + " - $" + valorCuota + " - " + (pagada ? "Pagada" : "Pendiente");
    }
}
