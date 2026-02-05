public class GradeManager {

    // --- QUESTION 1: Method Orchestration ---
    public void executeGradeReport(double score) {
        // Step 1: Call validateScore(score). If false, print and stop.
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }

        // Step 2: Call calculateLetterGrade(score) and store in a variable.
        char grade = calculateLetterGrade(score);

        // Step 3: Pass that letter grade into displayPerformanceMessage(char grade).
        displayPerformanceMessage(grade);
    }

    // Helper methods for Question 1
    private boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    private char calculateLetterGrade(double score) {
        if (score >= 80) return 'A';
        if (score >= 70) return 'B';
        if (score >= 60) return 'C';
        if (score >= 50) return 'D';
        return 'F';
    }

    private void displayPerformanceMessage(char grade) {
        System.out.println("Final Feedback: Your grade is " + grade);
    }

    // --- QUESTION 2: Method Overloading ---

    // Version 1: Two double scores
    public double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2.0;
    }

    // Version 2: Three double scores
    public double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3.0;
    }

    // Version 3: Array of double scores
    public double calculateClassAverage(double[] scores) {
        if (scores == null || scores.length == 0) return 0.0;
        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    // MAIN METHOD: To run and verify everything
    public static void main(String[] args) {
        GradeManager gm = new GradeManager();

        System.out.println("--- Testing Question 1 ---");
        gm.executeGradeReport(85.5); // Should print 'A'
        gm.executeGradeReport(-5);   // Should print 'Invalid Score'

        System.out.println("\n--- Testing Question 2 (Overloading) ---");
        System.out.println("Avg (2 params): " + gm.calculateClassAverage(70, 90));
        System.out.println("Avg (3 params): " + gm.calculateClassAverage(70, 80, 90));

        double[] arrayScores = {100, 90, 80, 70};
        System.out.println("Avg (Array): " + gm.calculateClassAverage(arrayScores));
    }
}
