
package vista;

import controlador.ControladorCarRent;
import java.awt.*;
import javax.swing.*;
import modelo.ClienteModel;

/**
 * Ventana para registrar nuevos clientes.
 */
public class VtnGestionCliente extends JDialog {

    private final ControladorCarRent controlador;
    private JTextField txtCedula;
    private JTextField txtNombre;
    private JCheckBox chkVigente;
    private JButton btnGuardar;
    private JButton btnCancelar;

    // Constructor
    public VtnGestionCliente(Frame padre, ControladorCarRent controlador) {
        super(padre, "Registro de clientes", true);
        this.controlador = controlador;

        inicializarComponentes();
        configurarEventos();
    }

    // Configuracion de la interfaz grafica
    private void inicializarComponentes() {
        setSize(460, 300);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("REGISTRO DE CLIENTES", SwingConstants.CENTER);

        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        titulo.setBackground(new Color(34, 105, 70));
        titulo.setOpaque(true);

        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(titulo, BorderLayout.NORTH);

        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 10, 15));

        panelDatos.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        txtCedula = new JTextField();
        txtNombre = new JTextField();

        chkVigente = new JCheckBox("Vigente", true);

        panelDatos.add(new JLabel("Cedula:"));
        panelDatos.add(txtCedula);

        panelDatos.add(new JLabel("Nombre completo:"));
        panelDatos.add(txtNombre);

        panelDatos.add(new JLabel("Estado:"));
        panelDatos.add(chkVigente);

        add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnGuardar = new JButton("Guardar cliente");
        btnCancelar = new JButton("Cancelar");

        btnGuardar.setBackground(new Color(36, 115, 69));
        btnGuardar.setForeground(Color.BLACK);

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        panelBotones.setBorder(BorderFactory.createEmptyBorder(5, 10, 15, 10));

        add(panelBotones, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(btnGuardar);
    }

    // Programacion orientada a eventos
    private void configurarEventos() {
        btnGuardar.addActionListener(e -> guardarCliente());
        btnCancelar.addActionListener(e -> dispose());
    }

    // Evento guardar cliente
    private void guardarCliente() {
        String cedula = txtCedula.getText().trim();
        String nombre = txtNombre.getText().trim();
        boolean vigente = chkVigente.isSelected();

        ClienteModel validador = new ClienteModel();
        if (!validador.validarCedula(cedula) || !validador.validarNombre(nombre)) {
            JOptionPane.showMessageDialog(this, "Debe completar todos los campos.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ClienteModel cliente = new ClienteModel(
                cedula, nombre, vigente);

        if (controlador.agregarCliente(cliente)) {
            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "El cliente ya existe o sus datos son invalidos.", "Error de registro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
