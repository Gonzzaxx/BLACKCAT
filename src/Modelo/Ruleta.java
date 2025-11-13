package Modelo;

import java.util.Random;
import java.util.Arrays;
import java.util.List;

public class Ruleta {

    private final Random rng = new Random();
    private final List<Integer> NUMEROS_ROJOS = Arrays.asList(
            1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36
    );

    public Ruleta(int saldoInicial) {
    }

    public Ruleta() { this(0); }

    public int girarRuleta() {
        return rng.nextInt(37);
    }

    private boolean esRojo(int n) {
        return NUMEROS_ROJOS.contains(n);
    }

    public boolean evaluarResultado(int numero, TipoApuesta tipo) {

        if (numero == 0) {
            return tipo == TipoApuesta.VERDE;
        }

        return switch (tipo) {
            case ROJO -> esRojo(numero);
            case NEGRO -> !esRojo(numero);
            case PAR -> numero % 2 == 0;
            case IMPAR -> numero % 2 == 1;
            case VERDE -> false;
            default -> false;
        };
    }

    public boolean jugar(TipoApuesta tipo, int monto) {
        int numeroGanador = girarRuleta();
        return evaluarResultado(numeroGanador, tipo);
    }
}