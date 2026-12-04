package co.edu.sena.torneo.modelo;

import co.edu.sena.torneo.excepciones.TorneoException;

public abstract class Partido implements Puntuable {

    private Equipo local;
    private Equipo visitante;
    private boolean jugado;
    private int golesLocal;
    private int golesVisitante;

    public Partido(Equipo local, Equipo visitante) {
        if (local == null || visitante == null) {
            throw new IllegalArgumentException("El partido necesita dos equipos");
        }
        this.local = local;
        this.visitante = visitante;
        this.jugado = false;
    }

    public int registrarResultado(int golesLocal, int golesVisitante) throws TorneoException {
        if (jugado) {
            throw new TorneoException("Este partido ya fue jugado");
        }
        if (golesLocal < 0 || golesVisitante < 0) {
            throw new TorneoException("El marcador no puede ser negativo");
        }
        if (golesLocal == golesVisitante && !permiteEmpate()) {
            throw new TorneoException("El baloncesto no admite empates. El partido sigue pendiente");
        }

        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
        this.jugado = true;

        int diferencia = golesLocal - golesVisitante;
        if (diferencia > 0) {
            local.sumarResultado(puntosVictoria(), diferencia);
            visitante.sumarResultado(0, -diferencia);
            return puntosVictoria();
        } else if (diferencia < 0) {
            visitante.sumarResultado(puntosVictoria(), -diferencia);
            local.sumarResultado(0, diferencia);
            return puntosVictoria();
        } else {
            local.sumarResultado(1, 0);
            visitante.sumarResultado(1, 0);
            return 1;
        }
    }

    public Equipo getLocal() {
        return local;
    }

    public Equipo getVisitante() {
        return visitante;
    }

    public boolean isJugado() {
        return jugado;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }
}