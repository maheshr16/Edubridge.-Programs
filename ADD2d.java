
import java.util.Scanner;

class MatrixAddition
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int b[][] = new int[2][2];
        int sum[][] = new int[2][2];

        int i, j;

        System.out.println("Enter first matrix elements:");

        for(i = 0; i <a.length; i++)
        {
            for(j = 0; j <a[i].length; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter second matrix elements:");

        for(i = 0; i <b.length; i++)
        {
            for(j = 0; j <b[i].length; j++)
            {
                b[i][j] = sc.nextInt();
            }
        }

        // Adding two matrices
        for(i = 0; i <a.length; i++)
        {
            for(j = 0; j <a[i].length; j++)
            {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("First Matrix:");

        for(i = 0; i < a.length; i++)
        {
            for(j = 0; j <a[i].length; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Second Matrix:");

        for(i = 0; i <a.length; i++)
        {
            for(j = 0; j <a[i].length; j++)
            {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Sum of Two Matrices:");

        for(i = 0; i <a.length; i++)
        {
            for(j = 0; j <a[i].length; j++)
            {
                System.out.print(sum[i][j]+ " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
