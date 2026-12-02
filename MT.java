
class MT
{
    public static void main(String args[])
    {
        int a[][] = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int i, j;

        System.out.println("Original Matrix:");

        for(i = 0; i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nTranspose Matrix:");

        for(i = 0; i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                System.out.print(a[j][i]);
            }
            System.out.println();
        }
    }
}
