package co.edu.sena.torneo.modelo;

import java.util.ArrayList;

public class Equipo {

    public static final String FUTBOL_SALA = "Fútbol sala";
    public static final String BALONCESTO = "Baloncesto";

    private String nombre;
    private String deporte;
    private int cupo;
    private int puntos;
    private int partidosJugados;
    private int diferenciaGoles;
    private ArrayList<Jugador> jugadores = new ArrayList<Jugador>();

    public Equipo(String nombre, String deporte, int cupo) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío");
        }
        if (deporte == null || (!deporte.equals(FUTBOL_SALA) && !deporte.equals(BALONCESTO))) {
            throw new IllegalArgumentException("Deporte no válido");
        }
        if (cupo < 1) {
            throw new IllegalArgumentException("El cupo debe ser al menos 1");
        }
        this.nombre = nombre.trim();
        this.deporte = deporte;
        this.cupo = cupo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDeporte() {
        return deporte;
    }

    public int getCupo() {
        return cupo;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getPartidosJugados() {
        return partidosJugados;
    }

    public int getDiferenciaGoles() {
        return diferenciaGoles;
    }

    public ArrayList<Jugador> getJugadores() {
        return new ArrayList<Jugador>(jugadores);
    }

    public boolean tieneCupo() {
        return jugadores.size() < cupo;
    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
    }

    public void sumarResultado(int puntosGanados, int diferencia) {
        this.puntos = this.puntos + puntosGanados;
        this.diferenciaGoles = this.diferenciaGoles + diferencia;
        this.partidosJugados++;
    }
}