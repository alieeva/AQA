package HomeWork_8.ArrayList_2;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_2 {
    private ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(3, 567, 88, 12, 45, 44, 56, 57));

    public void printEvenNumbers() {
        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.println(number);
            }
        }

    }
}
