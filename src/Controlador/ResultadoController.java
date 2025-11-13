package Controlador;

import Modelo.Resultado;
import java.util.List;
import java.util.ArrayList;

public class ResultadoController {

    private final SessionController sessionController;

    public ResultadoController(SessionController sessionController) {
        this.sessionController = sessionController;
    }

    public List<Resultado> getHistorialDelUsuarioActual() {
        if (sessionController.hayUsuario()) {
            return sessionController.getUsuarioActual().getHistorial();
        }
        return new ArrayList<>();
    }
}