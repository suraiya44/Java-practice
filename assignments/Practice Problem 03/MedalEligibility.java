package PracticeProblem03;

import java.util.Scanner;

public class MedalEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter grade point and whether the semester is complete (true/false): ");
        double gradePoint = input.nextDouble();
        boolean completed = input.nextBoolean();

        boolean earnsMedal = false;
        if (completed) {
            if (gradePoint >= 3.5)
            {
                earnsMedal = true;
            }
        }

        System.out.println(earnsMedal ? "Medal awarded" : "No medal");
    }
}
