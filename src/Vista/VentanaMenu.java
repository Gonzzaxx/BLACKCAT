package Vista;

import Controlador.RuletaController;
import Controlador.ResultadoController;
import Controlador.SessionController;
import Modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaMenu extends JFrame {

    private final SessionController sessionController;
    private final RuletaController ruletaController;
    private final ResultadoController resultadoController;
    private final Usuario usuarioActual;

    private final JLabel etiquetaSaldo = new JLabel();

    public VentanaMenu(Usuario usuarioLogeado, SessionController sessionController, RuletaController ruletaController, ResultadoController resultadoController) {
        super("Menú de Juegos - Usuario: " + usuarioLogeado.getNombre());
        this.usuarioActual = usuarioLogeado;
        this.sessionController = sessionController;
        this.ruletaController = ruletaController;
        this.resultadoController = resultadoController;
        inicializarVentana();
    }

    private void inicializarVentana() {
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridLayout(0, 1, 10, 10));

        JLabel titulo = new JLabel("Bienvenido al Casino Black Cat");
        titulo.setFont(new Font("Serif", Font.BOLD, 20));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        etiquetaSaldo.setHorizontalAlignment(SwingConstants.CENTER);
        refrescarSaldo();

        JButton botonRuleta = new JButton("Ruleta");
        JButton botonEstadisticas = new JButton("Ver Estadísticas");
        JButton botonEliminarUsuario = new JButton("Eliminar Cuenta");
        JButton botonCerrarSesion = new JButton("Cerrar Sesión");

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                cerrarAplicacion();
            }
        });

        botonRuleta.addActionListener(e -> {
            setVisible(false);
            new VentanaRuleta(this, usuarioActual, ruletaController).mostrarVentana();
        });

        botonEstadisticas.addActionListener(e -> {
            new VentanaEstadisticas(this, resultadoController).mostrarVentana();
        });

        botonEliminarUsuario.addActionListener(e -> {
            setVisible(false);
            new VentanaEliminarUsuario(this, usuarioActual, sessionController).mostrarVentana();
        });

        botonCerrarSesion.addActionListener(e -> {
            sessionController.cerrarSesion();
            sessionController.guardarUsuarios(); // GUARDA ANTES DE SALIR
            dispose();
            System.exit(0);
        });

        add(titulo);
        add(etiquetaSaldo);
        add(botonRuleta);
        add(botonEstadisticas);
        add(botonEliminarUsuario);
        add(botonCerrarSesion);

        setLocationRelativeTo(null);
    }

    public void refrescarSaldo() {
        etiquetaSaldo.setText("Saldo: $" + ruletaController.getSaldoUsuario());
    }

    public void mostrarVentana() {
        setVisible(true);
        refrescarSaldo();
    }

    private void cerrarAplicacion() {
        sessionController.guardarUsuarios();
        dispose();
        System.exit(0);
    }
}