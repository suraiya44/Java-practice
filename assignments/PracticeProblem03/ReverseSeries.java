package PracticeProblem03;

import java.util.Arrays;

public class ReverseSeries {
    public static void main(String[] args) {
        int[] numbers = {-4, 3, 7, 0, 8};

        for (int i = 0; i < numbers.length / 2; i++)
        {
            int opposite = numbers.length - 1 - i;
            int temp = numbers[i];
            numbers[i] = numbers[opposite];
            numbers[opposite] = temp;
        }

        for (int i = 0; i < numbers.length ; i++)
        {
            System.out.println(numbers[i]);
        }


    }
}
