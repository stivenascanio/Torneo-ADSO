package co.edu.sena.torneo.modelo;

public class Instructor extends Jugador {

    private String area;

    public Instructor(String documento, String nombre, String correo, String area) {
        super(documento, nombre, correo);
        if (area == null || area.trim().isEmpty()) {
            throw new IllegalArgumentException("El área no puede estar vacía");
        }
        this.area = area.trim();
    }

    public String getArea() {
        return area;
    }

    @Override
    public int maxEquipos() {
        return 1;
    }
}