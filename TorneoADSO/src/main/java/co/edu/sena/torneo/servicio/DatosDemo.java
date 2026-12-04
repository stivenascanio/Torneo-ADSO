package co.edu.sena.torneo.servicio;

import co.edu.sena.torneo.excepciones.TorneoException;
import co.edu.sena.torneo.modelo.Aprendiz;
import co.edu.sena.torneo.modelo.Equipo;
import co.edu.sena.torneo.modelo.Instructor;
import java.time.LocalDate;

public class DatosDemo {

    public static void cargar(Torneo torneo) throws TorneoException {
        
        torneo.registrarEquipo("America", Equipo.FUTBOL_SALA, 5);
        torneo.registrarEquipo("Millonarios", Equipo.FUTBOL_SALA, 5);
        torneo.registrarEquipo("Nacional", Equipo.FUTBOL_SALA, 5);
        torneo.registrarEquipo("Oncecaldas", Equipo.BALONCESTO, 1);
        torneo.registrarEquipo("Barcelona", Equipo.BALONCESTO, 5);

        torneo.registrarJugador(new Aprendiz("1032824344", "Anabel", "Anabel@sena.edu.co", "3170067"));
        torneo.registrarJugador(new Aprendiz("10028342", "Luisito", "Luisito@sena.edu.co", "3170067"));
        torneo.registrarJugador(new Aprendiz("100387672", "Pedro", "pedro@sena.edu.co", "3170068"));
        torneo.registrarJugador(new Instructor("2001876723", "Carlitos", "carlitos@sena.edu.co", "Sistemas"));

        torneo.inscribir("1032824344", "America");
        torneo.inscribir("1032824344", "Millonarios");
        torneo.inscribir("100387672", "Oncecaldas");
        torneo.sancionar("10028342", LocalDate.now().minusDays(2), 7);

        torneo.programarPartido("America", "Millonarios");
        torneo.programarPartido("Oncecaldas", "Barcelona");
    }
}