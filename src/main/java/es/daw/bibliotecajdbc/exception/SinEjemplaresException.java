package es.daw.bibliotecajdbc.exception;

public class SinEjemplaresException extends RuntimeException {
    public SinEjemplaresException(String message) {
        super("majete estas prestando el libro!!");
    }
}
