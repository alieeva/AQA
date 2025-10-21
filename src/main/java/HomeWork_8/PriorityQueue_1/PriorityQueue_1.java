package HomeWork_8.PriorityQueue_1;

import java.util.PriorityQueue;

public class PriorityQueue_1 {
    private PriorityQueue<Integer> number = new PriorityQueue<>();

    public void addNumber(int a){
        number.add(a);
    }
    public void print(){
        System.out.println("Числа в порядке удаления: ");
        while (!number.isEmpty()){
            System.out.println(number.poll());
        }
    }
}
