package Homework_7.Number;

import java.util.ArrayList;
import java.util.Arrays;

public class NewNumber {
    private ArrayList <Integer> number1to5;

    public NewNumber(){
        this.number1to5 = new ArrayList<>(Arrays.asList(567,78,54,12,5));
    }

    public void  addNumer(int number){
        number1to5.add(number);
    }
    public void printNumber(){
        System.out.println(number1to5);
    }

}

