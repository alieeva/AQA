package Homework_7.Number_5;

import Homework_7.Number.NewNumber;

import java.util.HashSet;

public class Number5 {
    private HashSet<Integer> numbers;

    public Number5(){
        this.numbers = new HashSet<>();
    }

    public void addNumber(int number){
        numbers.add(number);
    }

    public void printNumber(){
        numbers.forEach(System.out::println);
    }
}
