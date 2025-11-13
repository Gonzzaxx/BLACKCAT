package Vista;

import Controlador.SessionController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaRegistro extends JFrame {

    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField();
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField();
    private final JLabel lblNombre = new JLabel("Nombre Completo:");
    private final JTextField txtNombre = new JTextField();
    private final JButton btnRegistrar = new JButton("Registrar");

    private final JFrame ventanaAnterior;
    private final SessionController sessionController;

    public VentanaRegistro(JFrame ventanaAnterior, SessionController sessionController) {
        super("Registro de Usuario");
        this.ventanaAnterior = ventanaAnterior;
        this.sessionController = sessionController;
        inicializarVentana();
        setupListeners();
    }

    private void inicializarVentana() {
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(lblUsuario);
        add(txtUsuario);
        add(lblClave);
        add(txtClave);
        add(lblNombre);
        add(txtNombre);
        add(new JPanel());
        add(btnRegistrar);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                ventanaAnterior.setVisible(true);
            }
        });
    }

    private void setupListeners() {
        btnRegistrar.addActionListener(e -> registrarUsuario());
    }

    public void mostrarVentana() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void registrarUsuario() {
        String usuario = txtUsuario.getText();
        String clave = new String(txtClave.getPassword());
        String nombre = txtNombre.getText();

        try {
            sessionController.registrarUsuario(usuario, clave, nombre);

            JOptionPane.showMessageDialog(this, "Usuario registrado.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            ventanaAnterior.setVisible(true);

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error de Registro", JOptionPane.ERROR_MESSAGE);
        }
    }
}