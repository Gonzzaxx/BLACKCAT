package Vista;

import Controlador.SessionController; // Nueva dependencia
import Modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaEliminarUsuario extends JFrame { // Extiende JFrame

    private final JLabel lblMensaje = new JLabel("Ingresa tu contraseña para confirmar:");
    private final JPasswordField txtClave = new JPasswordField();
    private final JButton btnConfirmar = new JButton("Confirmar");

    private final JFrame ventanaAnterior;
    private final Usuario usuarioActual;
    private final SessionController sessionController; // Inyección

    public VentanaEliminarUsuario(JFrame ventanaAnterior, Usuario usuarioActual, SessionController sessionController) {
        super("Eliminar Cuenta");
        this.ventanaAnterior = ventanaAnterior;
        this.usuarioActual = usuarioActual;
        this.sessionController = sessionController;
        inicializarVentana();
        setupListeners();
    }

    private void inicializarVentana() {
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 10));

        add(lblMensaje);
        add(txtClave);
        add(btnConfirmar);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                ventanaAnterior.setVisible(true);
            }
        });
    }

    private void setupListeners() {
        btnConfirmar.addActionListener(e -> eliminarUsuario());
    }

    public void mostrarVentana() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void eliminarUsuario() {
        String claveIngresada = new String(txtClave.getPassword());

        if (usuarioActual.validarCredenciales(usuarioActual.getUsername(), claveIngresada)) {
            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de que quieres eliminar la cuenta?\nEsta acción será irreversible.",
                    "Confirmar Eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                // Delegamos la eliminación al SessionController
                sessionController.eliminarUsuario(usuarioActual);

                JOptionPane.showMessageDialog(this, "Tu cuenta ha sido eliminada.", "Cuenta Eliminada", JOptionPane.INFORMATION_MESSAGE);

                dispose();
                ventanaAnterior.dispose();
                // Volvemos a iniciar el login
                // NOTA: Para no depender de crear VentanaLogin aquí, el Launcher es quien la crea.
                System.exit(0); // Cerramos la aplicación
            }
        } else {
            JOptionPane.showMessageDialog(this, "Contraseña incorrecta.", "Error de Contraseña", JOptionPane.ERROR_MESSAGE);
        }
    }
}