package HomeWork_9_1.Unchecked_Exception;

public class Main {
    public static void main(String[] args) {
        UncheckedException uncheckedException = new UncheckedException();
        uncheckedException.divide(10,2);
        uncheckedException.divide(12,0);
    }
}
