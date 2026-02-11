public class GradeReport
{
    public static void executeGradeReport(double score)
    {
        if (!validateScore(score))
        {
            System.out.println("Invalid Score");
            return;
        }

        char grade = calculateLetterGrade(score);
        displayPerformanceMessage(grade);
    }

    public static boolean validateScore(double value)
    {
        return value >= 0 && value <= 100;
    }

    public static char calculateLetterGrade(double value)
    {
        if (value >= 80) return 'A';
        else if (value >= 70) return 'B';
        else if (value >= 60) return 'C';
        else if (value >= 50) return 'D';
        else return 'F';
    }

    public static void displayPerformanceMessage(char grade)
    {
        switch (grade)
        {
            case 'A': System.out.println("Excellent"); break;
            case 'B': System.out.println("Very Good"); break;
            case 'C': System.out.println("Good"); break;
            case 'D': System.out.println("Pass"); break;
            default:  System.out.println("Fail");
        }
    }

    public static void main(String[] args)
    {
        executeGradeReport(85);
        executeGradeReport(75);
        executeGradeReport(1);
    }
}