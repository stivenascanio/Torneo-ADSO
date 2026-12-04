package co.edu.sena.torneo.vista;

import co.edu.sena.torneo.excepciones.TorneoException;
import co.edu.sena.torneo.modelo.Aprendiz;
import co.edu.sena.torneo.modelo.Equipo;
import co.edu.sena.torneo.modelo.Instructor;
import co.edu.sena.torneo.modelo.Jugador;
import co.edu.sena.torneo.modelo.Partido;
import co.edu.sena.torneo.modelo.Sancion;
import co.edu.sena.torneo.servicio.DatosDemo;
import co.edu.sena.torneo.servicio.Torneo;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuConsola {

    static Scanner sc = new Scanner(System.in);
    static Torneo torneo = new Torneo();

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Debes escribir un número entero. Intenta de nuevo");
            }
        }
    }

    static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    static void mostrarMenu() {
        System.out.println();
        System.out.println("== TORNEO INTERFICHAS ==");
        System.out.println("1. Registrar equipo");
        System.out.println("2. Registrar jugador");
        System.out.println("3. Inscribir jugador en un equipo");
        System.out.println("4. Programar partido");
        System.out.println("5. Registrar resultado");
        System.out.println("6. Tabla de posiciones");
        System.out.println("7. Sancionar jugador");
        System.out.println("8. Ver jugadores sancionados");
        System.out.println("0. Salir");
    }

    static void registrarEquipo() throws TorneoException {
        String nombre = leerTexto("Nombre del equipo: ");
        int opcionDeporte = leerEntero("Deporte (1 = Futbol sala, 2 = Baloncesto): ");
        String deporte;
        if (opcionDeporte == 1) {
            deporte = Equipo.FUTBOL_SALA;
        } else if (opcionDeporte == 2) {
            deporte = Equipo.BALONCESTO;
        } else {
            throw new TorneoException("Deporte no valido");
        }
        int cupo = leerEntero("Cupo de jugadores: ");
        torneo.registrarEquipo(nombre, deporte, cupo);
        System.out.println("Equipo registrado");
    }

    static void registrarJugador() throws TorneoException {
        int tipo = leerEntero("Tipo (1 = Aprendiz, 2 = Instructor): ");
        if (tipo != 1 && tipo != 2) {
            throw new TorneoException("Tipo de jugador no valido");
        }
        String documento = leerTexto("Documento: ");
        String nombre = leerTexto("Nombre: ");
        String correo = leerTexto("Correo: ");

        Jugador jugador;
        if (tipo == 1) {
            String ficha = leerTexto("Ficha: ");
            jugador = new Aprendiz(documento, nombre, correo, ficha);
        } else {
            String area = leerTexto("Area: ");
            jugador = new Instructor(documento, nombre, correo, area);
        }
        torneo.registrarJugador(jugador);
        System.out.println("Jugador registrado");
    }

    static void inscribir() throws TorneoException {
        String documento = leerTexto("Documento del jugador: ");
        System.out.println("Equipos disponibles:");
        for (Equipo e : torneo.getEquipos()) {
            System.out.println("- " + e.getNombre() + " (" + e.getDeporte() + ")");
        }
        String equipo = leerTexto("Nombre del equipo: ");
        torneo.inscribir(documento, equipo);
        System.out.println("Jugador inscrito correctamente");
    }

    static void programarPartido() throws TorneoException {
        System.out.println("Equipos disponibles:");
        for (Equipo e : torneo.getEquipos()) {
            System.out.println("- " + e.getNombre() + " (" + e.getDeporte() + ")");
        }
        String local = leerTexto("Equipo local: ");
        String visitante = leerTexto("Equipo visitante: ");
        torneo.programarPartido(local, visitante);
        System.out.println("Partido programado");
    }

    static void registrarResultado() throws TorneoException {
        ArrayList<Partido> partidos = torneo.getPartidos();
        if (partidos.isEmpty()) {
            System.out.println("No hay partidos programados");
            return;
        }
        for (int i = 0; i < partidos.size(); i++) {
            Partido p = partidos.get(i);
            String estado;
            if (p.isJugado()) {
                estado = "jugado";
            } else {
                estado = "pendiente";
            }
            System.out.println((i + 1) + ". " + p.getLocal().getNombre()
                    + " vs " + p.getVisitante().getNombre() + " (" + estado + ")");
        }
        int numero = leerEntero("Numero del partido: ");
        int golesLocal = leerEntero("Goles/puntos del local: ");
        int golesVisitante = leerEntero("Goles/puntos del visitante: ");

        int puntos = torneo.registrarResultado(numero, golesLocal, golesVisitante);
        if (golesLocal == golesVisitante) {
            System.out.println("Empate registrado. Cada equipo suma " + puntos + " punto");
        } else {
            System.out.println("Resultado registrado. El ganador suma " + puntos + " puntos");
        }
    }

    static void verTabla() {
        System.out.println("TABLA DE POSICIONES");
        for (Equipo e : torneo.tablaPosiciones()) {
            System.out.println(e.getNombre() + " (" + e.getDeporte() + ") - PJ: " + e.getPartidosJugados()
                    + " - Pts: " + e.getPuntos() + " - DG: " + e.getDiferenciaGoles());
        }
        System.out.println("PARTIDOS PENDIENTES");
        ArrayList<Partido> pendientes = torneo.partidosPendientes();
        if (pendientes.isEmpty()) {
            System.out.println("Ninguno");
        } else {
            for (Partido p : pendientes) {
                System.out.println(p.getLocal().getNombre() + " vs " + p.getVisitante().getNombre());
            }
        }
    }

    static void sancionar() throws TorneoException {
        String documento = leerTexto("Documento del jugador: ");
        int dias = leerEntero("Dias de sancion: ");
        Sancion sancion = torneo.sancionar(documento, dias);
        System.out.println("Jugador sancionado hasta " + sancion.getFechaFin());
    }

    static void verSancionados() {
        ArrayList<Sancion> lista = torneo.sancionadosVigentes();
        if (lista.isEmpty()) {
            System.out.println("No hay jugadores sancionados");
        } else {
            for (Sancion s : lista) {
                System.out.println(s.getJugador().getNombre() + " - termina: " + s.getFechaFin()
                        + " - dias restantes: " + s.diasRestantes());
            }
        }
    }

    public static void main(String[] args) {
        try {
            DatosDemo.cargar(torneo);
            System.out.println("Datos iniciales cargados");
        } catch (TorneoException e) {
            System.out.println("Error cargando datos: " + e.getMessage());
        }

        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("Tu opcion: ");
            try {
                switch (opcion) {
                    case 1:
                        registrarEquipo();
                        break;
                    case 2:
                        registrarJugador();
                        break;
                    case 3:
                        inscribir();
                        break;
                    case 4:
                        programarPartido();
                        break;
                    case 5:
                        registrarResultado();
                        break;
                    case 6:
                        verTabla();
                        break;
                    case 7:
                        sancionar();
                        break;
                    case 8:
                        verSancionados();
                        break;
                    case 0:
                        System.out.println("Hasta pronto");
                        break;
                    default:
                        System.out.println("Opción no valida");
                }
            } catch (TorneoException e) {
                System.out.println("Error (" + e.getClass().getSimpleName() + "): " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dato invalido: " + e.getMessage());
            }
        }
        sc.close();
    }
}