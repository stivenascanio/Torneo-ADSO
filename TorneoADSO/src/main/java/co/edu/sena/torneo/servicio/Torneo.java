package co.edu.sena.torneo.servicio;

import co.edu.sena.torneo.excepciones.CupoLlenoException;
import co.edu.sena.torneo.excepciones.JugadorSancionadoException;
import co.edu.sena.torneo.excepciones.LimiteEquiposException;
import co.edu.sena.torneo.excepciones.TorneoException;
import co.edu.sena.torneo.modelo.Equipo;
import co.edu.sena.torneo.modelo.Jugador;
import co.edu.sena.torneo.modelo.Partido;
import co.edu.sena.torneo.modelo.PartidoBaloncesto;
import co.edu.sena.torneo.modelo.PartidoFutbol;
import co.edu.sena.torneo.modelo.Sancion;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class Torneo {

    private HashMap<String, Equipo> equipos = new HashMap<String, Equipo>();
    private HashMap<String, Jugador> jugadores = new HashMap<String, Jugador>();
    private ArrayList<Partido> partidos = new ArrayList<Partido>();
    private ArrayList<Sancion> sanciones = new ArrayList<Sancion>();

    public void registrarEquipo(String nombre, String deporte, int cupo) throws TorneoException {
        if (equipos.containsKey(nombre)) {
            throw new TorneoException("Ya existe un equipo con el nombre " + nombre);
        }
        equipos.put(nombre, new Equipo(nombre, deporte, cupo));
    }

    public void registrarJugador(Jugador jugador) throws TorneoException {
        if (jugadores.containsKey(jugador.getDocumento())) {
            throw new TorneoException("Ya existe un jugador con el documento " + jugador.getDocumento());
        }
        jugadores.put(jugador.getDocumento(), jugador);
    }

    public void inscribir(String documento, String nombreEquipo) throws TorneoException {
        Jugador jugador = jugadores.get(documento);
        if (jugador == null) {
            throw new TorneoException("El jugador no existe");
        }

        Equipo equipo = equipos.get(nombreEquipo);
        if (equipo == null) {
            throw new TorneoException("El equipo no existe");
        }

        if (equipo.getJugadores().contains(jugador)) {
            throw new TorneoException(jugador.getNombre() + " ya está inscrito en " + equipo.getNombre());
        }

        Sancion sancion = buscarSancionVigente(jugador);
        if (sancion != null) {
            throw new JugadorSancionadoException(jugador.getNombre()
                    + " está sancionado. Le quedan " + sancion.diasRestantes() + " días");
        }

        if (!equipo.tieneCupo()) {
            throw new CupoLlenoException("El equipo " + equipo.getNombre()
                    + " ya completó su cupo de " + equipo.getCupo() + " jugadores");
        }

        if (jugador.getEquipos() >= jugador.maxEquipos()) {
            throw new LimiteEquiposException(jugador.getNombre() + " ya está inscrito en "
                    + jugador.getEquipos() + " equipo(s) y su límite es " + jugador.maxEquipos());
        }

        equipo.agregarJugador(jugador);
        jugador.sumarEquipo();
    }

    public void programarPartido(String nombreLocal, String nombreVisitante) throws TorneoException {
        Equipo local = equipos.get(nombreLocal);
        Equipo visitante = equipos.get(nombreVisitante);

        if (local == null || visitante == null) {
            throw new TorneoException("Alguno de los equipos no existe");
        }
        if (local == visitante) {
            throw new TorneoException("Un equipo no puede jugar contra sí mismo");
        }
        if (!local.getDeporte().equals(visitante.getDeporte())) {
            throw new TorneoException("Solo juegan entre sí equipos del mismo deporte");
        }

        if (local.getDeporte().equals(Equipo.FUTBOL_SALA)) {
            partidos.add(new PartidoFutbol(local, visitante));
        } else {
            partidos.add(new PartidoBaloncesto(local, visitante));
        }
    }

    public int registrarResultado(int numero, int golesLocal, int golesVisitante) throws TorneoException {
        if (numero < 1 || numero > partidos.size()) {
            throw new TorneoException("Ese partido no existe");
        }
        return partidos.get(numero - 1).registrarResultado(golesLocal, golesVisitante);
    }

    public Sancion sancionar(String documento, LocalDate inicio, int dias) throws TorneoException {
        Jugador jugador = jugadores.get(documento);
        if (jugador == null) {
            throw new TorneoException("El jugador no existe");
        }
        if (dias < 1) {
            throw new TorneoException("Los días de sanción deben ser al menos 1");
        }
        Sancion sancion = new Sancion(jugador, inicio, dias);
        sanciones.add(sancion);
        return sancion;
    }

    public Sancion sancionar(String documento, int dias) throws TorneoException {
        return sancionar(documento, LocalDate.now(), dias);
    }

    private Sancion buscarSancionVigente(Jugador jugador) {
        for (Sancion s : sanciones) {
            if (s.getJugador() == jugador && s.estaVigente()) {
                return s;
            }
        }
        return null;
    }

    public ArrayList<Sancion> sancionadosVigentes() {
        ArrayList<Sancion> lista = new ArrayList<Sancion>();
        for (Sancion s : sanciones) {
            if (s.estaVigente()) {
                lista.add(s);
            }
        }
        return lista;
    }

    public ArrayList<Equipo> getEquipos() {
        return new ArrayList<Equipo>(equipos.values());
    }

    public ArrayList<Partido> getPartidos() {
        return new ArrayList<Partido>(partidos);
    }

    public ArrayList<Partido> partidosPendientes() {
        ArrayList<Partido> lista = new ArrayList<Partido>();
        for (Partido p : partidos) {
            if (!p.isJugado()) {
                lista.add(p);
            }
        }
        return lista;
    }

    public ArrayList<Equipo> tablaPosiciones() {
        ArrayList<Equipo> lista = new ArrayList<Equipo>(equipos.values());
        Collections.sort(lista, new Comparator<Equipo>() {
            @Override
            public int compare(Equipo a, Equipo b) {
                if (b.getPuntos() != a.getPuntos()) {
                    return b.getPuntos() - a.getPuntos();
                }
                return b.getDiferenciaGoles() - a.getDiferenciaGoles();
            }
        });
        return lista;
    }
}
