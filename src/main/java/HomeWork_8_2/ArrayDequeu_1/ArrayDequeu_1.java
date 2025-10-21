package HomeWork_8_2.ArrayDequeu_1;

import java.util.ArrayDeque;

public class ArrayDequeu_1 {
    private ArrayDeque<Integer> elements = new ArrayDeque<>();

    public void addElement(int a){
        elements.add(a);
    }
    public void print(){
        System.out.println(elements);
    }
}
