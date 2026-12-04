package co.edu.sena.torneo.modelo;

public abstract class Jugador {

    private String documento;
    private String nombre;
    private String correo;
    private int equipos;

    public Jugador(String documento, String nombre, String correo) {
        if (documento == null || documento.trim().isEmpty()) {
            throw new IllegalArgumentException("El documento no puede estar vacío");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        this.documento = documento.trim();
        this.nombre = nombre.trim();
        this.correo = correo.trim();
        this.equipos = 0;
    }

    public abstract int maxEquipos();

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getEquipos() {
        return equipos;
    }

    public void sumarEquipo() {
        equipos++;
    }
}