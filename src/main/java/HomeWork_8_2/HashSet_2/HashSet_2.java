package HomeWork_8_2.HashSet_2;

import java.util.HashSet;

public class HashSet_2 {
    private HashSet<Integer> numbers = new HashSet<>();

    public void addNumber(int n){
        numbers.add(n);
    }
    int checkNumber = 25;
    public void print(){
        if (numbers.contains(checkNumber)){
            System.out.println("HashSet содержит число: " + checkNumber);
        }
        else {
            System.out.println("HashSet НЕ содержит число: " + checkNumber);
        }
    }
}
