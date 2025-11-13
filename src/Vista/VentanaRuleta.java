package Vista;

import Controlador.RuletaController;
import Modelo.TipoApuesta;
import Modelo.Usuario;
import Modelo.Resultado; // Importar Resultado
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.Font;
import java.awt.Color;

public class VentanaRuleta extends JFrame {

    private final RuletaController ruletaController;
    private final Usuario usuarioActual;
    private final JFrame ventanaAnterior;

    private final JTextField campoApuesta = new JTextField(10);
    private final JLabel etiquetaResultado = new JLabel("¡Gira la ruleta!");
    private final JLabel etiquetaMensaje = new JLabel("");
    private final JLabel etiquetaSaldo = new JLabel();
    private final JButton botonRojo = new JButton("Rojo");
    private final JButton botonNegro = new JButton("Negro");
    private final JButton botonPar = new JButton("Par");
    private final JButton botonImpar = new JButton("Impar");
    private final JButton botonVerde = new JButton("Verde (0)");
    // El botón de estadísticas no se declara aquí

    private Timer timer;
    private final Random random = new Random();
    private static final int DURACION_ANIMACION = 3000;

    public VentanaRuleta(JFrame ventanaAnterior, Usuario usuarioLogeado, RuletaController ruletaController) {
        super("Casino Black Cat");
        this.ventanaAnterior = ventanaAnterior;
        this.usuarioActual = usuarioLogeado;
        this.ruletaController = ruletaController;
        inicializarVentana();
        setupListeners();
    }

    private void inicializarVentana() {
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridLayout(0, 1, 10, 10));

        etiquetaSaldo.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaSaldo.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel panelApuesta = new JPanel(new FlowLayout());
        panelApuesta.add(new JLabel("Monto a apostar: "));
        panelApuesta.add(campoApuesta);

        JPanel panelBotones = new JPanel(new FlowLayout());
        botonRojo.setBackground(new Color(200, 0, 0));
        botonRojo.setForeground(Color.WHITE);
        botonNegro.setBackground(new Color(50, 50, 50));
        botonNegro.setForeground(Color.WHITE);
        botonVerde.setBackground(new Color(0, 150, 0));
        botonVerde.setForeground(Color.WHITE);

        panelBotones.add(botonRojo);
        panelBotones.add(botonNegro);
        panelBotones.add(botonPar);
        panelBotones.add(botonImpar);
        panelBotones.add(botonVerde);

        JPanel panelResultados = new JPanel(new FlowLayout());
        panelResultados.add(etiquetaResultado);

        JPanel panelMensaje = new JPanel(new FlowLayout());
        panelMensaje.add(etiquetaMensaje);

        add(etiquetaSaldo);
        add(panelApuesta);
        add(panelBotones);
        add(panelResultados);
        add(panelMensaje);
    }

    private void setupListeners() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                ventanaAnterior.setVisible(true);
                if (ventanaAnterior instanceof VentanaMenu) {
                    ((VentanaMenu) ventanaAnterior).refrescarSaldo();
                }
                dispose();
            }
        });

        botonRojo.addActionListener(e -> iniciarAnimacionYJuego(TipoApuesta.ROJO));
        botonNegro.addActionListener(e -> iniciarAnimacionYJuego(TipoApuesta.NEGRO));
        botonPar.addActionListener(e -> iniciarAnimacionYJuego(TipoApuesta.PAR));
        botonImpar.addActionListener(e -> iniciarAnimacionYJuego(TipoApuesta.IMPAR));
        botonVerde.addActionListener(e -> iniciarAnimacionYJuego(TipoApuesta.VERDE));
    }

    public void mostrarVentana() {
        refrescarSaldo();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void iniciarAnimacionYJuego(TipoApuesta tipoApuesta) {
        try {
            int monto = Integer.parseInt(campoApuesta.getText());

            habilitarBotones(false);

            long tiempoInicio = System.currentTimeMillis();
            timer = new Timer(50, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (System.currentTimeMillis() - tiempoInicio < DURACION_ANIMACION) {
                        etiquetaResultado.setText("Girando... " + random.nextInt(37));
                    } else {
                        timer.stop();
                        ejecutarRonda(tipoApuesta, monto);
                        habilitarBotones(true);
                    }
                }
            });
            timer.start();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un monto válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarRonda(TipoApuesta tipoApuesta, int monto) {
        try {
            // Capturamos el objeto Resultado completo
            Resultado resultado = ruletaController.jugarRonda(tipoApuesta, monto);

            refrescarSaldo();

            // CORRECCIÓN DE VISUALIZACIÓN: Usar los getters del objeto Resultado
            etiquetaResultado.setText("Ronda Finalizada. Número " + resultado.getNumeroGanador() + " (" + resultado.getColorGanador() + ")");

            etiquetaMensaje.setText(resultado.isAcierto() ? "¡Felicidades, ganaste!" : "Lo siento, perdiste.");

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error en la Apuesta", JOptionPane.ERROR_MESSAGE);
            habilitarBotones(true);
        }
    }

    private void habilitarBotones(boolean habilitar) {
        botonRojo.setEnabled(habilitar);
        botonNegro.setEnabled(habilitar);
        botonPar.setEnabled(habilitar);
        botonImpar.setEnabled(habilitar);
        botonVerde.setEnabled(habilitar);
        campoApuesta.setEnabled(habilitar);
    }

    private void refrescarSaldo() {
        etiquetaSaldo.setText("Saldo: $" + ruletaController.getSaldoUsuario());
    }
}