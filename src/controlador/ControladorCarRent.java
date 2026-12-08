
package controlador;

import java.util.ArrayList;
import modelo.ArriendoCuotaModel;
import modelo.ClienteModel;
import modelo.VehiculoModel;

/**
 * Administra los datos y operaciones del sistema CarRent.
 */
public class ControladorCarRent {

    private final ArrayList<ClienteModel> clientes;
    private final ArrayList<VehiculoModel> vehiculos;
    private final ArrayList<ArriendoCuotaModel> arriendos;

    // Constructor
    public ControladorCarRent() {
        clientes = new ArrayList<>();
        vehiculos = new ArrayList<>();
        arriendos = new ArrayList<>();
        cargarDatosIniciales();
    }

    // Datos de ejemplo para probar el sistema
    private void cargarDatosIniciales() {
        clientes.add(new ClienteModel("11111111-1", "Juan Perez", true));
        clientes.add(new ClienteModel("22222222-2", "Maria Gonzalez", true));
        clientes.add(new ClienteModel("33333333-3", "Pedro Soto", false));

        vehiculos.add(new VehiculoModel("ABCD12", 'D'));
        vehiculos.add(new VehiculoModel("EFGH34", 'D'));
        vehiculos.add(new VehiculoModel("JKLM56", 'A'));
        vehiculos.add(new VehiculoModel("NPQR78", 'D'));
    }

    // Getters
    public ArrayList<ClienteModel> getClientes() {
        return clientes;
    }

    public ArrayList<VehiculoModel> getVehiculos() {
        return vehiculos;
    }

    public ArrayList<ArriendoCuotaModel> getArriendos() {
        return arriendos;
    }

    // Buscar cliente por cedula
    public ClienteModel buscarCliente(String cedula) {
        for (ClienteModel cliente : clientes) {
            if (cliente.getCedula().equalsIgnoreCase(cedula)) {
                return cliente;
            }
        }

        return null;
    }

    // Agregar un nuevo cliente
    public boolean agregarCliente(ClienteModel cliente) {
        if (cliente == null || cliente.getCedula() == null || cliente.getCedula().trim().isEmpty() || cliente.getNombre() == null || cliente.getNombre().trim().isEmpty() || buscarCliente(cliente.getCedula()) != null) {
            return false;
        }

        clientes.add(cliente);
        return true;
    }

    // Buscar vehiculo por patente
    public VehiculoModel buscarVehiculo(String patente) {
        for (VehiculoModel vehiculo : vehiculos) {
            if (vehiculo.getPatente().equalsIgnoreCase(patente)) {
                return vehiculo;
            }
        }

        return null;
    }

    // Buscar arriendo por numero
    public ArriendoCuotaModel buscarArriendo(int numero) {
        for (ArriendoCuotaModel arriendo : arriendos) {
            if (arriendo.getNumArriendo() == numero) {
                return arriendo;
            }
        }

        return null;
    }

    // Guardar arriendo con cuotas
    public boolean guardarArriendo(ArriendoCuotaModel arriendo, int precioDia) {
        if (arriendo == null|| buscarArriendo(arriendo.getNumArriendo()) != null) {
            return false;
        }

        if (arriendo.ingresarArriendoConCuota(precioDia)) {
            arriendos.add(arriendo);
            return true;
        }

        return false;
    }

    // Obtener arriendos de un cliente
    public ArrayList<ArriendoCuotaModel> obtenerArriendosCliente(ClienteModel cliente) {
        ArrayList<ArriendoCuotaModel> resultado = new ArrayList<>();
        if (cliente == null) {
            return resultado;
        }

        for (ArriendoCuotaModel arriendo : arriendos) {
            if (arriendo.getCliente().getCedula().equalsIgnoreCase(cliente.getCedula())) {
                resultado.add(arriendo);
            }
        }

        return resultado;
    }

    // Registrar el pago de una cuota
    public boolean pagarCuota(int numeroArriendo, int numeroCuota) {

        ArriendoCuotaModel arriendo = buscarArriendo(numeroArriendo);
        if (arriendo == null) {
            return false;
        }

        return arriendo.pagarCuota(numeroCuota);
    }
}
