public class Task7
{
    public static void main(String[] args)
    {
        int rows = 5;
        int columns = 4;
        for (int h = 0; h < rows; h++)
        {
            System.out.print("*");

            for (int w = 0; w < columns; w++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
