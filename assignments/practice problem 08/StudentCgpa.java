package PracticeProblem08;

public class StudentCgpa {
    public static void main(String[] args) {
        int[] credits = {3, 3, 2, 3, 1};

        // One row per student and one column per subject.
        double[][] gradePoints = {{4.00, 3.75, 3.50, 4.00, 3.75}, {3.25, 3.50, 3.00, 3.75, 3.50}, {3.00, 2.75, 3.25, 3.50, 3.00}, {4.00, 4.00, 3.75,
                3.75, 4.00}, {2.75, 3.25, 3.00, 3.00, 3.50}};

        int totalCredits = 0;
        for (int credit : credits) {
            totalCredits = totalCredits+ credit;
        }

        for (int student = 0; student < gradePoints.length; student++)
        {
            double weightedTotal = 0;
            for (int subject = 0; subject < credits.length; subject++)
            {
                weightedTotal =  weightedTotal+ gradePoints[student][subject] * credits[subject];
            }

            double cgpa = weightedTotal / totalCredits;
            System.out.println("Student" + student+1 +" CGPA: "+ cgpa);

        }
    }
}
