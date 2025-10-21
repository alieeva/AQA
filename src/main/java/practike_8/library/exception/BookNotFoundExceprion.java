package practike_8.library.exception;

//проверяемый -> Exception (наследников)
public class BookNotFoundExceprion extends Exception {
    public BookNotFoundExceprion(String message){
        super(message);
    }
}
