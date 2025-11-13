package Vista;

import Controlador.RuletaController;
import Controlador.ResultadoController;
import Controlador.SessionController;
import Modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaLogin extends JFrame {

    private final SessionController sessionController;
    private final RuletaController ruletaController;
    private final ResultadoController resultadoController;

    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField();
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField();
    private final JButton btnIngresar = new JButton("Ingresar");
    private final JButton btnRegistrar = new JButton("Registrar");

    public VentanaLogin(SessionController sessionController, RuletaController ruletaController, ResultadoController resultadoController) {
        super("Casino Black Cat");
        this.sessionController = sessionController;
        this.ruletaController = ruletaController;
        this.resultadoController = resultadoController;
        inicializarVentana();
        setupListeners();
    }

    private void inicializarVentana() {
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        add(lblUsuario);
        add(txtUsuario);
        add(lblClave);
        add(txtClave);
        add(new JPanel());
        add(btnIngresar);
        add(new JPanel());
        add(btnRegistrar);
    }

    private void setupListeners() {
        btnIngresar.addActionListener(e -> login());

        btnRegistrar.addActionListener(e -> {
            setVisible(false);
            new VentanaRegistro(this, sessionController).mostrarVentana();
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sessionController.guardarUsuarios();
                dispose();
                System.exit(0);
            }
        });
    }

    public void mostrarVentana() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void login() {
        String usuario = txtUsuario.getText();
        String clave = new String(txtClave.getPassword());

        try {
            if (sessionController.iniciarSesion(usuario, clave)) {
                Usuario usuarioLogeado = sessionController.getUsuarioActual();

                JOptionPane.showMessageDialog(this, "¡Bienvenido, " + usuarioLogeado.getNombre() + "!", "Correcto", JOptionPane.INFORMATION_MESSAGE);
                dispose();

                new VentanaMenu(usuarioLogeado, sessionController, ruletaController, resultadoController).mostrarVentana();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseñas incorrectas.", "Error de Inicio", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}