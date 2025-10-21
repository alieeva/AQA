package HomeWork_8_2.ArrayList_2;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_2 {
    private ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(23,76,44,51,12,22));

    public void printEvenNumbers(){
        for (int number : numbers){
            if(number % 2 == 0 ){
                System.out.println(number);
            }
        }
    }
}
