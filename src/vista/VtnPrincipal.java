package vista;

import controlador.ControladorCarRent;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Ventana principal del sistema CarRent.
 */
public class VtnPrincipal extends JFrame {

    private final ControladorCarRent controlador;

    // Colores del sistema
    private final Color VERDE = new Color(31, 107, 74);
    private final Color VERDE_CLARO = new Color(227, 241, 233);
    private final Color FONDO = new Color(240, 243, 247);
    private final Color ROJO = new Color(163, 56, 56);
    private final Color BORDE = new Color(185, 194, 204);
    private final Color TEXTO = new Color(31, 41, 51);
    private final Color TEXTO_SUAVE = new Color(75, 86, 99);

    // Tipos de icono para las opciones
    private static final int ICONO_CLIENTE = 0;
    private static final int ICONO_ARRIENDO = 1;
    private static final int ICONO_PAGO = 2;

    // Constructor
    public VtnPrincipal(ControladorCarRent controlador) {
        this.controlador = controlador;
        configurarVentana();
        inicializarComponentes();
    }

    // Configuracion de la ventana
    private void configurarVentana() {
        setTitle("CarRent - Sistema de Arriendo de Vehiculos");
        setSize(650, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    // Creacion de los componentes
    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(FONDO);
        setContentPane(panelPrincipal);

        panelPrincipal.add(crearEncabezado(), BorderLayout.NORTH);
        panelPrincipal.add(crearCuerpo(), BorderLayout.CENTER);

        // Pie de pagina
        JLabel pie = new JLabel(
                "CarRent 2026 | Sistema de Gestion de renta de vehículos",
                SwingConstants.CENTER);
        pie.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        pie.setForeground(TEXTO_SUAVE);
        pie.setBorder(new EmptyBorder(14, 0, 14, 0));
        panelPrincipal.add(pie, BorderLayout.SOUTH);
    }

    // Encabezado verde con auto, titulo y subtitulo
    private JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 0));
        encabezado.setBackground(VERDE);
        encabezado.setBorder(new EmptyBorder(22, 32, 22, 32));

        JLabel imagen = new JLabel(new Icon() {
            public int getIconWidth() { return 110; }
            public int getIconHeight() { return 48; }
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D dibujo = (Graphics2D) g.create();
                dibujo.translate(x, y);
                dibujo.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                // Carroceria y techo
                dibujo.setColor(Color.WHITE);
                dibujo.fillRoundRect(8, 20, 94, 20, 12, 12);
                dibujo.fillPolygon(new int[]{25, 40, 70, 85},
                        new int[]{22, 5, 5, 22}, 4);
                // Ventana
                dibujo.setColor(new Color(190, 225, 205));
                dibujo.fillPolygon(new int[]{35, 44, 66, 77},
                        new int[]{19, 9, 9, 19}, 4);
                // Ruedas verdes con borde blanco
                dibujo.setColor(VERDE);
                dibujo.fillOval(22, 32, 16, 16);
                dibujo.fillOval(72, 32, 16, 16);
                dibujo.setColor(Color.WHITE);
                dibujo.setStroke(new BasicStroke(3f));
                dibujo.drawOval(22, 32, 16, 16);
                dibujo.drawOval(72, 32, 16, 16);
                dibujo.dispose();
            }
        });

        JLabel titulo = new JLabel("CarRent");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("Sistema de Gestion de Arriendo de Vehiculos");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(Color.WHITE);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(2));
        textos.add(subtitulo);

        encabezado.add(imagen);
        encabezado.add(textos);
        return encabezado;
    }

    // Opciones del menu y boton de salir
    private JPanel crearCuerpo() {
        JPanel cuerpo = new JPanel(new BorderLayout());
        cuerpo.setBackground(FONDO);
        cuerpo.setBorder(new EmptyBorder(24, 32, 0, 32));

        // Panel de opciones
        JPanel panelOpciones = new JPanel(new GridLayout(3, 1, 0, 12));
        panelOpciones.setBackground(FONDO);

        JButton btnClientes = crearOpcion(ICONO_CLIENTE,
                "Gestionar Clientes",
                "Registrar, buscar y editar clientes");
        JButton btnArriendos = crearOpcion(ICONO_ARRIENDO,
                "Gestionar Arriendos",
                "Crear arriendos y asignar vehiculos");
        JButton btnPagoCuotas = crearOpcion(ICONO_PAGO,
                "Pago de Cuotas",
                "Registrar pagos y ver cuotas pendientes");

        // Eventos de los botones
        btnClientes.addActionListener(e -> {
            VtnGestionCliente ventana = new VtnGestionCliente(this, controlador);
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setVisible(true);
        });

        btnArriendos.addActionListener(e -> {
            VtnGestionArriendo ventana = new VtnGestionArriendo(this, controlador);
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setVisible(true);
        });

        btnPagoCuotas.addActionListener(e -> {
            VtnPagoCuota ventana = new VtnPagoCuota(controlador);
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setVisible(true);
        });

        panelOpciones.add(btnClientes);
        panelOpciones.add(btnArriendos);
        panelOpciones.add(btnPagoCuotas);

        // Boton salir, separado abajo
        JButton btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnSalir.setBackground(ROJO);
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.setOpaque(true);
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.setPreferredSize(new Dimension(0, 52));
        btnSalir.addActionListener(e -> salirSistema());

        cuerpo.add(panelOpciones, BorderLayout.NORTH);
        cuerpo.add(btnSalir, BorderLayout.SOUTH);
        return cuerpo;
    }

    // Metodo para crear una opcion del menu (icono + titulo + descripcion)
    private JButton crearOpcion(int tipoIcono, String texto, String descripcion) {
        JButton boton = new JButton();
        boton.setLayout(new BorderLayout(16, 0));
        boton.setPreferredSize(new Dimension(0, 76));
        boton.setBackground(Color.WHITE);
        boton.setOpaque(true);
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Borde gris + barra verde a la izquierda + margen interno
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 1, 1, 1, BORDE),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 6, 0, 0, VERDE),
                        new EmptyBorder(0, 10, 0, 16))));

        JLabel icono = new JLabel(new IconoOpcion(tipoIcono));

        JLabel lblTitulo = new JLabel(texto);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblTitulo.setForeground(TEXTO);

        JLabel lblDescripcion = new JLabel(descripcion);
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDescripcion.setForeground(TEXTO_SUAVE);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(Box.createVerticalGlue());
        textos.add(lblTitulo);
        textos.add(Box.createVerticalStrut(3));
        textos.add(lblDescripcion);
        textos.add(Box.createVerticalGlue());

        boton.add(icono, BorderLayout.WEST);
        boton.add(textos, BorderLayout.CENTER);

        // Efecto al pasar el mouse
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(245, 250, 247));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(Color.WHITE);
            }
        });

        return boton;
    }

    // Confirmacion de salida
    private void salirSistema() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea salir de CarRent?", "Confirmar salida",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Icono dibujado con Java2D para cada opcion del menu
     * (cuadro verde claro de 48x48 con un dibujo de linea en verde).
     */
    private class IconoOpcion implements Icon {

        private final int tipo;

        IconoOpcion(int tipo) {
            this.tipo = tipo;
        }

        public int getIconWidth() { return 48; }
        public int getIconHeight() { return 48; }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D dibujo = (Graphics2D) g.create();
            dibujo.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Fondo del icono
            dibujo.setColor(VERDE_CLARO);
            dibujo.fillRect(x, y, 48, 48);

            // Dibujo en una cuadricula de 24x24 centrada
            dibujo.translate(x + 12, y + 12);
            dibujo.setColor(VERDE);
            dibujo.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));

            switch (tipo) {
                case ICONO_CLIENTE:
                    dibujo.drawOval(8, 3, 8, 8);
                    dibujo.draw(new Arc2D.Float(4, 14, 16, 14, 0, 180, Arc2D.OPEN));
                    break;
                case ICONO_ARRIENDO:
                    Path2D auto = new Path2D.Float();
                    auto.moveTo(3, 19);
                    auto.lineTo(3, 14);
                    auto.lineTo(5, 8);
                    auto.lineTo(19, 8);
                    auto.lineTo(21, 14);
                    auto.lineTo(21, 19);
                    auto.closePath();
                    dibujo.draw(auto);
                    dibujo.fillOval(6, 13, 3, 3);
                    dibujo.fillOval(15, 13, 3, 3);
                    break;
                default:
                    dibujo.drawRect(2, 5, 20, 14);
                    dibujo.drawLine(2, 10, 22, 10);
                    dibujo.drawLine(6, 15, 10, 15);
                    break;
            }
            dibujo.dispose();
        }
    }
}