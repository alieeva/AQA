package Homework_7.Number1;

import java.util.TreeSet;

public class Number {
    private TreeSet<Integer> numbers;

    public Number(){
        this.numbers = new TreeSet<>();
    }
    public void addNumber(Integer number){
        numbers.add(number);
    }
    public void printNumber(){
        System.out.println(numbers);
    }
}
