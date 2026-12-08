
package modelo;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Representa un arriendo de vehiculo con cuotas.
 */
public class ArriendoCuotaModel extends ArriendoModel {

    // Atributos
    private int cantCuotas;
    private ArrayList<CuotaArriendoModel> cuotas;

    // Constructor sin parametros
    public ArriendoCuotaModel() {
        this.cantCuotas = 1;
        this.cuotas = new ArrayList<>();
    }

    // Constructor con parametros
    public ArriendoCuotaModel(int numA, String fec, int dias, int cantcuo) {
        super(numA, fec, dias);
        this.cuotas = new ArrayList<>();
        setCantCuotas(cantcuo);
    }

    // Getters y Setters
    public int getCantCuotas() {
        return cantCuotas;
    }

    public void setCantCuotas(int cantCuotas) {
        if (validarCantCuotas(cantCuotas)) {
            this.cantCuotas = cantCuotas;
        } else {
            mostrarMensaje( "La cantidad de cuotas debe ser entre 1 y 6.", JOptionPane.ERROR_MESSAGE);
        }
    }

    public ArrayList<CuotaArriendoModel> getCuotas() {
        return cuotas;
    }

    public void setCuotas(ArrayList<CuotaArriendoModel> cuotas) {
        if (cuotas != null) {
            this.cuotas = cuotas;
        }
    }

    // Validacion de cantidad de cuotas
    public boolean validarCantCuotas(int cantidad) {
        return cantidad >= 1 && cantidad <= 6;
    }

    // Genera las cuotas del arriendo
    public ArrayList<CuotaArriendoModel> generarCuotas(int precioDia) {

        ArrayList<CuotaArriendoModel> listaCuotas =
                new ArrayList<>();

        if (!validarCantCuotas(cantCuotas) || !validarPrecioDia(precioDia) || !validarDiasArriendo(getDiasArriendo())) {
            return listaCuotas;
        }

        int montoTotal = obtenerMontoApagar(precioDia);

        if (montoTotal < cantCuotas) {
            return listaCuotas;
        }

        int valorCuota = montoTotal / cantCuotas;
        int diferencia = montoTotal % cantCuotas;

        for (int i = 1; i <= cantCuotas; i++) {
            int valor = valorCuota;

            // Ajuste de diferencia en la ultima cuota
            if (i == cantCuotas) {
                valor += diferencia;
            }

            CuotaArriendoModel cuota = new CuotaArriendoModel(i, valor, false);
            listaCuotas.add(cuota);
        }

        return listaCuotas;
    }

    // Ingresa un arriendo con cuotas
    public boolean ingresarArriendoConCuota(int precioDia) {

        if (!evaluarArriendo() || !validarPrecioDia(precioDia) || !validarCantCuotas(cantCuotas) || !validarNumArriendo(getNumArriendo()) || !validarFecha(getFecArr())
                || !validarDiasArriendo(getDiasArriendo())
                || !cuotas.isEmpty()) {

            return false;
        }

        ArrayList<CuotaArriendoModel> nuevasCuotas = generarCuotas(precioDia);

        if (nuevasCuotas.size() != cantCuotas) {
            return false;
        }

        getVehiculo().setCondicion('A');
        this.cuotas = nuevasCuotas;
        return true;
    }

    // Busca y paga una cuota del arriendo
    public boolean pagarCuota(int numeroCuota) {
        for (CuotaArriendoModel cuota : cuotas) {
            if (cuota.getNumCuota() == numeroCuota) {
                return cuota.pagarCuota();
            }
        }

        return false;
    }

    // Mensajes para el usuario
    @Override
    public void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, "Car-REnt", tipo);
    }

    // Representacion del arriendo con cuotas
    @Override
    public String toString() {
        return super.toString() + " - Cuotas: " + cantCuotas;
    }
}
