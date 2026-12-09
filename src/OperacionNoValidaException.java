//Clase que extiende de Exception
//Exception es una superclase global que tiene predeterminado un mensaje de error
public class OperacionNoValidaException extends Exception {

    public OperacionNoValidaException(String mensaje) {
        super(mensaje);
    }
}
