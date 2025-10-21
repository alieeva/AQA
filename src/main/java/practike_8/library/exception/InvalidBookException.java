package practike_8.library.exception;

//непроверяемые -> Error, RuntimeException
public class InvalidBookException extends RuntimeException {
    public InvalidBookException(String message){
        super(message);
    }
}
