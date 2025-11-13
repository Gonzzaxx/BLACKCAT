package Vista;

import Controlador.ResultadoController;
import Modelo.Resultado;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class VentanaEstadisticas extends JFrame {

    private final ResultadoController resultadoController;
    private final JFrame ventanaAnterior;
    private final JTextArea areaEstadisticas = new JTextArea(10, 30);

    public VentanaEstadisticas(JFrame ventanaAnterior, ResultadoController resultadoController) {
        super("Estadísticas y Historial");
        this.ventanaAnterior = ventanaAnterior;
        this.resultadoController = resultadoController;
        inicializarVentana();
    }

    private void inicializarVentana() {
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        areaEstadisticas.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaEstadisticas);

        add(scrollPane, BorderLayout.CENTER);

        cargarEstadisticas();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                ventanaAnterior.setVisible(true);
            }
        });

        setLocationRelativeTo(null);
    }

    private void cargarEstadisticas() {
        // En I.06 se implementaría la clase Modelo.Estadisticas y se llamaría aquí.
        // Por ahora, solo listamos el historial de resultados (I.05).

        List<Resultado> historial = resultadoController.getHistorialDelUsuarioActual();
        StringBuilder sb = new StringBuilder();
        sb.append("--- Historial de Jugadas ---\n");
        sb.append("Rondas jugadas: ").append(historial.size()).append("\n\n");

        for (int i = 0; i < historial.size(); i++) {
            sb.append(String.format("Ronda %d: %s\n", i + 1, historial.get(i).toString()));
        }

        areaEstadisticas.setText(sb.toString());
    }

    public void mostrarVentana() {
        setVisible(true);
    }
}