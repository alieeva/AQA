package HomeWork_8.HashSet_2;

import java.util.HashSet;

public class HashSet_2 {
    private HashSet<Integer> numbers = new HashSet<>();
    public void addNumber(int N){
        numbers.add(N);

    }
    int checkNumber = 25;
    public void print(){
        if (numbers.contains(checkNumber)) {
        System.out.println("HashSet содержит число: " + checkNumber);
    } else {
        System.out.println("HashSet НЕ содержит число: " + checkNumber);
    }
}
}
