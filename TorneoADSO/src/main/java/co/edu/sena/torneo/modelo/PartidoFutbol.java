package co.edu.sena.torneo.modelo;

public class PartidoFutbol extends Partido {

    public PartidoFutbol(Equipo local, Equipo visitante) {
        super(local, visitante);
    }

    @Override
    public int puntosVictoria() {
        return 3;
    }

    @Override
    public boolean permiteEmpate() {
        return true;
    }
}