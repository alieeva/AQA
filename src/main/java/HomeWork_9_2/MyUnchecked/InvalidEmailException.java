package HomeWork_9_2.MyUnchecked;

import HomeWork_9_2.MyChecked.InvalidAgeException;

public class InvalidEmailException extends Exception{
    public InvalidEmailException(String message){
        super(message);
    }
}
