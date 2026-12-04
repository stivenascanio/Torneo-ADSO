package co.edu.sena.torneo.modelo;

public class PartidoBaloncesto extends Partido {

    public PartidoBaloncesto(Equipo local, Equipo visitante) {
        super(local, visitante);
    }

    @Override
    public int puntosVictoria() {
        return 2;
    }

    @Override
    public boolean permiteEmpate() {
        return false;
    }
}