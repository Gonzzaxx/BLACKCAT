package Launcher;

import Controlador.RuletaController;
import Controlador.ResultadoController;
import Controlador.SessionController;
import Modelo.Ruleta;
import Vista.VentanaLogin;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            Ruleta ruleta = new Ruleta();

            SessionController sessionController = new SessionController();
            RuletaController ruletaController = new RuletaController(ruleta, sessionController);
            ResultadoController resultadoController = new ResultadoController(sessionController);

            new VentanaLogin(sessionController, ruletaController, resultadoController).mostrarVentana();
        });
    }
}