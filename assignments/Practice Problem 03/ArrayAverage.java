package PracticeProblem03;

public class ArrayAverage {
    public static void main(String[] args) {
        double[] numbers = {2.0, 4.5, 7.0};
        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        System.out.println("Average = " + sum / numbers.length);
    }
}
