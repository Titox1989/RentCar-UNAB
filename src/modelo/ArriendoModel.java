
package modelo;

import javax.swing.JOptionPane;

/**
 * Representa un arriendo de vehiculo de Car-REnt.
 */
public class ArriendoModel {

    // Atributos
    private int numArriendo;
    private String fecArr;
    private int diasArriendo;
    private ClienteModel cliente;
    private VehiculoModel vehiculo;

    // Constructor sin parametros
    public ArriendoModel() {}

    // Constructor con parametros
    public ArriendoModel(int numA, String fec, int dias) {
        setNumArriendo(numA);
        setFecArr(fec);
        setDiasArriendo(dias);
    }

    // Getters y Setters
    public int getNumArriendo() {
        return numArriendo;
    }

    public void setNumArriendo(int numArriendo) {
        if (validarNumArriendo(numArriendo)) {
            this.numArriendo = numArriendo;
        } else {
            mostrarMensaje("Numero de arriendo invalido.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public String getFecArr() {
        return fecArr;
    }

    public void setFecArr(String fecArr) {
        if (validarFecha(fecArr)) {
            this.fecArr = fecArr;
        } else {
            mostrarMensaje("Fecha de arriendo invalida.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        if (validarDiasArriendo(diasArriendo)) {
            this.diasArriendo = diasArriendo;
        } else {
            mostrarMensaje("Los dias deben ser mayores a cero.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public ClienteModel getCliente() {
        return cliente;
    }

    public void setCliente(ClienteModel cliente) {
        this.cliente = cliente;
    }

    public VehiculoModel getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(VehiculoModel vehiculo) {
        this.vehiculo = vehiculo;
    }

    // Metodos publicos de validacion
    public boolean validarNumArriendo(int numero) {
        return numero > 0;
    }

    public boolean validarFecha(String fecha) {
        return fecha != null && !fecha.trim().isEmpty();
    }

    public boolean validarDiasArriendo(int dias) {
        return dias > 0;
    }

    public boolean validarPrecioDia(int precioDia) {
        return precioDia > 0;
    }

    // Calcula el monto total del arriendo
    public int obtenerMontoApagar(int precioDia) {
        if (!validarPrecioDia(precioDia)) {
            return 0;
        }
        return diasArriendo * precioDia;
    }

    // Evalua si es posible realizar el arriendo
    public boolean evaluarArriendo() {
        return cliente != null && vehiculo != null && cliente.isVigente() && vehiculo.getCondicion() == 'D';
    }

    // Genera mensajes para el usuario
    public void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, "Car-REnt", tipo);
    }

    // Representacion del arriendo
    @Override
    public String toString() {
        return "Arriendo N° " + numArriendo + " - Fecha: " + fecArr + " - Dias: " + diasArriendo;
    }
}
