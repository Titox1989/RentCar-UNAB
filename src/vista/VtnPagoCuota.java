package vista;

import controlador.ControladorCarRent;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.ArriendoCuotaModel;
import modelo.CuotaArriendoModel;

/**
 * Ventana para consultar y pagar cuotas de arriendos.
 */
public class VtnPagoCuota extends JFrame {
    private final ControladorCarRent controlador;
    private JComboBox<ArriendoCuotaModel> cboArriendos;
    private JLabel lblCliente;
    private JLabel lblVehiculo;
    private JLabel lblTotal;
    private JLabel lblPagado;
    private JLabel lblPendiente;
    private JTable tablaCuotas;
    private DefaultTableModel modeloTabla;
    private JButton btnPagar;
    private JButton btnActualizar;
    private JButton btnCerrar;

    // Constructor
    public VtnPagoCuota(ControladorCarRent controlador) {
        this.controlador = controlador;
        configurarVentana();
        inicializarComponentes();
        cargarArriendos();
    }

    // Configuracion de la ventana
    private void configurarVentana() {
        setTitle("CarRent - Pago de cuotas");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
    }

    // Creacion de componentes graficos
    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        add(panelPrincipal, BorderLayout.CENTER);

        // Titulo
        JLabel titulo = new JLabel("PAGO DE CUOTAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        titulo.setBackground(new Color(34, 105, 70));
        titulo.setOpaque(true);

        // Panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 15));
        panelSuperior.add(titulo, BorderLayout.NORTH);
        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 10, 10));
        cboArriendos = new JComboBox<>();

        lblCliente = new JLabel("-");
        lblVehiculo = new JLabel("-");

        panelDatos.add(new JLabel("Arriendo:"));
        panelDatos.add(cboArriendos);

        panelDatos.add(new JLabel("Cliente:"));
        panelDatos.add(lblCliente);

        panelDatos.add(new JLabel("Vehiculo:"));
        panelDatos.add(lblVehiculo);

        panelSuperior.add(panelDatos, BorderLayout.CENTER);
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

        // Tabla de cuotas
        String[] columnas = {
            "Numero de cuota",
            "Valor cuota",
            "Estado"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaCuotas = new JTable(modeloTabla);
        tablaCuotas.setRowHeight(28);
        tablaCuotas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaCuotas.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollTabla = new JScrollPane(tablaCuotas);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);

        // Panel de resumen
        JPanel panelResumen = new JPanel(new GridLayout(3, 2, 10, 8));
        panelResumen.setBorder(BorderFactory.createTitledBorder("Resumen del arriendo"));

        lblTotal = new JLabel("$0");
        lblPagado = new JLabel("$0");
        lblPendiente = new JLabel("$0");

        lblPagado.setForeground(new Color(0, 130, 60));
        lblPendiente.setForeground(new Color(180, 40, 40));

        panelResumen.add(new JLabel("Monto total:"));
        panelResumen.add(lblTotal);
        panelResumen.add(new JLabel("Total pagado:"));
        panelResumen.add(lblPagado);
        panelResumen.add(new JLabel("Saldo pendiente:"));
        panelResumen.add(lblPendiente);

        // Botones
        btnPagar = new JButton("Registrar pago");
        btnActualizar = new JButton("Actualizar");
        btnCerrar = new JButton("Cerrar");

        btnPagar.setBackground(new Color(35, 125, 75));
        btnPagar.setForeground(Color.GRAY);
        btnPagar.setEnabled(false);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBotones.add(btnPagar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.add(panelResumen, BorderLayout.CENTER);
        panelInferior.add(panelBotones, BorderLayout.SOUTH);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        // Eventos
        cboArriendos.addActionListener(e -> mostrarCuotas());
        btnPagar.addActionListener(e -> registrarPago());
        btnActualizar.addActionListener(e -> cargarArriendos());
        btnCerrar.addActionListener(e -> dispose());
        tablaCuotas.getSelectionModel().addListSelectionListener(e -> actualizarBotonPago());
    }

    // Carga los arriendos registrados
    private void cargarArriendos() {
        ArriendoCuotaModel seleccionado = (ArriendoCuotaModel)cboArriendos.getSelectedItem();
        cboArriendos.removeAllItems();

        for (ArriendoCuotaModel arriendo: controlador.getArriendos()) {
            cboArriendos.addItem(arriendo);
        }

        if (seleccionado != null) {
            cboArriendos.setSelectedItem(seleccionado);
        }

        mostrarCuotas();
    }

    // Muestra las cuotas del arriendo seleccionado
    private void mostrarCuotas() {
        modeloTabla.setRowCount(0);

        ArriendoCuotaModel arriendo = (ArriendoCuotaModel)cboArriendos.getSelectedItem();

        if (arriendo == null) {
            lblCliente.setText("-");
            lblVehiculo.setText("-");

            lblTotal.setText("$0");
            lblPagado.setText("$0");
            lblPendiente.setText("$0");

            btnPagar.setEnabled(false);

            return;
        }

        lblCliente.setText(arriendo.getCliente().getNombre());
        lblVehiculo.setText(arriendo.getVehiculo().getPatente());

        int total = 0;
        int pagado = 0;

        for (CuotaArriendoModel cuota: arriendo.getCuotas()) {
            modeloTabla.addRow(new Object[]{
                cuota.getNumCuota(),
                formatoMoneda(cuota.getValorCuota()),
                cuota.isPagada() ? "PAGADA" : "PENDIENTE"
            });

            total += cuota.getValorCuota();

            if (cuota.isPagada()) {
                pagado += cuota.getValorCuota();
            }
        }

        lblTotal.setText(formatoMoneda(total));
        lblPagado.setText(formatoMoneda(pagado));
        lblPendiente.setText(formatoMoneda(total - pagado));
        actualizarBotonPago();
    }

    // Habilita el pago solo para cuotas pendientes
    private void actualizarBotonPago() {
        int fila = tablaCuotas.getSelectedRow();
        boolean habilitar = fila >= 0 && "PENDIENTE".equals(tablaCuotas.getValueAt(fila, 2));

        btnPagar.setEnabled(habilitar);
    }

    // Registra el pago de una cuota
    private void registrarPago() {

        ArriendoCuotaModel arriendo = (ArriendoCuotaModel)cboArriendos.getSelectedItem();

        if (arriendo == null) {
            mostrarError("Debe seleccionar un arriendo.");
            return;
        }

        int fila = tablaCuotas.getSelectedRow();

        if (fila < 0) {
            mostrarError("Debe seleccionar una cuota.");
            return;
        }

        int numeroCuota = (Integer) tablaCuotas.getValueAt(fila, 0);
        String estado = tablaCuotas.getValueAt(fila, 2).toString();

        if ("PAGADA".equals(estado)) {
            mostrarError("La cuota ya se encuentra pagada.");
            return;
        }

        String valor = tablaCuotas.getValueAt(fila, 1).toString();
        int respuesta = JOptionPane.showConfirmDialog(this, "Confirma el pago de la cuota N° " + numeroCuota + "\nMonto: " + valor, "Confirmar pago", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        boolean resultado = controlador.pagarCuota(arriendo.getNumArriendo(), numeroCuota);
        if (resultado) {
            mostrarCuotas();
            JOptionPane.showMessageDialog(this, "Pago registrado correctamente.", "Pago exitoso", JOptionPane.INFORMATION_MESSAGE);

        } else {
            mostrarError("No fue posible registrar el pago.");
        }
    }

    // Formato de moneda chilena
    private String formatoMoneda(int valor) {
        NumberFormat formato = NumberFormat.getCurrencyInstance( Locale.forLanguageTag("es-CL"));
        formato.setMaximumFractionDigits(0);
        return formato.format(valor);
    }

    // Mensajes de error
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "CarRent", JOptionPane.ERROR_MESSAGE);
    }
}