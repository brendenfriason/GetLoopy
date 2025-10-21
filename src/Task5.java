public class Task5
{
    public static void main(String[] args)
    {
        int rows = 5;
        for (int h = 1; h <= rows; h++)
        {
            for (int w = 1; w <= h; w++)
                System.out.print("*");
            System.out.println();
        }
    }

}

