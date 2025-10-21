public class Task6
{
    public static void main(String[] args)
    {
        int rows = 5;
        for (int h = rows; h >= 1; h--)
        {
            for (int w = 1; w <= h; w++)
                System.out.print("*");
            System.out.println();
        }
    }

}

