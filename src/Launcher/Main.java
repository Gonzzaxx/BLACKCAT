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
            // 1. Crear instancias del Modelo
            Ruleta ruleta = new Ruleta();

            // 2. Crear instancias de los Controladores (Inyección de Dependencia)
            SessionController sessionController = new SessionController();
            RuletaController ruletaController = new RuletaController(ruleta, sessionController);
            ResultadoController resultadoController = new ResultadoController(sessionController);

            // 3. Iniciar la primera Vista, inyectando todas las dependencias
            new VentanaLogin(sessionController, ruletaController, resultadoController).mostrarVentana();
        });
    }
}