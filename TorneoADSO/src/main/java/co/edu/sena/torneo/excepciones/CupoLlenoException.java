package co.edu.sena.torneo.excepciones;

public class CupoLlenoException extends TorneoException {

    public CupoLlenoException(String mensaje) {
        super(mensaje);
    }
}