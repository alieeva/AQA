package HomeWork_9_1.Checked_Exception_Example.exception;

import java.io.IOException;

public class FileIOException extends IOException {
    public FileIOException(String message){
        super(message);
    }
}
