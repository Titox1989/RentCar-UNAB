
package vista;

import controlador.ControladorCarRent;
import java.awt.*;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;
import javax.swing.*;
import modelo.ArriendoCuotaModel;
import modelo.ClienteModel;
import modelo.VehiculoModel;

/**
 * Interfaz para registrar arriendos de vehiculos
 * con pago en cuotas.
 */
public class VtnGestionArriendo extends JDialog {

    private final ControladorCarRent controlador;

    private JTextField txtNumero;
    private JTextField txtFecha;
    private JTextField txtDias;
    private JTextField txtPrecioDia;
    private JTextField txtCuotas;

    private JComboBox<ClienteModel> cboCliente;
    private JComboBox<VehiculoModel> cboVehiculo;

    private JLabel lblMonto;
    private JLabel lblValorCuota;

    private JButton btnNuevoCliente;
    private JButton btnCalcular;
    private JButton btnGuardar;
    private JButton btnCancelar;

    // Constructor
    public VtnGestionArriendo(Frame padre, ControladorCarRent controlador) {
        super(padre, "Arriendo con cuotas", true);
        this.controlador = controlador;

        initComponents();
        cargarClientes();
        cargarVehiculos();
        configurarEventos();
    }

    // Construccion de la interfaz grafica
    private void initComponents() {
        setSize(650, 560);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("ARRIENDO DE VEHICULOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBackground(new Color(34, 105, 70));
        titulo.setOpaque(true);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(titulo, BorderLayout.NORTH);

        JPanel panelDatos = new JPanel(new GridLayout(9, 2, 10, 10));
        panelDatos.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        txtNumero = new JTextField(String.valueOf(siguienteNumero()));
        txtFecha = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txtDias = new JTextField();
        txtPrecioDia = new JTextField();
        txtCuotas = new JTextField();
        cboCliente = new JComboBox<>();
        cboVehiculo = new JComboBox<>();
        btnNuevoCliente = new JButton("Nuevo");

        JPanel panelCliente = new JPanel(new BorderLayout(5, 0));
        panelCliente.add(cboCliente, BorderLayout.CENTER);
        panelCliente.add(btnNuevoCliente, BorderLayout.EAST);

        lblMonto = new JLabel("$0");
        lblValorCuota = new JLabel("$0");

        lblMonto.setFont(new Font("Arial", Font.BOLD, 18));

        lblValorCuota.setFont(new Font("Arial", Font.BOLD, 18));

        lblMonto.setForeground(new Color(36, 115, 69));
        lblValorCuota.setForeground(new Color(36, 115, 69));

        panelDatos.add(new JLabel("Numero de arriendo:"));
        panelDatos.add(txtNumero);

        panelDatos.add(new JLabel("Fecha (dd/MM/yyyy):"));
        panelDatos.add(txtFecha);

        panelDatos.add(new JLabel("Cliente:"));
        panelDatos.add(panelCliente);

        panelDatos.add(new JLabel("Vehiculo:"));
        panelDatos.add(cboVehiculo);

        panelDatos.add(new JLabel("Dias de arriendo:"));
        panelDatos.add(txtDias);

        panelDatos.add(new JLabel("Precio por dia:"));
        panelDatos.add(txtPrecioDia);

        panelDatos.add(new JLabel("Cantidad de cuotas:"));
        panelDatos.add(txtCuotas);

        panelDatos.add(new JLabel("Monto total:"));
        panelDatos.add(lblMonto);

        panelDatos.add(new JLabel("Valor por cuota:"));
        panelDatos.add(lblValorCuota);

        add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        btnCalcular = new JButton("Calcular");
        btnGuardar = new JButton("Guardar arriendo");
        btnCancelar = new JButton("Cancelar");

        btnGuardar.setBackground(new Color(36, 115, 69));
        btnGuardar.setForeground(Color.GRAY);

        panelBotones.add(btnCalcular);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    // Genera el siguiente numero de arriendo
    private int siguienteNumero() {
        int numero = 0;
        for (ArriendoCuotaModel arriendo :controlador.getArriendos()) {
            if (arriendo.getNumArriendo() > numero) {
                numero = arriendo.getNumArriendo();
            }
        }

        return numero + 1;
    }

    // Carga los clientes registrados
    private void cargarClientes() {
        cboCliente.removeAllItems();

        for (ClienteModel cliente :controlador.getClientes()) {
            cboCliente.addItem(cliente);
        }
    }

    // Carga los vehiculos registrados
    private void cargarVehiculos() {
        cboVehiculo.removeAllItems();

        for (VehiculoModel vehiculo :controlador.getVehiculos()) {
            cboVehiculo.addItem(vehiculo);
        }
    }

    // Configuracion de eventos
    private void configurarEventos() {
        btnNuevoCliente.addActionListener(e -> abrirNuevoCliente());

        btnCalcular.addActionListener(e -> calcularMonto());

        btnGuardar.addActionListener(e -> guardarArriendo());

        btnCancelar.addActionListener(e -> dispose());
    }

    // Abre la ventana de registro de clientes
    private void abrirNuevoCliente() {
        int cantidadAnterior = controlador.getClientes().size();
        VtnGestionCliente ventana = new VtnGestionCliente((Frame) getOwner(), controlador);

        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
        cargarClientes();

        if (controlador.getClientes().size() > cantidadAnterior) {
            cboCliente.setSelectedIndex(cboCliente.getItemCount() - 1);
        }
    }

    // Valida y construye el objeto arriendo
    private ArriendoCuotaModel crearArriendo() {
        int numero = Integer.parseInt(txtNumero.getText().trim());
        int dias = Integer.parseInt(txtDias.getText().trim());
        int cuotas = Integer.parseInt(txtCuotas.getText().trim());
        String fecha = txtFecha.getText().trim();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        LocalDate.parse(fecha, formato);
        ArriendoCuotaModel arriendo = new ArriendoCuotaModel();

        if (!arriendo.validarNumArriendo(numero) || !arriendo.validarFecha(fecha) || !arriendo.validarDiasArriendo(dias) || !arriendo.validarCantCuotas(cuotas)) {
            throw new IllegalArgumentException("Revise los datos del arriendo.");
        }

        arriendo.setNumArriendo(numero);
        arriendo.setFecArr(fecha);
        arriendo.setDiasArriendo(dias);
        arriendo.setCantCuotas(cuotas);

        arriendo.setCliente((ClienteModel) cboCliente.getSelectedItem());
        arriendo.setVehiculo((VehiculoModel) cboVehiculo.getSelectedItem());

        return arriendo;
    }

    // Obtiene y valida el precio diario
    private int obtenerPrecioDia(ArriendoCuotaModel arriendo) {
        int precio = Integer.parseInt(txtPrecioDia.getText().trim());
        if (!arriendo.validarPrecioDia(precio)) {
            throw new IllegalArgumentException("El precio diario debe ser mayor a cero.");
        }

        Math.multiplyExact(arriendo.getDiasArriendo(), precio);
        return precio;
    }

    // Formato de moneda chilena
    private String formatoMoneda(double valor) {
        NumberFormat formato = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"));
        return formato.format(valor);
    }

    // Actualiza los montos en pantalla
    private void mostrarMontos(ArriendoCuotaModel arriendo, int precioDia) {
        int monto = arriendo.obtenerMontoApagar(precioDia);
        double valorCuota = (double) monto / arriendo.getCantCuotas();

        lblMonto.setText(formatoMoneda(monto));
        lblValorCuota.setText(formatoMoneda(valorCuota));
    }

    // Evento calcular
    private void calcularMonto() {
        try {
            ArriendoCuotaModel arriendo = crearArriendo();
            int precioDia = obtenerPrecioDia(arriendo);
            mostrarMontos(arriendo, precioDia);
        } catch (RuntimeException ex) {
            lblMonto.setText("$0");
            lblValorCuota.setText("$0");

            mostrarError("Revise la fecha y los valores ingresados.");
        }
    }

    // Evento guardar arriendo
    private void guardarArriendo() {
        try {
            ArriendoCuotaModel arriendo = crearArriendo();
            int precioDia = obtenerPrecioDia(arriendo);
            if (!arriendo.evaluarArriendo()) {
                mostrarError("El cliente no esta vigente o el vehiculo no esta disponible.");
                return;
            }

            mostrarMontos(arriendo, precioDia);

            if (controlador.guardarArriendo(
                    arriendo, precioDia)) {
                JOptionPane.showMessageDialog(this, "Arriendo registrado correctamente.\n Las cuotas fueron generadas.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                mostrarError("No fue posible registrar el arriendo.\nVerifique el numero y los datos.");
            }

        } catch (RuntimeException ex) {
            mostrarError("Revise la fecha y los valores ingresados.");
        }
    }

    // Mensajes de error
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "CarRent", JOptionPane.ERROR_MESSAGE);
    }
}