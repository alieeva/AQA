package HomeWork_9_1.Checked_Exception_Example;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        FileReader fileReader = new FileReader();

        fileReader.readerFile("data.txt");
    }
}
