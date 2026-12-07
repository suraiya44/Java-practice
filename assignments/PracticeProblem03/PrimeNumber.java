package PracticeProblem03;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        if (number < 2) {
            System.out.println("Not prime");
            return;
        }

        for (int divisor = 2; (long) divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                System.out.println("Not prime");
                return;
            }
        }

        System.out.println("Prime");
    }
}
