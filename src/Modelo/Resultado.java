package Modelo;

import java.io.Serializable;

public class Resultado implements Serializable {
    private final int numeroGanador;
    private final String colorGanador;
    private final boolean acierto;
    private final int montoApostado;
    private final TipoApuesta tipoApuesta;

    public Resultado(int numeroGanador, String colorGanador, boolean acierto, int montoApostado, TipoApuesta tipoApuesta) {
        this.numeroGanador = numeroGanador;
        this.colorGanador = colorGanador;
        this.acierto = acierto;
        this.montoApostado = montoApostado;
        this.tipoApuesta = tipoApuesta;
    }

    public int getNumeroGanador() { return numeroGanador; }
    public String getColorGanador() { return colorGanador; }
    public boolean isAcierto() { return acierto; }
    public int getMontoApostado() { return montoApostado; }
    public TipoApuesta getTipoApuesta() { return tipoApuesta; }

    @Override
    public String toString() {
        String resultadoTexto = isAcierto() ? "GANÓ" : "PERDIÓ";
        return String.format("N° %d (%s) | Apuesta: %s | Monto: $%d | Resultado: %s",
                numeroGanador, colorGanador, tipoApuesta.name(), montoApostado, resultadoTexto);
    }
}