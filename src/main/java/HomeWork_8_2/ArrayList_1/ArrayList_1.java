package HomeWork_8_2.ArrayList_1;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_1 {
    private ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1,2,3,4,5));

    public void addNumber(int a){
        numbers.add(a);
    }
    public void print(){
        System.out.println(numbers);
    }
}
