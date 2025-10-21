package Homework_7.HashSetNumber;

import java.util.HashSet;

public class HashSetNumber {
    private HashSet<Integer> numbers;

    public HashSetNumber(){
        this.numbers = new HashSet<>();
    }

    public void addNumber(Integer number){
        numbers.add(number);
    }

    public void ptintNumber(){
        System.out.println(numbers);
    }

}
