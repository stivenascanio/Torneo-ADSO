package co.edu.sena.torneo.modelo;

public class Aprendiz extends Jugador {

    private String ficha;

    public Aprendiz(String documento, String nombre, String correo, String ficha) {
        super(documento, nombre, correo);
        if (ficha == null || ficha.trim().isEmpty()) {
            throw new IllegalArgumentException("La ficha no puede estar vacía");
        }
        this.ficha = ficha.trim();
    }

    public String getFicha() {
        return ficha;
    }

    @Override
    public int maxEquipos() {
        return 2;
    }
}