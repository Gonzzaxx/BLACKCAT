package Controlador;

import Modelo.Ruleta;
import Modelo.TipoApuesta;
import Modelo.Resultado;
import Modelo.Usuario;
import java.util.List;
import java.util.ArrayList;

public class RuletaController {

    private final Ruleta ruleta;
    private final SessionController sessionController;

    public RuletaController(Ruleta ruleta, SessionController sessionController) {
        this.ruleta = ruleta;
        this.sessionController = sessionController;
    }

    // Retorna el objeto Resultado completo
    public Resultado jugarRonda(TipoApuesta tipoApuesta, int monto) {
        if (!sessionController.hayUsuario()) {
            throw new IllegalStateException("Debe haber un usuario autenticado para jugar.");
        }
        Usuario usuario = sessionController.getUsuarioActual();

        if (monto <= 0 || monto > usuario.getSaldo()) {
            throw new IllegalArgumentException("Monto inválido o insuficiente. Saldo actual: $" + usuario.getSaldo());
        }

        int numeroGanador = ruleta.girarRuleta();
        boolean acierto = ruleta.evaluarResultado(numeroGanador, tipoApuesta);

        // Lógica de Ganancia
        int ganancia = 0;
        if (acierto) {
            ganancia = (tipoApuesta == TipoApuesta.VERDE) ? (monto * 35) : (monto * 1);
            usuario.setSaldo(usuario.getSaldo() + ganancia);
        } else {
            usuario.setSaldo(usuario.getSaldo() - monto);
        }

        // Determinar color para el registro
        String colorGanador;
        if (numeroGanador == 0) {
            colorGanador = "VERDE";
        } else {
            colorGanador = ruleta.evaluarResultado(numeroGanador, TipoApuesta.ROJO) ? "ROJO" : "NEGRO";
        }

        Resultado resultado = new Resultado(numeroGanador, colorGanador, acierto, monto, tipoApuesta);
        usuario.agregarResultado(resultado);

        sessionController.guardarUsuarios();

        return resultado;
    }

    public int getSaldoUsuario() {
        if (!sessionController.hayUsuario()) return 0;
        return sessionController.getUsuarioActual().getSaldo();
    }

    public void recargarSaldoUsuario(int monto) {
        if (!sessionController.hayUsuario()) {
            throw new IllegalStateException("Debe haber un usuario autenticado para recargar.");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a recargar debe ser positivo.");
        }
        Usuario usuario = sessionController.getUsuarioActual();
        usuario.setSaldo(usuario.getSaldo() + monto);
        sessionController.guardarUsuarios();
    }

    public List<Resultado> getHistorialUsuario() {
        if (!sessionController.hayUsuario()) {
            return new ArrayList<>();
        }
        return sessionController.getUsuarioActual().getHistorial();
    }
}