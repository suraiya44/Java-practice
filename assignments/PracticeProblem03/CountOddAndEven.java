package PracticeProblem03;

public class CountOddAndEven {
    public static void main(String[] args)
    {
        int[] numbers = {-4, 3, 7, 0, 8};
        int even = 0;
        int odd = 0;

        for (int i= 0; i< numbers.length; i++) {
            if (numbers[i] % 2 == 0)
            {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }
}
