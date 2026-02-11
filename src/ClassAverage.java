public class ClassAverage
{

    public static double calculateClassAverage(double first, double second)
    {
        return getAverage(new double[]{first, second});
    }


    public static double calculateClassAverage(double first, double second, double third)
    {
        return getAverage(new double[]{first, second, third});
    }


    public static double calculateClassAverage(double[] scores)
    {
        return getAverage(scores);
    }

    private static double getAverage(double[] data)
    {
        double result = 0;

        for(double value : data)
        {
            result += value;
        }

        return result / data.length;
    }

    public static void main(String[] args)
    {
        double a = calculateClassAverage(72, 68);
        double b = calculateClassAverage(70, 85, 90);
        double c = calculateClassAverage(new double[]{60, 75, 80, 95});

        System.out.println("Two scores average: " + a);
        System.out.println("Three scores average: " + b);
        System.out.println("Array average: " + c);
    }
}