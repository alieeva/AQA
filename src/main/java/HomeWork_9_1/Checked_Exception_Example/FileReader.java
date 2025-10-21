package HomeWork_9_1.Checked_Exception_Example;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;


public class FileReader {
    private List<File> files;

    public FileReader(){
        this.files = new ArrayList<>();
    }

    public File readerFile(String name) throws FileNotFoundException{
       AtomicReference<File> foundFile = new AtomicReference<>();
        files.forEach(file -> {
            if (file.getName() == name){
                foundFile.set(file);
            }


        });
        if (foundFile.get() == null){
            throw new FileNotFoundException("Не нашли файл по имени " + name);
        }
        return foundFile.get();
    }

}


