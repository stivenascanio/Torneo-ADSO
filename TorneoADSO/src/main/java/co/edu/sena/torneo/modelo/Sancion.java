package co.edu.sena.torneo.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Sancion {

    private Jugador jugador;
    private LocalDate fechaInicio;
    private int dias;

    public Sancion(Jugador jugador, LocalDate fechaInicio, int dias) {
        if (jugador == null || fechaInicio == null) {
            throw new IllegalArgumentException("La sanción necesita jugador y fecha");
        }
        if (dias < 1) {
            throw new IllegalArgumentException("Los días de sanción deben ser al menos 1");
        }
        this.jugador = jugador;
        this.fechaInicio = fechaInicio;
        this.dias = dias;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public LocalDate getFechaFin() {
        return fechaInicio.plusDays(dias);
    }

    public boolean estaVigente() {
        return LocalDate.now().isBefore(getFechaFin());
    }

    public long diasRestantes() {
        return Math.max(0, ChronoUnit.DAYS.between(LocalDate.now(), getFechaFin()));
    }
}