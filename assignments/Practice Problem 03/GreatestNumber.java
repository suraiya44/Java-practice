package PracticeProblem03;

public class GreatestNumber {
    public static void main(String[] args) {
        int[] numbers = {-4, 3, 7, 0, 8};
        int greatest = numbers[0];

        for (int number : numbers) {
            if (number > greatest) {
                greatest = number;
            }
        }

        System.out.println("Greatest = " + greatest);
    }
}
