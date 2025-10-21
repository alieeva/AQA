package Homework_7.Even_number;

import java.util.ArrayList;
import java.util.Arrays;

public class EvenNumber {
    private ArrayList<Integer> numbers;

    public EvenNumber(){
        this.numbers = new ArrayList<>(Arrays.asList(56,35,6778,12,11,67,56,33,99,568));
    }

    public void printNumber(){
        numbers.forEach(
                numbers -> {
                    if (numbers % 2 ==0){
                        System.out.println(numbers);
                    }
                }
        );
    }
}
