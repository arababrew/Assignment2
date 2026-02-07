public class GradeReport {
    public static void executeGradeReport(double score) {
        boolean validated = validateScore(score);
        if (!validated) {
            System.out.println("Invalid Score");
            return;
        }

        char grade = calculateLetterGrade(score);
        displayPerformanceMessage(grade);
    }
}